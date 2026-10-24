package com.bewitchment.world;

import net.minecraft.util.math.*;
import net.minecraft.world.ISeedReader;
import net.minecraft.world.gen.ChunkGenerator;
import net.minecraft.world.gen.feature.*;
import java.util.Random;

/** Preserve existing template placements when a neighboring chunk decorates later. */
public final class StructureSafeLakes extends LakesFeature {
    public StructureSafeLakes() { super(BlockStateFeatureConfig.CODEC); }
    @Override public boolean place(ISeedReader world, ChunkGenerator generator, Random random,
                                   BlockPos origin, BlockStateFeatureConfig config) {
        BlockPos bottom = origin;
        // Same vertical search as vanilla; consume no random numbers.
        while (bottom.getY() > 5 && world.isEmptyBlock(bottom)) bottom = bottom.below();
        if (bottom.getY() <= 4) return false;
        bottom = bottom.below(4);
        // Vanilla also changes the block immediately below its carved cavity.
        MutableBoundingBox affected = new MutableBoundingBox(bottom.getX(), bottom.getY()-1, bottom.getZ(),
                bottom.getX()+15, bottom.getY()+7, bottom.getZ()+15);
        if (StructurePlacementData.get(world.getLevel()).intersects(affected)) return false;
        return super.place(world, generator, random, origin, config);
    }

    public static ConfiguredFeature<?, ?> protect(ConfiguredFeature<?, ?> original, Feature<BlockStateFeatureConfig> safe) {
        if (original.feature == Feature.LAKE)
            return safe.configured((BlockStateFeatureConfig)original.config);
        if (original.feature == Feature.DECORATED && original.config instanceof DecoratedFeatureConfig) {
            DecoratedFeatureConfig decorated = (DecoratedFeatureConfig)original.config;
            ConfiguredFeature<?, ?> inner = decorated.feature.get();
            ConfiguredFeature<?, ?> replacement = protect(inner, safe);
            if (replacement != inner)
                return Feature.DECORATED.configured(new DecoratedFeatureConfig(() -> replacement, decorated.decorator));
        }
        return original;
    }
}