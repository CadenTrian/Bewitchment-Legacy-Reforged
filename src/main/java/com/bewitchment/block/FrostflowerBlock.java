package com.bewitchment.block;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.material.Material;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.*;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

public final class FrostflowerBlock extends BlueInkCapBlock {
    public FrostflowerBlock() { super(Properties.copy(Blocks.DANDELION).sound(SoundType.SNOW)); }
    @Override protected boolean mayPlaceOn(BlockState state, BlockGetter world, BlockPos pos) {
        return super.mayPlaceOn(state, world, pos) || state.getMaterial() == Material.TOP_SNOW || state.getMaterial() == Material.SNOW;
    }
    @Override public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
        if (random.nextBoolean()) world.addParticle(ParticleTypes.ITEM_SNOWBALL, pos.getX() + random.nextDouble(), pos.getY() + random.nextDouble(), pos.getZ() + random.nextDouble(), 0, 0, 0);
    }
}
