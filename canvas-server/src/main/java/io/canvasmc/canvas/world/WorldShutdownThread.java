package io.canvasmc.canvas.world;

import com.mojang.logging.LogUtils;
import io.canvasmc.canvas.util.Util;
import io.papermc.paper.threadedregions.RegionShutdownThread;
import io.papermc.paper.threadedregions.RegionizedServer;
import io.papermc.paper.threadedregions.ThreadedRegionizer;
import io.papermc.paper.threadedregions.TickRegions;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import org.bukkit.event.player.PlayerKickEvent;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;

public class WorldShutdownThread extends RegionShutdownThread {

    private static final Logger LOGGER = LogUtils.getClassLogger();

    private final String debugName;
    private final ServerLevel level;
    private final Supplier<List<ThreadedRegionizer.ThreadedRegion<TickRegions.TickRegionData, TickRegions.TickRegionSectionData>>> theWaiter;
    private volatile boolean finished;
    private final java.util.concurrent.atomic.AtomicBoolean claimed = new java.util.concurrent.atomic.AtomicBoolean();

    public WorldShutdownThread(
        final @NonNull ServerLevel level,
        final Supplier<List<ThreadedRegionizer.ThreadedRegion<TickRegions.TickRegionData, TickRegions.TickRegionSectionData>>> theWaiter
    ) {
        final String worldName = Util.getLevelName(level);

        super(worldName + " shutdown thread", false);
        this.setUncaughtExceptionHandler((_, thrown) -> {

            // we have to schedule to the global tick for this, since this
            // is a WORLD shutdown thread, not the server shutdown thread,
            // and as such it will cause shutdown of the server to occur
            // on this thread if not scheduled, so we schedule to the global
            // tick to ensure shutdown is executed on the proper thread

            LOGGER.error("Error shutting down world {}, alerting global tick to shutdown", worldName, thrown);
            RegionizedServer.getInstance().addTask(MinecraftServer.getServer()::stopServer);
        });

        this.debugName = worldName;
        this.level = level;
        this.theWaiter = theWaiter;
    }

    public boolean hasFinished() {
        return this.finished;
    }

    // the world's shutdown is done by whichever of this thread and a server stop claims it first
    public boolean claim() {
        return this.claimed.compareAndSet(false, true);
    }

    private String getWorldName() {
        return debugName;
    }

