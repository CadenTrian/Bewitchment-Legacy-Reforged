package com.bewitchment.world;

import com.bewitchment.registry.ModBlocks;

import net.minecraft.core.*;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public final class MossGeneration {
    private static final RegistryObject<Feature<NoneFeatureConfiguration>> FEATURE =
            ElderWorldGeneration.FEATURES.register("spanish_moss", Moss::new);
    public static final RegistryObject<ConfiguredFeature<?, ?>> CONFIGURED =
            ElderWorldGeneration.CONFIGURED.register(
                    "spanish_moss",
                    () ->
                            new ConfiguredFeature<>(
                                    FEATURE.get(), NoneFeatureConfiguration.INSTANCE));
    public static final RegistryObject<PlacedFeature> PLACED =
            ElderWorldGeneration.PLACED.register(
                    "spanish_moss",
                    () -> new PlacedFeature(Holder.direct(CONFIGURED.get()), List.of()));

    // Called at mod construction to register the static features before registry freeze.
    public static void init() {}

    private static final class Moss extends Feature<NoneFeatureConfiguration> {
        private Moss() {
            super(NoneFeatureConfiguration.CODEC);
        }

        @Override
        public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            var world = context.level();
            if (!WorldGenerationConfig.get()
                    .allowsDimension(world.getLevel().dimension().location())) return false;
            double chance = WorldGenerationConfig.mossChance();
            if (chance <= 0 || (chance < 1 && context.random().nextFloat() >= chance)) return false;
            int x = (context.origin().getX() >> 4) * 16 + 8,
                    z = (context.origin().getZ() >> 4) * 16 + 8;
            boolean placed = false;
            // Preserve the legacy swamp canopy scan while respecting actual level bounds.
            for (int y = Math.max(64, world.getMinBuildHeight());
                    y < Math.min(128, world.getMaxBuildHeight());
                    y++) {
                var pos = new BlockPos(x, y, z);
                if (!LoadedChunks.at(world, pos) || !world.isEmptyBlock(pos)) continue;
                for (var face : Direction.Plane.HORIZONTAL) {
                    if (!LoadedChunks.at(world, pos.relative(face))
                            || !VineBlock.isAcceptableNeighbour(world, pos.relative(face), face))
                        continue;
                    var state =
                            ModBlocks.SPANISH_MOSS
                                    .get()
                                    .defaultBlockState()
                                    .setValue(VineBlock.getPropertyForFace(face), true);
                    for (int length = 0;
                            length < 5
                                    && !world.isOutsideBuildHeight(pos)
                                    && LoadedChunks.at(world, pos)
                                    && world.isEmptyBlock(pos);
                            length++, pos = pos.below()) {
                        // The decorator merges nearby biome lists, including swamps across a
                        // border.
                        if (!world.getBiome(pos)
                                        .value()
                                        .getGenerationSettings()
                                        .hasFeature(PLACED.get())
                                || !world.setBlock(pos, state, 2)) break;
                        placed = true;
                    }
                    break;
                }
            }
            return placed;
        }
    }

    private MossGeneration() {}
}
