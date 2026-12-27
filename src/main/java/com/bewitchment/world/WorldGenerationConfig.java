package com.bewitchment.world;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.ForgeConfigSpec;
import java.util.List;
import java.util.Set;

/** Restart-scoped settings for the natural generation currently ported. */
public final class WorldGenerationConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue ENABLED;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> DIMENSIONS, BIOME_BLACKLIST;
    public static final ForgeConfigSpec.DoubleValue ELDER_CHANCE;
    public static final ForgeConfigSpec.DoubleValue MOSS_CHANCE;
    private static volatile double mossChance;
    public static final ForgeConfigSpec.DoubleValue CYPRESS_CHANCE;
    public static final ForgeConfigSpec.DoubleValue JUNIPER_CHANCE;
    private static volatile double juniperChance;
    private static volatile double cypressChance;
    public static final ForgeConfigSpec.DoubleValue COQUINA_CHANCE;
    public static final ForgeConfigSpec.IntValue COQUINA_DEPTH;
    private static volatile CoquinaSettings coquina;
    public static final java.util.Map<String, Ore> ORES = new java.util.LinkedHashMap<>();
    private static volatile java.util.Map<String, OreSettings> oreSettings;
    private static volatile Settings active;
    static {
        var b = new ForgeConfigSpec.Builder();
        b.comment("Restart the game or server to change natural generation in new chunks.",
                "Controls ores, coquina, Spanish moss and wild elder, cypress and juniper trees.",
                "Sapling growth is unaffected.").push("worldgen");
        ENABLED = b.worldRestart().define("enabled", true);
        DIMENSIONS = b.comment("Allowed dimension IDs; empty disables natural generation.").worldRestart()
                .defineListAllowEmpty(List.of("dimensions"), () -> List.of("minecraft:overworld"), WorldGenerationConfig::validId);
        BIOME_BLACKLIST = b.worldRestart().defineListAllowEmpty(List.of("biomeBlacklist"), () -> List.<String>of(), WorldGenerationConfig::validId);
        b.push("ores");
        ORES.put("silver", new Ore(b, "silver", 7, 12, 10, 128));
        ORES.put("amethyst", new Ore(b, "amethyst", 6, 2, 10, 42));
        ORES.put("garnet", new Ore(b, "garnet", 6, 2, 12, 42));
        ORES.put("opal", new Ore(b, "opal", 6, 2, 16, 42));
        ORES.put("salt", new Ore(b, "salt", 5, 10, 10, 120));
        b.pop().push("trees");
        ELDER_CHANCE = b.comment("Probability of one elder attempt per forest chunk; 0 disables.")
                .worldRestart().defineInRange("elderChance", 0.01, 0, 1);
        CYPRESS_CHANCE = b.comment("Probability of one cypress attempt per taiga chunk; 0 disables.")
                .worldRestart().defineInRange("cypressChance", 0.01, 0, 1);
        JUNIPER_CHANCE = b.comment("Probability of one juniper attempt per savanna chunk; 0 disables.")
                .worldRestart().defineInRange("juniperChance", 0.01, 0, 1);
        b.pop().push("coquina");
        COQUINA_CHANCE = b.comment("Probability of one sandy deposit attempt per beach/ocean chunk; 0 disables.")
                .worldRestart().defineInRange("chance", 1.0 / 6.0, 0, 1);
        COQUINA_DEPTH = b.comment("Maximum downward random-walk steps; only sand is replaced.")
                .worldRestart().defineInRange("maxDepthSteps", 8, 1, 32);
        b.pop().push("spanishMoss");
        MOSS_CHANCE = b.comment("Probability of one moss scan per swamp chunk; 0 disables generation, not growth.").worldRestart().defineInRange("chance", 1.0, 0, 1);
        b.pop().pop();
        SPEC = b.build();
    }
    private static boolean validId(Object value) {
        return value instanceof String s && s.contains(":") && ResourceLocation.tryParse(s) != null;
    }
    public record Settings(boolean enabled, Set<String> dimensions, Set<String> biomeBlacklist, double elderChance) {
        public Settings {
            dimensions = Set.copyOf(dimensions);
            biomeBlacklist = Set.copyOf(biomeBlacklist);
        }
        public boolean allowsDimension(ResourceLocation id) { return enabled && dimensions.contains(id.toString()); }
        public boolean allowsBiome(ResourceLocation id) { return enabled && (id == null || !biomeBlacklist.contains(id.toString())); }
    }
    public static void capture() {
        var snapshot = new java.util.LinkedHashMap<String, OreSettings>();
        ORES.forEach((name, ore) -> {
            var settings = new OreSettings(ore.size.get(), ore.attempts.get(), ore.minY.get(), ore.maxY.get());
            if (settings.maxY() <= settings.minY()) com.mojang.logging.LogUtils.getLogger().warn("Bewitchment: {} generation disabled: maxYExclusive must exceed minY", name);
            snapshot.put(name, settings);
        });
        oreSettings = java.util.Map.copyOf(snapshot);
        coquina = new CoquinaSettings(COQUINA_CHANCE.get(), COQUINA_DEPTH.get());
        cypressChance = CYPRESS_CHANCE.get();
        juniperChance = JUNIPER_CHANCE.get();
        mossChance = MOSS_CHANCE.get();
        active = new Settings(ENABLED.get(), Set.copyOf(DIMENSIONS.get()), Set.copyOf(BIOME_BLACKLIST.get()), ELDER_CHANCE.get());
    }
    public static OreSettings ore(String name) { return oreSettings.get(name); }
    public record CoquinaSettings(double chance, int depth) {}
    public static CoquinaSettings coquina() { return coquina; }
    public static double cypressChance() { return cypressChance; }
    public static double mossChance() { return mossChance; }
    public static double juniperChance() { return juniperChance; }
    public static final class Ore {
        public final ForgeConfigSpec.IntValue size, attempts, minY, maxY;
        private Ore(ForgeConfigSpec.Builder b, String name, int size, int attempts, int min, int max) {
            b.push(name);
            this.size = b.comment("Maximum vein size; 0 disables.").worldRestart().defineInRange("veinSize", size, 0, 64);
            this.attempts = b.comment("Attempts per chunk; 0 disables.").worldRestart().defineInRange("attempts", attempts, 0, 127);
            minY = b.comment("Inclusive starting height. Veins may extend beyond this range.").worldRestart().defineInRange("minY", min, -64, 319);
            maxY = b.comment("Exclusive upper starting height; must exceed minY.").worldRestart().defineInRange("maxYExclusive", max, -63, 320);
            b.pop();
        }
    }
    public record OreSettings(int size, int attempts, int minY, int maxY) {
        public boolean enabled() { return size > 0 && attempts > 0 && maxY > minY; }
    }
    public static Settings get() {
        if (active == null) throw new IllegalStateException("Worldgen settings not captured");
        return active;
    }
    private WorldGenerationConfig() {}
}
