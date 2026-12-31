package com.bewitchment.world;

import com.bewitchment.block.DragonsBloodLog;
import com.bewitchment.registry.*;

import net.minecraft.core.*;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import net.minecraftforge.common.IPlantable;
import net.minecraftforge.registries.RegistryObject;

import java.util.*;

public final class DragonTree extends Feature<NoneFeatureConfiguration> {
    private static final RegistryObject<Feature<NoneFeatureConfiguration>> FEATURE = ElderWorldGeneration.FEATURES.register("dragons_blood", DragonTree::new);
    public static final RegistryObject<ConfiguredFeature<?, ?>> TREE = ElderWorldGeneration.CONFIGURED.register("dragons_blood",
            () -> new ConfiguredFeature<>(FEATURE.get(), NoneFeatureConfiguration.INSTANCE));
    public DragonTree() { super(NoneFeatureConfiguration.CODEC); }
    public static void init() {}
    @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        var world = context.level(); var origin = context.origin(); var random = context.random();
        BlockPos soil = origin.below();
        if (!available(world, soil) || !world.getBlockState(soil).canSustainPlant(world, soil, Direction.UP, (IPlantable) ModDragonTree.SAPLING.get())) return false;
        int height = 3 + random.nextInt(2), branches = 3 + random.nextInt(2);
        Set<BlockPos> logs = new LinkedHashSet<>(), leaves = new LinkedHashSet<>();
        for (int y = 0; y < height; y++) logs.add(origin.above(y));
        if (random.nextDouble() < 0.7) for (Direction face : Direction.Plane.HORIZONTAL) logs.add(origin.relative(face));
        BlockPos top = origin.above(height);
        for (int y = 0; y < branches; y++) {
            logs.add(top.above(y));
            for (Direction face : Direction.Plane.HORIZONTAL) logs.add(top.relative(face, y + 1).above(y));
            for (int x : new int[]{-1, 1}) for (int z : new int[]{-1, 1}) logs.add(top.offset(x * y, y, z * y));
        }
        for (int y = 1; y <= branches; y++)
            for (int x = -y; x <= y; x++) for (int z = -y; z <= y; z++) leaves.add(top.offset(x, y, z));
        for (int x = 1 - branches; x < branches; x++) for (int z = 1 - branches; z < branches; z++) leaves.add(top.offset(x, branches + 1, z));
        leaves.removeAll(logs);
        for (BlockPos pos : logs) if (!available(world, pos) || !replaceable(world.getBlockState(pos))) return false;
        for (BlockPos pos : leaves) if (!available(world, pos)) return false;
        BlockState ground = world.getBlockState(soil);
        if (ground.is(Blocks.GRASS_BLOCK) || ground.is(Blocks.MYCELIUM)) world.setBlock(soil, Blocks.DIRT.defaultBlockState(), 3);
        for (BlockPos pos : logs) world.setBlock(pos, ModBlocks.DRAGONS_BLOOD_WOOD.get().defaultBlockState().setValue(DragonsBloodLog.NATURAL, true), 3);
        for (BlockPos pos : leaves) if (replaceable(world.getBlockState(pos))) {
            int distance = 7;
            for (BlockPos log : logs) distance = Math.min(distance, Math.abs(pos.getX()-log.getX()) + Math.abs(pos.getY()-log.getY()) + Math.abs(pos.getZ()-log.getZ()));
            if (distance < 7) world.setBlock(pos, ModDragonTree.LEAVES.get().defaultBlockState().setValue(LeavesBlock.DISTANCE, distance), 3);
        }
        return true;
    }
    private static boolean available(WorldGenLevel world, BlockPos pos) { return !world.isOutsideBuildHeight(pos) && LoadedChunks.at(world, pos); }
    private static boolean replaceable(BlockState state) { return state.isAir() || state.is(BlockTags.LEAVES) || state.is(BlockTags.SAPLINGS) || (state.getMaterial().isReplaceable() && state.getFluidState().isEmpty()); }
    public static final class Grower extends AbstractTreeGrower {
        @Override protected Holder<? extends ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource random, boolean flowers) { return Holder.direct(TREE.get()); }
    }
}