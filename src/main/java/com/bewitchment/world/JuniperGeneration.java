package com.bewitchment.world;

import com.bewitchment.registry.ModJuniper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraftforge.event.world.BiomeLoadingEvent;
import net.minecraftforge.registries.RegistryObject;
import java.util.*;

public final class JuniperGeneration {
    private static final RegistryObject<Feature<NoneFeatureConfiguration>> FEATURE = ElderWorldGeneration.FEATURES.register("juniper", Tree::new);
    private static final RegistryObject<Feature<NoneFeatureConfiguration>> WILD_FEATURE = ElderWorldGeneration.FEATURES.register("juniper_wild", Wild::new);
    public static final RegistryObject<ConfiguredFeature<?, ?>> TREE = ElderWorldGeneration.CONFIGURED.register("juniper", () -> new ConfiguredFeature<>(FEATURE.get(), NoneFeatureConfiguration.INSTANCE));
    public static final RegistryObject<ConfiguredFeature<?, ?>> WILD = ElderWorldGeneration.CONFIGURED.register("juniper_wild", () -> new ConfiguredFeature<>(WILD_FEATURE.get(), NoneFeatureConfiguration.INSTANCE));
    public static final RegistryObject<PlacedFeature> PLACED = ElderWorldGeneration.PLACED.register("juniper_wild", () -> new PlacedFeature(Holder.direct(WILD.get()),
            List.of(InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG), BiomeFilter.biome())));
    public static void init() { net.minecraftforge.common.MinecraftForge.EVENT_BUS.addListener(JuniperGeneration::onBiomeLoading); }
    private static void onBiomeLoading(BiomeLoadingEvent event) {
        if (event.getCategory() == Biome.BiomeCategory.SAVANNA && WorldGenerationConfig.get().allowsBiome(event.getName()))
            event.getGeneration().addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, Holder.direct(PLACED.get()));
    }
    public static final class Grower extends AbstractTreeGrower {
        @Override protected Holder<? extends ConfiguredFeature<?, ?>> getConfiguredFeature(Random random, boolean flowers) { return Holder.direct(TREE.get()); }
    }
    private static final class Wild extends Feature<NoneFeatureConfiguration> {
        private Wild() { super(NoneFeatureConfiguration.CODEC); }
        @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            if (!WorldGenerationConfig.get().allowsDimension(context.level().getLevel().dimension().location())) return false;
            double chance = WorldGenerationConfig.juniperChance();
            if (chance <= 0 || (chance < 1 && context.random().nextFloat() >= chance)) return false;
            return JuniperGeneration.TREE.get().place(context.level(), context.chunkGenerator(), context.random(), context.origin());
        }
    }
    /** Plan all logs and canopy availability before changing soil or blocks. */
    private static final class Tree extends Feature<NoneFeatureConfiguration> {
        private Tree() { super(NoneFeatureConfiguration.CODEC); }
        @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            var world = context.level(); var origin = context.origin(); var soil = origin.below();
            if (!available(world, soil) || !world.getBlockState(soil).canSustainPlant(world, soil, Direction.UP, (net.minecraftforge.common.IPlantable) ModJuniper.SAPLING.get())) return false;
            int height = 2 + context.random().nextInt(3);
            Set<BlockPos> logs = new LinkedHashSet<>(), leaves = new LinkedHashSet<>();
            for (int y = 0; y < height; y++) logs.add(origin.above(y));
            Direction branch = Direction.from2DDataValue(context.random().nextInt(4));
            BlockPos fork = origin.above(height).relative(branch);
            List<BlockPos> tips = new ArrayList<>();
            tips.add(fork); tips.add(fork.relative(branch.getOpposite(), 2));
            for (int i = 0; i < height / 2; i++) tips.add(fork.above().relative(branch, i + 1));
            logs.addAll(tips);
            for (BlockPos tip : tips) for (Direction face : Direction.values()) {
                leaves.add(tip.relative(face));
                for (Direction other : Direction.values())
                    if (other != Direction.DOWN && context.random().nextDouble() < 0.8) leaves.add(tip.relative(face).relative(other));
            }
            leaves.removeAll(logs);
            for (var pos : logs) if (!available(world, pos) || !replaceable(world.getBlockState(pos))) return false;
            for (var pos : leaves) if (!available(world, pos)) return false;
            var ground = world.getBlockState(soil);
            if (ground.is(net.minecraft.world.level.block.Blocks.GRASS_BLOCK) || ground.is(net.minecraft.world.level.block.Blocks.MYCELIUM))
                world.setBlock(soil, net.minecraft.world.level.block.Blocks.DIRT.defaultBlockState(), 3);
            for (var pos : logs) world.setBlock(pos, ModJuniper.WOOD.get().defaultBlockState(), 3);
            for (var pos : leaves) if (replaceable(world.getBlockState(pos))) {
                int distance = 7;
                for (var log : logs) distance = Math.min(distance, Math.abs(pos.getX() - log.getX()) + Math.abs(pos.getY() - log.getY()) + Math.abs(pos.getZ() - log.getZ()));
                if (distance < 7) world.setBlock(pos, ModJuniper.LEAVES.get().defaultBlockState().setValue(LeavesBlock.DISTANCE, distance), 3);
            }
            return true;
        }
        private static boolean available(WorldGenLevel world, BlockPos pos) { return !world.isOutsideBuildHeight(pos) && world.hasChunkAt(pos); }
        private static boolean replaceable(BlockState state) {
            return state.isAir() || state.is(BlockTags.LEAVES) || state.is(BlockTags.SAPLINGS) || (state.getMaterial().isReplaceable() && state.getFluidState().isEmpty());
        }
    }
    private JuniperGeneration() {}
}
