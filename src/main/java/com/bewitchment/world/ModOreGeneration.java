package com.bewitchment.world;

import com.bewitchment.registry.ModBlocks;

import net.minecraft.core.Holder;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.minecraftforge.event.world.BiomeLoadingEvent;
import net.minecraftforge.registries.RegistryObject;

import java.util.*;

public final class ModOreGeneration {
    public static final Map<String, RegistryObject<PlacedFeature>> ORES = new LinkedHashMap<>();

    static {
        add("silver", ModBlocks.SILVER_ORE);
        add("amethyst", ModBlocks.AMETHYST_ORE);
        add("garnet", ModBlocks.GARNET_ORE);
        add("opal", ModBlocks.OPAL_ORE);
        add("salt", ModBlocks.SALT_ORE);
    }

    private static void add(String name, RegistryObject<Block> block) {
        var feature =
                ElderWorldGeneration.FEATURES.register(
                        name + "_ore", () -> new OreAttempts(name, block));
        var configured =
                ElderWorldGeneration.CONFIGURED.register(
                        name + "_ore",
                        () ->
                                new ConfiguredFeature<>(
                                        feature.get(), NoneFeatureConfiguration.INSTANCE));
        ORES.put(
                name,
                ElderWorldGeneration.PLACED.register(
                        name + "_ore",
                        () -> new PlacedFeature(Holder.direct(configured.get()), List.of())));
    }

    public static void init() {
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.addListener(
                ModOreGeneration::onBiomeLoading);
    }

    private static void onBiomeLoading(BiomeLoadingEvent event) {
        if (!WorldGenerationConfig.get().allowsBiome(event.getName())) return;
        if (event.getCategory() == Biome.BiomeCategory.NETHER
                || event.getCategory() == Biome.BiomeCategory.THEEND
                || event.getCategory() == Biome.BiomeCategory.NONE) return;
        ORES.values()
                .forEach(
                        ore ->
                                event.getGeneration()
                                        .addFeature(
                                                GenerationStep.Decoration.UNDERGROUND_ORES,
                                                Holder.direct(ore.get())));
    }

    /** Settings remain restart-scoped while registered IDs stay present even when disabled. */
    private static final class OreAttempts extends Feature<NoneFeatureConfiguration> {
        private final String name;
        private final RegistryObject<Block> block;

        private OreAttempts(String name, RegistryObject<Block> block) {
            super(NoneFeatureConfiguration.CODEC);
            this.name = name;
            this.block = block;
        }

        @Override
        public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            if (!WorldGenerationConfig.get()
                    .allowsDimension(context.level().getLevel().dimension().location()))
                return false;
            var settings = WorldGenerationConfig.ore(name);
            int min = Math.max(settings.minY(), context.level().getMinBuildHeight());
            int max = Math.min(settings.maxY(), context.level().getMaxBuildHeight());
            if (!settings.enabled() || max <= min) return false;
            var state = block.get().defaultBlockState();
            var placement = ORES.get(name).get();
            var vein =
                    new ConfiguredFeature<>(
                            Feature.ORE,
                            new OreConfiguration(
                                    List.of(
                                            OreConfiguration.target(
                                                    new TagMatchTest(
                                                            BlockTags.STONE_ORE_REPLACEABLES),
                                                    state),
                                            OreConfiguration.target(
                                                    new TagMatchTest(
                                                            BlockTags.DEEPSLATE_ORE_REPLACEABLES),
                                                    state)),
                                    settings.size()));
            boolean placed = false;
            for (int i = 0; i < settings.attempts(); i++) {
                var pos =
                        new net.minecraft.core.BlockPos(
                                context.origin().getX() + context.random().nextInt(16),
                                min + context.random().nextInt(max - min),
                                context.origin().getZ() + context.random().nextInt(16));
                // This feature samples several independent heights and columns. Check each
                // vein origin, since a neighboring biome can add the feature to this chunk.
                if (context.level().hasChunkAt(pos)
                        && context.level()
                                .getBiome(pos)
                                .value()
                                .getGenerationSettings()
                                .hasFeature(placement))
                    placed |=
                            vein.place(
                                    context.level(),
                                    context.chunkGenerator(),
                                    context.random(),
                                    pos);
            }
            return placed;
        }
    }

    private ModOreGeneration() {}
}
