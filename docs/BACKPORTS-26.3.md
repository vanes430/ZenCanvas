# Backport Triage Report: Canvas 26.3 (`upstream/ver/26.2..upstream/ver/26.3`)

[Docs home](README.md) · [Backports](BACKPORTS.md) · [Quick feature](QUICK_FEATURE.md) · [Leaf](BACKPORTS-LEAF.md) · [DivineMC](BACKPORTS-DIVINEMC.md) · [Lophine](BACKPORTS-LOPHINE.md) · [26.2](BACKPORTS-26.2.md) · [26.2 commands](BACKPORTS-26.2-COMMANDS.md) · [26.2 regionized data](BACKPORTS-26.2-REGIONIZED-DATA.md) · [26.3](BACKPORTS-26.3.md) · [26.4](BACKPORTS-26.4.md) · [Magnolia](BACKPORTS-MAGNOLIA.md) · [Redstone audit](REDSTONE-THREAD-AUDIT.md)

> **Target:** ZenCanvas `26.1.2` (historical planning document)  
> **Range:** `upstream/ver/26.2..upstream/ver/26.3` (103 commits, diff-verified)  
> **Note:** Planning/PR references below (PR #12, PR #20 / Issue #19) are merged/historical.

- **Previous stream:** [`BACKPORTS-26.2.md`](./BACKPORTS-26.2.md) (merged in PR #12)
- **Branch:** `canvas-26.3/backport-stream` (PR #20 / Issue #19)

## Summary

| Category | Count |
|---|---:|
| Ported fixes (49 DONE + 5 adapted) | 54 |
| Ported performance | 13 |
| Deferred | 3 |
| Skipped (27 listed below + 6 in Fixes table) | 33 |
| **Total** | **103** |

---

## Fixes (60 rows: 54 ported, 6 SKIP)

| Upstream | Commit | Status | Summary |
|---|---|---|---|
| [`a0176e8e`](https://github.com/CraftCanvasMC/Canvas/commit/a0176e8e) | `included` | `DONE (adapted)` | Fix #349: make `BalancedPrioritisedThreadPool.OrderedStreamGroup.Queue` non-final and extend it in `BalancedChunkSystem` so `ChunkTaskScheduler` executor fields keep upstream type for plugin compat |
| [`5d695174`](https://github.com/CraftCanvasMC/Canvas/commit/5d695174) | `included` | `DONE (adapted)` | Fix #346: add `TickThread.ensureTickThread` checks to `CraftPlayer` shoulder entity methods and snap deserialized shoulder entity to player release position |
| [`cc4e7611`](https://github.com/CraftCanvasMC/Canvas/commit/cc4e7611) | `included` | `DONE` | Remove obsolete `canvas$isDyingFromWitherRose` hack in `ServerPlayer` and `LivingEntity` (Folia#388) |
| [`4a717828`](https://github.com/CraftCanvasMC/Canvas/commit/4a717828) | `included` | `DONE` | Pass `reason` instead of `this.removalReason` (which was null) into `Entity#preRemove` |
| [`230cce23`](https://github.com/CraftCanvasMC/Canvas/commit/230cce23) | `included` | `DONE` | Properly portal `ShulkerBullet` and `AbstractArrow` by returning early when `handlePortal()` returns `true` |
| [`9767c6b8`](https://github.com/CraftCanvasMC/Canvas/commit/9767c6b8) | `included` | `DONE` | Suppress cancellation of dismount events (`unRide(true)` / `stopRiding(true)`) during teleport/portal paths in `Entity`, `ServerPlayer`, and `TeleportCommand` (Fixes #351) |
| [`14b91c8a`](https://github.com/CraftCanvasMC/Canvas/commit/14b91c8a) | `included` | `DONE` | Respect `ALLOW_ENTERING_NETHER_USING_PORTALS` by checking `isAllowedToEnterPortal(to)` in `Entity#canvas$ensureCanPortalAsync` |
| [`83815476`](https://github.com/CraftCanvasMC/Canvas/commit/83815476) | `included` | `DONE` | Fix wrong level used when updating POI debug subscribers in `GoToPotentialJobSite` (`serverLevel.debugSynchronizers().updatePoi(pos)`) |
| [`5f3ba31b`](https://github.com/CraftCanvasMC/Canvas/commit/5f3ba31b) | `already-present` | `SKIP` | Already present in `ServerLevel#onTrackingEnd` (lines 3107–3125); `Entity.java` `CANT_USE` teleport close hunk does not exist in 26.1.2 |
| [`91e21cec`](https://github.com/CraftCanvasMC/Canvas/commit/91e21cec) | `included` | `DONE (adapted)` | Close open player containers in `ServerPlayer#preChangeDimension()` on cross-region teleports (skipped 26.3-only `CraftEntity` ally API) |
| [`2949565d`](https://github.com/CraftCanvasMC/Canvas/commit/2949565d) | `not-applicable` | `SKIP` | Target `Entity.java` teleport inventory-closing loop (`InventoryCloseEvent.Reason.CANT_USE`) does not exist in 26.1.2 |
| [`2d289a0f`](https://github.com/CraftCanvasMC/Canvas/commit/2d289a0f) | `included` | `DONE (adapted)` | Add `TickThread.isTickThreadFor` guards in `MobEffectUtil`, `LivingEntity#canAttack`, `TargetingConditions#test`, and `Warden#canTargetEntity` (skipped 26.3-only `CraftEntity` ally API) |
| [`546ea293`](https://github.com/CraftCanvasMC/Canvas/commit/546ea293) | `included` | `DONE` | Teleport ender pearl owners to `this.oldPosition()` instead of `this.position()` in `ThrownEnderpearl` (Folia#529) |
| [`9a313338`](https://github.com/CraftCanvasMC/Canvas/commit/9a313338) | `not-applicable` | `SKIP` | `concurrentutil-0.0.10` in 26.1.2 does not have `ReentrantAreaLock.Node#notifier` (`notifyThreadsAndBlock` / `waitUntilReady`); uses `pollOrBlockAdds()` / `LockSupport` |
| [`080f4bf9`](https://github.com/CraftCanvasMC/Canvas/commit/080f4bf9) | `not-applicable` | `SKIP` | `ExplorationMapFunction#claimStructureAt` does not exist in 26.1.2 |
| [`15e77434`](https://github.com/CraftCanvasMC/Canvas/commit/15e77434) | `not-applicable` | `SKIP` | `AbstractCommandExecution#executeOnEntity` does not exist in 26.1.2; `constructAction` already passes the scheduled entity parameter |
| [`a5f8c4c7`](https://github.com/CraftCanvasMC/Canvas/commit/a5f8c4c7) | `included` | `DONE` | Replace `lastDropTick`/`lastBookTick` with `System.nanoTime()` trackers in `ServerGamePacketListenerImpl` to fix book-editing kicks when stationary |
| [`bb9abef5`](https://github.com/CraftCanvasMC/Canvas/commit/bb9abef5) | `included` | `DONE` | Fix #369: replace off-region `taskScheduler` criterion triggers with same-region `TickThread.isTickThreadFor` checks in `LivingEntity`, `Animal`, `Fox`, `Turtle`, `ZombieVillager`, `AbstractArrow`, and `TargetBlock` |
| [`c14b095d`](https://github.com/CraftCanvasMC/Canvas/commit/c14b095d) | `included` | `DONE` | Clean up `BaseCommandBlock`, `CommandBlockEntity`, and `MinecartCommandBlock` by removing unused `threadCheck()` overrides and disabling async `sendSystemMessage` |
| [`8cbdb20e`](https://github.com/CraftCanvasMC/Canvas/commit/8cbdb20e) | `included` | `DONE` | Fix #359: add `RegionShutdownThread#finishChunkSystemShutdown` and call it when `regions.isEmpty()` on server/world shutdown so region file caches close |
| [`070f3a9b`](https://github.com/CraftCanvasMC/Canvas/commit/070f3a9b) | `included` | `DONE` | Send join `ClientboundPlayerInfoUpdatePacket` in batches of 200 in `PlayerList` to prevent 2MB packet limit kicks at ~1,000+ players (#364) |
| [`abfb6b92`](https://github.com/CraftCanvasMC/Canvas/commit/abfb6b92) | `included` | `DONE (adapted)` | Add `ServerShutdownHandler` API (`Server#getServerShutdownHandler()`) for running region-contexted shutdown tasks |
| [`a636063e`](https://github.com/CraftCanvasMC/Canvas/commit/a636063e) | `included` | `DONE` | Restore `@NotNull` return annotations on `Server#getLocalRegionizedData` and `Server#getRegionThreadingTickRateManager` (#373, preserved in `abfb6b92`) |
| [`6a5b48e9`](https://github.com/CraftCanvasMC/Canvas/commit/6a5b48e9) | `included` | `DONE` | Schedule world unload completion (`worlds.remove`, `removeLevel`, callback) to global tick in `WorldShutdownThread` (Fixes #374) |
| [`9717e43a`](https://github.com/CraftCanvasMC/Canvas/commit/9717e43a) | `included` | `DONE` | Clear and relist regions on each pass of the wait loop in `CraftServer#unloadWorldAsync` (Fixes #375) |
| [`7c712efc`](https://github.com/CraftCanvasMC/Canvas/commit/7c712efc) | `included` | `DONE` | Clear `this.oneTimeDelayed` in `EntityScheduler#retire()` to release retired entity tasks |
| [`f9398814`](https://github.com/CraftCanvasMC/Canvas/commit/f9398814) | `included` | `DONE` | Add and remove `TELEPORT_HOLD_TICKET` on `destination` instead of `originWorld` in `Entity` (Folia#533) |
| [`f8c39af7`](https://github.com/CraftCanvasMC/Canvas/commit/f8c39af7) | `included` | `DONE` | Unload remaining non-player entities on world unload in `WorldShutdownThread` so entity schedulers retire (Fixes #378) |
| [`df823b4c`](https://github.com/CraftCanvasMC/Canvas/commit/df823b4c) | `included` | `DONE` | Use `VarHandle#getVolatile` in `RegionizedTaskQueue`, `FoliaRegionScheduler`, `FoliaEntityScheduler`, `FoliaGlobalRegionScheduler`, and fix `ThreadedRegion#getCenterSection` Z-coordinate sort (Folia#534) |
| [`fb80aa5c`](https://github.com/CraftCanvasMC/Canvas/commit/fb80aa5c) | `included` | `DONE` | Fix client world border listener leak in `CraftPlayer#disconnect` and use `CopyOnWriteArrayList` for `WorldBorder#listeners` (#362) |
| [`92e2858d`](https://github.com/CraftCanvasMC/Canvas/commit/92e2858d) | `included` | `DONE` | Initialize `ServerPlayer#lastSave = System.nanoTime()` on creation and remove `LAST_SAVE_ABSENT` workaround in `PlayerList` |
| [`7bd764a3`](https://github.com/CraftCanvasMC/Canvas/commit/7bd764a3) | `included` | `DONE` | Fix Folia visibility API races in `CraftPlayer` by making `unlistedEntities` a concurrent key set and synchronizing `pluginWeakReferences` (Folia#536) |
| [`2f76331c`](https://github.com/CraftCanvasMC/Canvas/commit/2f76331c) | `included` | `DONE` | Find ender pearl owner via `findOwnerIncludingDeadPlayer` in `ThrownEnderpearl` so teleporting owners are still resolved (Folia#510) |
| [`e5a620c9`](https://github.com/CraftCanvasMC/Canvas/commit/e5a620c9) | `included` | `DONE` | Guard `CraftPlayer#unregisterEntity` and tracker updates with `TickThread.isTickThreadFor` so entity trackers are only touched from their own region (Folia#536) |
| [`abb02f1a`](https://github.com/CraftCanvasMC/Canvas/commit/abb02f1a) | `included` | `DONE` | Fix `Raids#tick` double-incrementing `this.tick` and restore periodic `setDirty()` every 200 ticks in `Raids#globalTick()` |
| [`d700964d`](https://github.com/CraftCanvasMC/Canvas/commit/d700964d) | `included` | `DONE` | Make `Rotations.SKIP_VALIDATION` a `ThreadLocal<Boolean>` to prevent cross-region validation races |
| [`2563264d`](https://github.com/CraftCanvasMC/Canvas/commit/2563264d) | `included` | `DONE` | Position `EnderDragon` sub-entity parts on first `aiStep()` before use so dragons summoned away from origin don't trip region checks |
| [`3969b5f7`](https://github.com/CraftCanvasMC/Canvas/commit/3969b5f7) | `included` | `DONE` | Fix `PlayerList#countConnection` counting the same connection twice against the player limit (Folia#544) |
| [`cffe27f8`](https://github.com/CraftCanvasMC/Canvas/commit/cffe27f8) | `included` | `DONE` | Use `Mth.floor(pileToCheck.x/z) >> 4` in `SpreadPlayersCommand` so negative coordinates queue on the owning region |
| [`fed5e4b1`](https://github.com/CraftCanvasMC/Canvas/commit/fed5e4b1) | `included` | `DONE` | Fix region profiler picking up other region threads on manual stop by using `ThreadDumper.Specific` in Spark `SamplerModule` (#381) |
| [`85078754`](https://github.com/CraftCanvasMC/Canvas/commit/85078754) | `included` | `DONE` | Make `LockedReference#value` `volatile` and fix `WeakConcurrentCollection` iterator snapshot and dead-entry compaction |
| [`0f485c1d`](https://github.com/CraftCanvasMC/Canvas/commit/0f485c1d) | `included` | `DONE` | Fix NPE in `CraftPlayer#setShoulderEntityLeft/Right` when `entity == null` by moving thread check inside `if (entity != null)` (already folded into `5d695174`) |
| [`99106478`](https://github.com/CraftCanvasMC/Canvas/commit/99106478) | `included` | `DONE` | Fix swapped `minChunkX/maxChunkX/minChunkZ/maxChunkZ` argument order in `Level#canvas$loadOrRunAtChunksAsync` |
| [`34aeaa04`](https://github.com/CraftCanvasMC/Canvas/commit/34aeaa04) | `included` | `DONE` | Fix error message typo (`"command action"` instead of `"on complete"`) in `AbstractCommandExecution` |
| [`681ece82`](https://github.com/CraftCanvasMC/Canvas/commit/681ece82) | `included` | `DONE` | Use `this.getWorld(name)` instead of `this.worlds.get(name)` in `CraftServer#unloadWorldAsync` so world names are lowercased |
| [`b6c3a681`](https://github.com/CraftCanvasMC/Canvas/commit/b6c3a681) | `included` | `DONE` | Improve `AllayAi` safety check by guarding `shouldDepositItemsAtLikedNoteblock` with `TickThread.isTickThreadFor` instead of erasing memory |
| [`b519be89`](https://github.com/CraftCanvasMC/Canvas/commit/b519be89) | `included` | `DONE` | Guard `handleJigsawGenerate` with `TickThread.isTickThreadFor` and move sign thread check after `UncheckedSignChangeEvent` in `ServerGamePacketListenerImpl` |
| [`2e94f36d`](https://github.com/CraftCanvasMC/Canvas/commit/2e94f36d) | `included` | `DONE` | Re-validate `RespawnAnchorBlock` and charge > 0 inside async callback in `ServerPlayer` before consuming anchor charge |
| [`82c2c551`](https://github.com/CraftCanvasMC/Canvas/commit/82c2c551) | `included` | `DONE` | Fix `KickCommand` false owner error on `count == 0` and `KillCommand` cross-dimension `victim.kill((ServerLevel) victim.level())` (`AbstractCommandExecution` already fixed; `ExecuteCommand` N/A) |
| [`b9375295`](https://github.com/CraftCanvasMC/Canvas/commit/b9375295) | `included` | `DONE` | Make `TickRegions#started` `volatile` |
| [`a106962b`](https://github.com/CraftCanvasMC/Canvas/commit/a106962b) | `included` | `DONE` | Bound `TickRegionScheduler#setTickRate` to Vanilla `[0.01F, 10000.0F]` and use `thrownEnderpearl.level()` in `RegionShutdownThread` pearl saving |
| [`7f706c0a`](https://github.com/CraftCanvasMC/Canvas/commit/7f706c0a) | `included` | `DONE` | Adjust cloned scheduled tick `triggerTick` by `toDimension.getRedstoneGameTime() - fromRedstoneTime` and report failure when `count == 0` in `CloneCommands` |
| [`6c44b2db`](https://github.com/CraftCanvasMC/Canvas/commit/6c44b2db) | `included` | `DONE` | Guard `AxolotlAi` fluid state lookup with `TickThread.isTickThreadFor(level, pos)` |
| [`2621fedb`](https://github.com/CraftCanvasMC/Canvas/commit/2621fedb) | `included` | `DONE` | Call `setExitPosition(...)` instead of assigning `exitPortal` directly in `TheEndGatewayBlockEntity` so the chunk is marked dirty |
| [`4f19441f`](https://github.com/CraftCanvasMC/Canvas/commit/4f19441f) | `included` | `DONE` | Use `DecimalFormatSymbols.getInstance(Locale.ROOT)` for TPS/MSPT/util numbers in `CommandServerHealth` |
| [`bf0cda37`](https://github.com/CraftCanvasMC/Canvas/commit/bf0cda37) | `included` | `DONE` | Preserve `ScheduledTick#priority()` when offsetting ticks on region merge in `LevelChunkTicks` |
| [`97ae024c`](https://github.com/CraftCanvasMC/Canvas/commit/97ae024c) | `included` | `DONE` | Call `this.resetPosition()` when `this.tickCount == 0` in `ServerGamePacketListenerImpl` to fix "moved too quickly" warnings on join |
| [`b35f6a3f`](https://github.com/CraftCanvasMC/Canvas/commit/b35f6a3f) | `included` | `DONE` | `PlayerList#pushPendingJoin`: count only LOGIN phase (`ServerLoginPacketListenerImpl`) against `maxJoinsPerTick` and use `Object2ObjectOpenHashMap` (bundled in Update Upstream) |
| [`69c370ae`](https://github.com/CraftCanvasMC/Canvas/commit/69c370ae) | `included` | `DONE` | `PaperPotionBrewer#resetPotionMixes`: replace `AsyncCatcher.catchOp` with `RegionizedServer.ensureGlobalTickThread` (bundled in Update Upstream) |
| [`80e6f1f5`](https://github.com/CraftCanvasMC/Canvas/commit/80e6f1f5) | `N/A` | `SKIP` | `ServerPlayer`: `preCommonTeleportAsync` does not exist in 26.1.2 and `preChangeDimension` already calls `stopUsingItem()` |

---

## Performance (13)

| Upstream | Commit | Status | Summary |
|---|---|---|---|
| [`458a3a18`](https://github.com/CraftCanvasMC/Canvas/commit/458a3a18) | `included` | `DONE` | Add `AtomicBoolean hasVillageUpdates` in `PoiManager` so `PoiManager#tick` avoids synchronizing on `villageDistanceTracker` when there are no updates (Canvas#372 / Folia#530) |
| [`2aee8627`](https://github.com/CraftCanvasMC/Canvas/commit/2aee8627) | `included` | `DONE` | Add `networking.strip-lore-from-entity-items` option in `GlobalConfiguration` and `EntityDataSerializers` to skip encoding item lore for dropped items/frames/displays (#368) |
| [`c43bd4ac`](https://github.com/CraftCanvasMC/Canvas/commit/c43bd4ac) | `included` | `DONE` | Use `TickThreadRunner#currentTickingWorldRegionizedData` field directly instead of `world.worldRegionData.get()` in `TickThread` entity checks |
| [`0d51fb8c`](https://github.com/CraftCanvasMC/Canvas/commit/0d51fb8c) | `included` | `DONE` | Add range-based `TickThread.isTickThreadFor(world, minX, minZ, maxX, maxZ, buf)` upfront in `CollisionUtil` to skip per-chunk thread checks |
| [`b54ce4d0`](https://github.com/CraftCanvasMC/Canvas/commit/b54ce4d0) | `included` | `DONE` | Add per-world `redstone.disable-signals` config option (`0005-Per-world-Redstone-Toggle.patch`) to short-circuit redstone signal queries (#365) |
| [`b679d034`](https://github.com/CraftCanvasMC/Canvas/commit/b679d034) | `included` | `DONE` | Add `canvas$nearestPlayerDistanceSqr` in `NaturalSpawner` using `regionizedWorldData.getLocalPlayers()` with early-out at `<= 576.0` |
| [`0bfe3590`](https://github.com/CraftCanvasMC/Canvas/commit/0bfe3590) | `included` | `DONE` | Suspend/resume flushing around `TickRegions` packet drain and track `canvas$flushSuspender` / `sentNonFlushPacketCount` in `ServerCommonPacketListenerImpl` |
| [`1d772418`](https://github.com/CraftCanvasMC/Canvas/commit/1d772418) | `included` | `DONE` | Avoid allocating a new `ObjectArrayList` copy of `localPlayers` when suspending/resuming flushing in `TickRegions` |
| [`0b3d2978`](https://github.com/CraftCanvasMC/Canvas/commit/0b3d2978) | `included` | `DONE` | Optimize `CraftEntityType` `MINECRAFT_TO_BUKKIT_KEY_CACHE` lookup (`putIfAbsent`) and enable `cacheMinecraft2BukkitEntityTypeConversion` by default |
| [`24034fe6`](https://github.com/CraftCanvasMC/Canvas/commit/24034fe6) | `included` | `DONE` | Cache `worldData.regionData.getCurrentTick()` in `ActivationRange`, `Entity`, and `PistonMovingBlockEntity` to avoid repeated `RegionizedServer.getCurrentTick()` thread lookups |
| [`6c907c03`](https://github.com/CraftCanvasMC/Canvas/commit/6c907c03) | `included` | `DONE` | Avoid copying entire `seenBy` set in `ChunkMap.TrackedEntity` by collecting only players that left before calling `removePlayer` |
| [`958848ff`](https://github.com/CraftCanvasMC/Canvas/commit/958848ff) | `included` | `DONE` | Batch consecutive `Connection` packet sends and flushes into a single Netty event-loop task (`0007-Batch-Connection-Packet-Writes.patch`) |
| [`846f94a9`](https://github.com/CraftCanvasMC/Canvas/commit/846f94a9) | `included` | `DONE` | Only call `chunkHolderManager.processTicketUpdates()` in `RegionizedTaskQueue` when chunk/global tasks actually executed |

---

## Deferred (3)

| Upstream | Status | Reason |
|---|---|---|
| [`fd6328d3`](https://github.com/CraftCanvasMC/Canvas/commit/fd6328d3) | `DEFERRED` | Large rewrite (~1,204 lines across 9 files): adds `MapDataCache` (256 lines) and reworks map holder tracking/unloading across `MapItemSavedData`, `Player`, `ServerPlayer`, `ServerEntity`, and `RegionizedServer` (Folia#540) |
| [`8f1bc5c1`](https://github.com/CraftCanvasMC/Canvas/commit/8f1bc5c1) | `DEFERRED` | Structural rewrite (~180+ lines): replaces Folia's per-player packet drain in `TickRegions` with an `ObjectHeapPriorityQueue<PacketSource>` oldest-packet-first drain system |
| [`7b701ef3`](https://github.com/CraftCanvasMC/Canvas/commit/7b701ef3) | `DEFERRED` | Large cross-cutting refactor (~416 lines across 9 patch files): caches `RegionizedWorldData` / `currentRegion` lookups across `ChunkHolderManager`, `RegionizedWorldData`, `ServerLevel`, `Level`, `LevelChunk`, etc. |

---

## Skipped (27 listed here; 33 total)

| Upstream | Reason |
|---|---|
| [`64c87f4e`](https://github.com/CraftCanvasMC/Canvas/commit/64c87f4e) | Upstream Paper ref bump (`e5fe7172` -> `9240f586`) + patch offset refresh only |
| [`2a3bf65c`](https://github.com/CraftCanvasMC/Canvas/commit/2a3bf65c) | Build/CI only: bumps Gradle wrapper to 9.8.0 |
| [`1a05366b`](https://github.com/CraftCanvasMC/Canvas/commit/1a05366b) | 26.3 Minecraft/Paper major version update (132 files, 19k lines); not applicable to 26.1.2 |
| [`5f177995`](https://github.com/CraftCanvasMC/Canvas/commit/5f177995) | Upstream Paper ref bump (`bd9daa8f` -> `03226a58`) + patch offset refresh only |
| [`46505a25`](https://github.com/CraftCanvasMC/Canvas/commit/46505a25) | Upstream Paper ref bump (`cc7ee9ae` -> `c927bd34`) + patch offset refresh only |
| [`ca9238f0`](https://github.com/CraftCanvasMC/Canvas/commit/ca9238f0) | Comment/header-only fixup: restores patch header description in `0004-Region-Threading.patch` |
| [`f52da325`](https://github.com/CraftCanvasMC/Canvas/commit/f52da325) | Upstream Paper ref bump (`e13b4b3d` -> `2d602d68`) + patch refresh (drops upstreamed LeafPile#13 patch) |
| [`346d02b1`](https://github.com/CraftCanvasMC/Canvas/commit/346d02b1) | Upstream Paper ref bump (`2d602d68` -> `4f490492`) + patch offset refresh only |
| [`b6f24868`](https://github.com/CraftCanvasMC/Canvas/commit/b6f24868) | Upstream Paper ref bump (`4f490492` -> `7e88a0da`) + patch offset refresh only |
| [`65042016`](https://github.com/CraftCanvasMC/Canvas/commit/65042016) | Upstream Paper ref bump (`7e88a0da` -> `5050b0f3`) + patch offset refresh only |
| [`86c64851`](https://github.com/CraftCanvasMC/Canvas/commit/86c64851) | Upstream Paper ref bump (`5050b0f3` -> `1a995d67`) + patch offset refresh only |
| [`efcf4af8`](https://github.com/CraftCanvasMC/Canvas/commit/efcf4af8) | Upstream Paper ref bump (`1a995d67` -> `da964e3d`) + patch offset refresh only |
| [`31a7f9ac`](https://github.com/CraftCanvasMC/Canvas/commit/31a7f9ac) | Upstream Paper ref bump (`da964e3d` -> `5184e9c0`) only |
| [`8c30aaf2`](https://github.com/CraftCanvasMC/Canvas/commit/8c30aaf2) | Build/CI only: adds `paperweight.patch-roulette-auth` in `build.gradle.kts` and `gradle.properties` |
| [`7ae3e107`](https://github.com/CraftCanvasMC/Canvas/commit/7ae3e107) | Upstream Paper ref bump (`5184e9c0` -> `63e41db9`) + patch offset refresh only |
| [`a8f528b0`](https://github.com/CraftCanvasMC/Canvas/commit/a8f528b0) | Upstream Paper ref bump (`63e41db9` -> `c22378f6`) + drops upstreamed `FoliaEntityScheduler`/`FoliaGlobalRegionScheduler` hunks |
| [`ab0721cc`](https://github.com/CraftCanvasMC/Canvas/commit/ab0721cc) | Upstream Paper ref bump (`c22378f6` -> `1eda666f`) only |
| [`e5eef446`](https://github.com/CraftCanvasMC/Canvas/commit/e5eef446) | Dead-code cleanup only: removes unused `moverType` field from `EntityMoveOutOfRegionException` |
| [`5af07a56`](https://github.com/CraftCanvasMC/Canvas/commit/5af07a56) | Dead-code cleanup only: removes empty `preCommonTeleportAsync()` override in `ServerPlayer` |
| [`80a997f4`](https://github.com/CraftCanvasMC/Canvas/commit/80a997f4) | Upstream Paper ref bump (`1eda666f` -> `d81ca50a`) + patch offset refresh only |
| [`23ea235d`](https://github.com/CraftCanvasMC/Canvas/commit/23ea235d) | Upstream Paper ref bump (`d81ca50a` -> `9ee1facb`) + patch offset refresh only |
| [`59357cb7`](https://github.com/CraftCanvasMC/Canvas/commit/59357cb7) | Upstream Paper ref bump (`9ee1facb` -> `c7097a98`) + patch offset refresh only |
| [`70574dff`](https://github.com/CraftCanvasMC/Canvas/commit/70574dff) | Upstream Paper ref bump (`c7097a98` -> `894b2e1e`) + patch offset refresh only |
| [`2bd1c4e9`](https://github.com/CraftCanvasMC/Canvas/commit/2bd1c4e9) | Upstream Paper ref bump (`894b2e1e` -> `f03aa8b3`) + drops upstreamed map-rework hunks |
| [`e42f3bcb`](https://github.com/CraftCanvasMC/Canvas/commit/e42f3bcb) | Upstream Paper ref bump (`f03aa8b3` -> `d749869f`) + patch offset refresh only |
| [`430b40f5`](https://github.com/CraftCanvasMC/Canvas/commit/430b40f5) | Upstream Paper ref bump (`d749869f` -> `d03ab77e`) + patch offset refresh only |
| [`7b8da22c`](https://github.com/CraftCanvasMC/Canvas/commit/7b8da22c) | Build/CI only: updates weaver plugin and Gradle wrapper |
