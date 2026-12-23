package com.skd.infotab;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;

import com.skd.infotab.CommonUtils.DimensionPosition;

/**
 * Configuration, stored as plain JSON in {@code config/info_tab.json}.
 * <p>
 * The keys and defaults mirror the NeoForge TOML spec, so a feature ported from one framework
 * keeps the same option names and values on the other one.
 * <p>
 * The file is created with the default values on the first launch and rewritten whenever it is
 * missing entries, so new options always show up with their default. Out of range integers are
 * clamped on load.
 */
public class Config {

    private static final String COMMENT_PREFIX = "_comment_";
    private static final String CONFIG_VERSION_KEY = "configVersion";
    private static final int CONFIG_VERSION = 1;
    private static final String CONFIG_VERSION_COMMENT =
            "Layout version of this file. When it is lower than the current one, every stored value is discarded and the defaults are written again";
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private static final List<Value<?>> VALUES = new ArrayList<>();

    public static final String MODID_REGEX = "^[a-z0-9_]+:[a-z0-9_/]+$";
    public static final String DEFAULT_LIST_FORMAT = "[%dim:name%]";
    public static final String BASE_DEFAULT_COLOR = "gold";
    public static final String BASE_OVERWORLD_COLOR = "green";
    public static final String BASE_NETHER_COLOR = "red";
    public static final String BASE_END_COLOR = "dark_purple";

    // General customization options
    public static final StringValue LIST_FORMAT = new StringValue(
            "listFormat", DEFAULT_LIST_FORMAT,
            "Format for displaying the dimension. Available tokens: %dim:id%, %dim:name%, %dim:namespace%, %dim:path%");
    public static final EnumValue<DimensionPosition> DIM_POSITION = new EnumValue<>(
            "dimPosition", DimensionPosition.APPEND,
            "Where to place the dimension tag relative to the player name");
    public static final BoolValue ENABLE_ALIASES = new BoolValue(
            "enableAliases", true,
            "Enable dimension aliases (custom names for dimensions)");
    public static final BoolValue SHOW_AFK = new BoolValue(
            "showAfk", true,
            "Show [AFK] prefix for inactive players in the tab list");
    public static final IntValue AFK_TIMEOUT_MINUTES = new IntValue(
            "afkTimeoutMinutes", 10, 1, 9999,
            "Minutes of inactivity before showing [AFK] prefix");
    public static final BoolValue SHOW_DIMENSION = new BoolValue(
            "showDimension", true,
            "Show dimension tag in the tab list");

    // Per-dimension color customization
    public static final BoolValue PER_DIM_COLOR = new BoolValue(
            "perDimColor", true,
            "Use different colors for different dimensions");
    public static final StringValue DEFAULT_COLOR = new StringValue(
            "defaultColor", BASE_DEFAULT_COLOR,
            "Default color for dimensions without a specific color. Can be Minecraft color names (gold, red, etc.) or hex (#FF0000)");
    public static final StringValue OVERWORLD_COLOR = new StringValue(
            "overworldColor", BASE_OVERWORLD_COLOR,
            "Color for the Overworld dimension");
    public static final StringValue NETHER_COLOR = new StringValue(
            "netherColor", BASE_NETHER_COLOR,
            "Color for the Nether dimension");
    public static final StringValue END_COLOR = new StringValue(
            "endColor", BASE_END_COLOR,
            "Color for the End dimension");

    // Customization for modded dimensions
    public static final StringListValue MODDED_DIMS = new StringListValue(
            "moddedDimensions",
            "List of modded dimension IDs to track (e.g., 'aether:the_aether')");
    public static final StringListValue DIM_ALIASES = new StringListValue(
            "dimAliases",
            "Dimension aliases in the format 'dimension_id:alias'. Example: 'aether:the_aether:Aether'");

    // Extra customization options
    public static final StringListValue CUSTOM_COLORS = new StringListValue(
            "customColors",
            "Custom colors for specific dimensions. Format: 'dimension_id:hex_or_name'. Example: 'aether:the_aether:#00FFFF'");

