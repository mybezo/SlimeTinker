package io.github.sefiraat.slimetinker.utils;

import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

/**
 * Resolves item ids for both the old InfinityExpansion (plain ids) and
 * InfinityExpansion2 (ids prefixed with "IE_", some renamed).
 */
public final class InfinityCompat {

    private static final String IE2_PREFIX = "IE_";
    private static final Map<String, String> RENAMED = Map.of("INFINITE_INGOT", "INFINITY_INGOT");

    private InfinityCompat() {
        throw new UnsupportedOperationException("Utility Class");
    }

    /** The id of the item that actually exists on this server (falls back to the given id). */
    @NotNull
    public static String id(@NotNull String id) {
        String renamed = RENAMED.getOrDefault(id, id);
        if (SlimefunItem.getById(IE2_PREFIX + renamed) != null) {
            return IE2_PREFIX + renamed;
        }
        if (SlimefunItem.getById(IE2_PREFIX + id) != null) {
            return IE2_PREFIX + id;
        }
        return id;
    }

    @NotNull
    public static SlimefunItem item(@NotNull String id) {
        SlimefunItem item = SlimefunItem.getById(id(id));
        if (item == null) {
            throw new IllegalStateException("Infinity item not found: " + id);
        }
        return item;
    }
}
