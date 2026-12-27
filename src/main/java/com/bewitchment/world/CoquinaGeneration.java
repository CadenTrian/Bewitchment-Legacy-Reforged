package com.bewitchment.world;

import com.bewitchment.registry.ModCoquina;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraftforge.event.world.BiomeLoadingEvent;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public final class CoquinaGeneration {
    private static final RegistryObject<Feature<NoneFeatureConfiguration>> FEATURE =
            ElderWorldGeneration.FEATURES.register("coquina", Deposit::new);
    public static final RegistryObject<ConfiguredFeature<?, ?>> CONFIGURED =
            ElderWorldGeneration.CONFIGURED.register(
                    "coquina",
                    () ->
                            new ConfiguredFeature<>(
                                    FEATURE.get(), NoneFeatureConfiguration.INSTANCE));
    public static final RegistryObject<PlacedFeature> PLACED =
            ElderWorldGeneration.PLACED.register(
                    "coquina",
                    () ->
                            new PlacedFeature(
                                    Holder.direct(CONFIGURED.get()),
                                    List.of(InSquarePlacement.spread())));

    public static void init() {
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.addListener(
                CoquinaGeneration::onBiomeLoading);
    }

    private static void onBiomeLoading(BiomeLoadingEvent event) {
        if (WorldGenerationConfig.get().allowsBiome(event.getName())
                && (event.getCategory() == Biome.BiomeCategory.BEACH
                        || event.getCategory() == Biome.BiomeCategory.OCEAN))
            event.getGeneration()
                    .addFeature(
                            GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                            Holder.direct(PLACED.get()));
    }

    private static final class Deposit extends Feature<NoneFeatureConfiguration> {
        private Deposit() {
            super(NoneFeatureConfiguration.CODEC);
        }

        private static boolean eligible(WorldGenLevel world, BlockPos pos) {
            // FEATURES can read a much larger region than it can edit. A deep random walk
            // may leave both its starting biome and the writable 3x3 before it runs out of sand.
            if (world.isOutsideBuildHeight(pos) || !world.hasChunkAt(pos)) return false;
            if (world instanceof WorldGenRegion region
                    && region.getCenter().getChessboardDistance(new ChunkPos(pos)) > 1)
                return false;
            return world.getBlockState(pos).is(Blocks.SAND)
                    && world.getBiome(pos).value().getGenerationSettings().hasFeature(PLACED.get());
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
            if (!world.hasChunkAt(origin)) return false;
            var center =
                    new BlockPos(
                            origin.getX(),
                            world.getHeight(
                                            Heightmap.Types.OCEAN_FLOOR_WG,
                                            origin.getX(),
                                            origin.getZ())
                                    - 1,
                            origin.getZ());
            boolean placed = false;
            for (int depth = 0; depth < settings.depth() && eligible(world, center); depth++) {
                for (int blob = 0; blob < 3; blob++) {
                    int x = random.nextInt(2), y = random.nextInt(2), z = random.nextInt(2);
                    double radius = (x + y + z) / 3.0 + 0.5;
                    for (var p :
                            BlockPos.betweenClosed(
                                    center.offset(-x, -y, -z), center.offset(x, y, z))) {
                        if (p.distSqr(center) <= radius * radius && eligible(world, p))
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
