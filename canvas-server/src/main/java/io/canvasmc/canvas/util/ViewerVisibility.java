package io.canvasmc.canvas.util;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Tracks non-player entities that at least one viewer holds away from their
 * default visibility, so entity removal only walks the player list when a
 * player actually hid the removed entity.
 */
public final class ViewerVisibility {
    private static final Set<UUID> HELD = ConcurrentHashMap.newKeySet();

    private ViewerVisibility() {
    }

    /**
     * Records that a viewer holds the target away from its default visibility
     *
     * @param target
     *     the target's id
     */
    public static void held(final UUID target) {
        HELD.add(target);
    }

    /**
     * Forgets the target as it leaves the world
     *
     * @param target
     *     the target's id
     *
     * @return {@code true} if a viewer may still hold the target, so every
     *     viewer's entry for it has to be dropped, {@code false} if no viewer
     *     holds it
     */
    public static boolean release(final UUID target) {
        return HELD.remove(target);
    }
}