    static {
        VALUES.add(LIST_FORMAT);
        VALUES.add(DIM_POSITION);
        VALUES.add(ENABLE_ALIASES);
        VALUES.add(SHOW_AFK);
        VALUES.add(AFK_TIMEOUT_MINUTES);
        VALUES.add(SHOW_DIMENSION);
        VALUES.add(PER_DIM_COLOR);
        VALUES.add(DEFAULT_COLOR);
        VALUES.add(OVERWORLD_COLOR);
        VALUES.add(NETHER_COLOR);
        VALUES.add(END_COLOR);
        VALUES.add(MODDED_DIMS);
        VALUES.add(DIM_ALIASES);
        VALUES.add(CUSTOM_COLORS);
    }

    /**
     * Reads {@code config/info_tab.json}, creating it with the defaults when it does not exist
     * and rewriting it when entries are missing. Values that are out of range are clamped.
     * <p>
     * Files written by an older layout (no {@code configVersion} or a lower one) are discarded
     * entirely and rewritten with the current defaults, so renamed or re-purposed options can never
     * keep a stale value.
     */
    public static void load() {
        Path file = FabricLoader.getInstance().getConfigDir().resolve("info_tab.json");
        JsonObject root = null;
        boolean stored = false;
        boolean rewrite = !Files.exists(file);

        if (!rewrite) {
            try (Reader reader = Files.newBufferedReader(file)) {
                var parsed = JsonParser.parseReader(reader);
                if (parsed.isJsonObject()) {
                    root = parsed.getAsJsonObject();
                    stored = true;
                } else {
                    rewrite = true;
                }
            } catch (Exception e) {
                InfoTab.LOGGER.error("Failed to read Info TAB config {}, using defaults", file, e);
                rewrite = true;
            }
        }

        if (stored && !isUpToDate(root)) {
            InfoTab.LOGGER.info("Info TAB config is from an older layout, resetting it to the new defaults");
            for (Value<?> value : VALUES) {
                value.reset();
            }
            rewrite = true;
        } else if (stored) {
            for (Value<?> value : VALUES) {
                if (!value.load(root)) {
                    rewrite = true;
                }
            }
        }

        if (rewrite) {
            try {
                Files.createDirectories(file.getParent());
                JsonObject out = new JsonObject();
                out.addProperty(COMMENT_PREFIX + CONFIG_VERSION_KEY, CONFIG_VERSION_COMMENT);
                out.addProperty(CONFIG_VERSION_KEY, CONFIG_VERSION);
                for (Value<?> value : VALUES) {
                    value.save(out);
                }
                try (Writer writer = Files.newBufferedWriter(file)) {
                    GSON.toJson(out, writer);
                }
            } catch (Exception e) {
                InfoTab.LOGGER.error("Failed to write Info TAB config {}", file, e);
            }
        }
    }

    /**
     * @return {@code true} when the file was written by this or a newer layout
     */
    private static boolean isUpToDate(JsonObject root) {
        if (!root.has(CONFIG_VERSION_KEY) || !root.get(CONFIG_VERSION_KEY).isJsonPrimitive()) {
            return false;
        }
        try {
            return root.get(CONFIG_VERSION_KEY).getAsInt() >= CONFIG_VERSION;
        } catch (Exception e) {
            return false;
        }
    }

    private abstract static class Value<T> {

        protected final String key;
        protected final String comment;
        protected final T defaultValue;
        protected T value;

        Value(String key, T defaultValue, String comment) {
            this.key = key;
            this.comment = comment;
            this.defaultValue = defaultValue;
            this.value = defaultValue;
        }

        /**
         * Restores the built in default, discarding whatever was stored in the file
         */
        void reset() {
            value = defaultValue;
        }

        /**
         * @return {@code true} when the key was present in the file and could be read
         */
        abstract boolean load(JsonObject root);

        abstract void save(JsonObject root);
    }

    public static class BoolValue extends Value<Boolean> {

        BoolValue(String key, boolean defaultValue, String comment) {
            super(key, defaultValue, comment);
        }