    @Override
    public void run() {
        LOGGER.info("Awaiting termination of {} regions", getWorldName());
        final List<ThreadedRegionizer.ThreadedRegion<TickRegions.TickRegionData, TickRegions.TickRegionSectionData>>
            regions = theWaiter.get();

        // a server stop that has not halted the regions yet takes the world over, as it will once it has claimed it
        if ((RegionShutdownThread.isShuttingDown() && !RegionShutdownThread.haveRegionsHalted()) || !this.claim()) {
            LOGGER.info("Leaving the shutdown of {} to the server stop", getWorldName());
            return;
        }

        LOGGER.info("Beginning shutdown of {}", getWorldName());

        // players still on their way into this world will never be placed
        // now that its regions stopped, so we send them back

        for (final ServerLevel.PendingTeleport pendingTeleport : this.level.removeAllRegionTeleports()) {
            final net.minecraft.world.entity.Entity.EntityTreeNode passengerTree = pendingTeleport.rootVehicle();
            if (net.minecraft.world.entity.Entity.canvas$canPlaceBack(passengerTree)) {
                this.placeBack(this.level, pendingTeleport);
            } else {
                this.level.pushPendingTeleport(pendingTeleport);
            }
        }

        // portal trips into this world wait in the list of the world they left, and their exit search never finishes now
        for (final ServerLevel world : MinecraftServer.getServer().getAllLevels()) {
            // during a stop they stay in the world they left, which the stop saves
            if (world == this.level || world.canvas$unloadTicket.isPresent() || RegionShutdownThread.haveRegionsHalted()) {
                continue;
            }

            for (final ServerLevel.PendingTeleport pendingTeleport : world.canvas$removeTeleportsInto(this.level)) {
                if (net.minecraft.world.entity.Entity.canvas$canPlaceBack(pendingTeleport.rootVehicle())) {
                    this.placeBack(world, pendingTeleport);
                } else {
                    world.pushPendingTeleport(pendingTeleport);
                }
            }
        }

        // we have to do the following in the following order:

        // - halt world chunk system

        // we do teleports and save players swapped from shutdown thread
        // because we have to complete all teleport requests first

        // - finish pending teleports
        // - process players

        // - save chunks
        // - save level data
        // - close saved data storage
        // - remove world from maps
        // - complete ticket callback

        // halting the chunk system comes before pending teleports in
        // the region shutdown thread, so we mimic that here

        LOGGER.info("Halting chunk system for {}", getWorldName());

        try {
            this.level.moonrise$getChunkTaskScheduler().halt(false, 0L);
            haltChunkSystem(this.level);
        } catch (final Throwable thrown) {
            LOGGER.error("Failed to halt chunk system for {}", getWorldName(), thrown);
            throw thrown;
        }

        boolean processedAnyTeleports = false;

        for (final ThreadedRegionizer.ThreadedRegion<TickRegions.TickRegionData, TickRegions.TickRegionSectionData> region : regions) {
            processedAnyTeleports |= finishTeleportations(region, this.level);
        }

        if (processedAnyTeleports) {
            LOGGER.info("Finished pending teleports in {}", getWorldName());
        }

        // cover a race condition with portaling and teleporting
        // that way we don't get players stuck in limbo ever

        // a player moving into this world refuses its unload, so these are only players still in it

        int fixedPlayers = 0;

        for (final ServerPlayer worldPlayer : this.level.players()) {
            // inc fixed players, we are fixing any players that are in this list
            fixedPlayers += 1;

            // no way in leaves a player here, and this thread cannot move one that is
            LOGGER.warn("Player {} is still in {}, kicking", worldPlayer.getScoreboardName(), getWorldName());
            worldPlayer.connection.disconnect(Component.literal("Destination world is unloading"), PlayerKickEvent.Cause.UNKNOWN);
        }

        if (fixedPlayers > 0) {
            LOGGER.info("Fixed {} players for unload", fixedPlayers);
        }

        // we don't need to do inventory closing, there should be no players here
        // so we skip to saving the regions in the world

        try {
            for (int i = 0; i < regions.size(); i++) {
                final ThreadedRegionizer.ThreadedRegion<TickRegions.TickRegionData, TickRegions.TickRegionSectionData>
                    region = regions.get(i);
                saveRegionChunks(region, (i + 1) == regions.size());
            }

            if (regions.isEmpty()) {
                finishChunkSystemShutdown(this.level);
            }
        } catch (final Throwable thrown) {
            LOGGER.error("Failed to save chunks in {}", getWorldName(), thrown);
            throw thrown;
        } finally {
            LOGGER.info("Saved chunks in {}", getWorldName());
        }

        for (final ThreadedRegionizer.ThreadedRegion<TickRegions.TickRegionData, TickRegions.TickRegionSectionData> region : regions) {
            try {
                this.shuttingDown = region;
                for (final net.minecraft.world.entity.Entity entity : this.level.getCurrentWorldData().getLocalEntitiesCopy()) {
                    if (!(entity instanceof ServerPlayer) && !entity.isRemoved()) {
                        ca.spottedleaf.moonrise.common.PlatformHooks.get().unloadEntity(entity);
                    }
                }
            } catch (final Throwable thrown) {
                LOGGER.error("Failed to unload entities in {}", getWorldName(), thrown);
            } finally {
                this.shuttingDown = null;
            }
        }

        // now we save level data and force pearl data save

        saveLevelData(this.level);
        this.level.chunkSource.getDataStorage().close();

        LOGGER.info("Saved {} level data", getWorldName());
        this.finished = true;

        // run on the global tick so parallel unloads can't race on the world list
        RegionizedServer.getInstance().addTask(() -> {
            RegionizedServer.getInstance().worlds.remove(this.level);
            MinecraftServer.getServer().removeLevel(this.level);
            MinecraftServer.getServer().server.worlds.remove(this.level.getWorld().getName().toLowerCase(java.util.Locale.ROOT));

            LOGGER.info("Completed {} unload", getWorldName());

            this.level.canvas$unloadTicket.getOrThrow().callback().accept(io.canvasmc.canvas.WorldUnloadResult.SUCCESS);
        });
    }

    private void placeBack(final ServerLevel from, final ServerLevel.PendingTeleport pendingTeleport) {
        try {
            pendingTeleport.placeBack().run();
        } catch (final Throwable thrown) {
            LOGGER.error("Failed to send back an entity teleporting into {}", getWorldName(), thrown);
            // it goes back to wait where it was, unless it got as far as waiting where it was sent
            if (!isPendingAnywhere(pendingTeleport.rootVehicle())) {
                from.pushPendingTeleport(pendingTeleport);
            }
        }
    }

    private static boolean isPendingAnywhere(final net.minecraft.world.entity.Entity.EntityTreeNode rootVehicle) {
        for (final ServerLevel world : MinecraftServer.getServer().getAllLevels()) {
            if (world.canvas$holdsTeleportOf(rootVehicle)) {
                return true;
            }
        }

        return false;
    }
}
