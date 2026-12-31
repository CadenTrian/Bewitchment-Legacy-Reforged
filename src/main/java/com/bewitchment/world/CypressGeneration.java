package com.bewitchment.world;

import com.bewitchment.registry.ModCypress;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.*;

import net.minecraftforge.registries.RegistryObject;

import java.util.*;

public final class CypressGeneration {
    private static final RegistryObject<Feature<NoneFeatureConfiguration>> FEATURE = ElderWorldGeneration.FEATURES.register("cypress", Tree::new);
    private static final RegistryObject<Feature<NoneFeatureConfiguration>> WILD_FEATURE = ElderWorldGeneration.FEATURES.register("cypress_wild", Wild::new);
    public static final RegistryObject<ConfiguredFeature<?, ?>> TREE = ElderWorldGeneration.CONFIGURED.register("cypress", () -> new ConfiguredFeature<>(FEATURE.get(), NoneFeatureConfiguration.INSTANCE));
    public static final RegistryObject<ConfiguredFeature<?, ?>> WILD = ElderWorldGeneration.CONFIGURED.register("cypress_wild", () -> new ConfiguredFeature<>(WILD_FEATURE.get(), NoneFeatureConfiguration.INSTANCE));
    public static final RegistryObject<PlacedFeature> PLACED = ElderWorldGeneration.PLACED.register("cypress_wild", () -> new PlacedFeature(Holder.direct(WILD.get()),
            List.of(InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG), BiomeFilter.biome())));
    // Called at mod construction to register the static features before registry freeze.
    public static void init() {}

    public static final class Grower extends AbstractTreeGrower {
        @Override protected Holder<? extends ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource random, boolean flowers) { return Holder.direct(TREE.get()); }
    }
    private static final class Wild extends Feature<NoneFeatureConfiguration> {
        private Wild() { super(NoneFeatureConfiguration.CODEC); }
        @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            if (!WorldGenerationConfig.get().allowsDimension(context.level().getLevel().dimension().location())) return false;
            double chance = WorldGenerationConfig.cypressChance();
            if (chance <= 0 || (chance < 1 && context.random().nextFloat() >= chance)) return false;
            return CypressGeneration.TREE.get().place(context.level(), context.chunkGenerator(), context.random(), context.origin());
        }
    }
    /** Plan all logs and canopy availability before changing soil or blocks. */
    private static final class Tree extends Feature<NoneFeatureConfiguration> {
        private Tree() { super(NoneFeatureConfiguration.CODEC); }
        @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            var world = context.level(); var origin = context.origin(); var soil = origin.below();
            if (!available(world, soil) || !world.getBlockState(soil).canSustainPlant(world, soil, Direction.UP, (net.minecraftforge.common.IPlantable) ModCypress.SAPLING.get())) return false;
            int height = 5 + context.random().nextInt(9);
            Set<BlockPos> logs = new LinkedHashSet<>(), leaves = new LinkedHashSet<>();
            for (int y = 0; y < height; y++) logs.add(origin.above(y));
            for (int y = -height + 2; y < 2; y++) for (int x = -1; x <= 1; x++) for (int z = -1; z <= 1; z++) {
                boolean cross = y <= -1, core = y > -1, full = y >= -height + 3 && y <= -height / 2;
                if ((core && z == 0 && x == 0) || full || (cross && (z == 0 || x == 0))) leaves.add(origin.above(height).offset(x, y, z));
            }
            leaves.removeAll(logs);
            for (var pos : logs) if (!available(world, pos) || !replaceable(world.getBlockState(pos))) return false;
            for (var pos : leaves) if (!available(world, pos)) return false;
            var ground = world.getBlockState(soil);
            if (ground.is(net.minecraft.world.level.block.Blocks.GRASS_BLOCK) || ground.is(net.minecraft.world.level.block.Blocks.MYCELIUM))
                world.setBlock(soil, net.minecraft.world.level.block.Blocks.DIRT.defaultBlockState(), 3);
            for (var pos : logs) world.setBlock(pos, ModCypress.WOOD.get().defaultBlockState(), 3);
            for (var pos : leaves) if (replaceable(world.getBlockState(pos))) {
                int distance = 7;
                for (var log : logs) distance = Math.min(distance, Math.abs(pos.getX() - log.getX()) + Math.abs(pos.getY() - log.getY()) + Math.abs(pos.getZ() - log.getZ()));
                if (distance < 7) world.setBlock(pos, ModCypress.LEAVES.get().defaultBlockState().setValue(LeavesBlock.DISTANCE, distance), 3);
            }
            return true;
        }
        private static boolean available(WorldGenLevel world, BlockPos pos) { return !world.isOutsideBuildHeight(pos) && LoadedChunks.at(world, pos); }
        private static boolean replaceable(BlockState state) {
            return state.isAir() || state.is(BlockTags.LEAVES) || state.is(BlockTags.SAPLINGS) || (state.getMaterial().isReplaceable() && state.getFluidState().isEmpty());
        }
    }
    private CypressGeneration() {}
}