        public boolean get() {
            return value;
        }

        public void set(boolean value) {
            this.value = value;
        }

        @Override
        boolean load(JsonObject root) {
            if (!root.has(key) || !root.get(key).isJsonPrimitive()) {
                return false;
            }
            try {
                value = root.get(key).getAsBoolean();
            } catch (Exception e) {
                return false;
            }
            return true;
        }

        @Override
        void save(JsonObject root) {
            root.addProperty(COMMENT_PREFIX + key, comment);
            root.addProperty(key, value);
        }
    }

    public static class IntValue extends Value<Integer> {

        private final int min;
        private final int max;

        IntValue(String key, int defaultValue, int min, int max, String comment) {
            super(key, defaultValue, comment);
            this.min = min;
            this.max = max;
        }

        public int get() {
            return value;
        }

        public void set(int value) {
            this.value = Math.max(min, Math.min(max, value));
        }

        @Override
        boolean load(JsonObject root) {
            if (!root.has(key) || !root.get(key).isJsonPrimitive()) {
                return false;
            }
            int parsed;
            try {
                parsed = root.get(key).getAsInt();
            } catch (Exception e) {
                return false;
            }
            value = Math.max(min, Math.min(max, parsed));
            return true;
        }

        @Override
        void save(JsonObject root) {
            root.addProperty(COMMENT_PREFIX + key, comment);
            root.addProperty(key, value);
        }
    }

    public static class StringValue extends Value<String> {

        StringValue(String key, String defaultValue, String comment) {
            super(key, defaultValue, comment);
        }

        public String get() {
            return value;
        }

        public void set(String value) {
            this.value = value == null ? defaultValue : value;
        }

        @Override
        boolean load(JsonObject root) {
            if (!root.has(key) || !root.get(key).isJsonPrimitive()) {
                return false;
            }
            try {
                value = root.get(key).getAsString();
            } catch (Exception e) {
                return false;
            }
            return true;
        }

        @Override
        void save(JsonObject root) {
            root.addProperty(COMMENT_PREFIX + key, comment);
            root.addProperty(key, value);
        }
    }

    public static class EnumValue<T extends Enum<T>> extends Value<T> {

        private final T[] values;

        EnumValue(String key, T defaultValue, String comment) {
            super(key, defaultValue, comment);
            this.values = defaultValue.getDeclaringClass().getEnumConstants();
        }

        public T get() {
            return value;
        }

        public void set(T value) {
            this.value = value == null ? defaultValue : value;
        }

        @Override
        boolean load(JsonObject root) {
            if (!root.has(key) || !root.get(key).isJsonPrimitive()) {
                return false;
            }
            try {
                String stored = root.get(key).getAsString();
                value = Arrays.stream(values)
                        .filter(candidate -> candidate.name().equals(stored))
                        .findFirst()
                        .orElse(defaultValue);
            } catch (Exception e) {
                return false;
            }
            return true;
        }

        @Override
        void save(JsonObject root) {
            root.addProperty(COMMENT_PREFIX + key, comment);
            root.addProperty(key, value.name());
        }
    }

    public static class StringListValue extends Value<List<? extends String>> {

        StringListValue(String key, String comment) {
            super(key, new ArrayList<String>(), comment);
        }

        @SuppressWarnings("unchecked")
        public List<String> get() {
            return (List<String>) value;
        }

        public void set(List<String> value) {
            this.value = value == null ? new ArrayList<String>() : new ArrayList<>(value);
        }

        @Override
        boolean load(JsonObject root) {
            if (!root.has(key) || !root.get(key).isJsonArray()) {
                return false;
            }
            List<String> parsed = new ArrayList<>();
            for (JsonElement element : root.getAsJsonArray(key)) {
                if (!element.isJsonPrimitive()) {
                    return false;
                }
                parsed.add(element.getAsString());
            }
            value = parsed;
            return true;
        }

        @Override
        void save(JsonObject root) {
            root.addProperty(COMMENT_PREFIX + key, comment);
            root.add(key, GSON.toJsonTree(value));
        }
    }
}
