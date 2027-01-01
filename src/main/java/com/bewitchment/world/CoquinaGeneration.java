package com.bewitchment.world;

import com.bewitchment.registry.ModCoquina;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import net.minecraftforge.registries.RegistryObject;

public final class CoquinaGeneration {
    private static final RegistryObject<Feature<NoneFeatureConfiguration>> FEATURE =
            ElderWorldGeneration.FEATURES.register("coquina", Deposit::new);
    public static final ResourceKey<ConfiguredFeature<?, ?>> CONFIGURED = WorldgenFeatures.configured("coquina");
    public static final ResourceKey<PlacedFeature> PLACED = WorldgenFeatures.placed("coquina");

    // Called at mod construction to register the static features before registry freeze.
    public static void init() {}

    private static final class Deposit extends Feature<NoneFeatureConfiguration> {
        private Deposit() {
            super(NoneFeatureConfiguration.CODEC);
        }

        private static boolean eligible(WorldGenLevel world, BlockPos pos, PlacedFeature placement) {
            // FEATURES can read a much larger region than it can edit. A deep random walk
            // may leave both its starting biome and the writable 3x3 before it runs out of sand.
            if (world.isOutsideBuildHeight(pos) || !LoadedChunks.at(world, pos)) return false;
            if (world instanceof WorldGenRegion region
                    && region.getCenter().getChessboardDistance(new ChunkPos(pos)) > 1)
                return false;
            return world.getBlockState(pos).is(Blocks.SAND)
                    && world.getBiome(pos).value().getGenerationSettings().hasFeature(placement);
        }

        @Override
        public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            var world = context.level();
            if (!WorldGenerationConfig.get()
                    .allowsDimension(world.getLevel().dimension().location())) return false;
            var settings = WorldGenerationConfig.coquina();
            var random = context.random();
            if (settings.chance() <= 0
                    || (settings.chance() < 1 && random.nextFloat() >= settings.chance()))
                return false;
            var origin = context.origin();
            if (!LoadedChunks.at(world, origin)) return false;
            var center =
                    new BlockPos(
                            origin.getX(),
                            world.getHeight(
                                            Heightmap.Types.OCEAN_FLOOR_WG,
                                            origin.getX(),
                                            origin.getZ())
                                    - 1,
                            origin.getZ());
            var placement = WorldgenFeatures.placement(world, PLACED);
            boolean placed = false;
            for (int depth = 0; depth < settings.depth() && eligible(world, center, placement); depth++) {
                for (int blob = 0; blob < 3; blob++) {
                    int x = random.nextInt(2), y = random.nextInt(2), z = random.nextInt(2);
                    double radius = (x + y + z) / 3.0 + 0.5;
                    for (var p :
                            BlockPos.betweenClosed(
                                    center.offset(-x, -y, -z), center.offset(x, y, z))) {
                        if (p.distSqr(center) <= radius * radius && eligible(world, p, placement))
                            placed |=
                                    world.setBlock(p, ModCoquina.RAW.get().defaultBlockState(), 2);
                    }
                    center =
                            center.offset(
                                    random.nextInt(2) - 1,
                                    -random.nextInt(2),
                                    random.nextInt(2) - 1);
                }
                center = center.below();
            }
            return placed;
        }
    }

    private CoquinaGeneration() {}
}
