package com.bewitchment.block;

import com.bewitchment.world.LoadedChunks;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.material.Material;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

public class BlueInkCapBlock extends BushBlock {
    public BlueInkCapBlock() { super(Properties.copy(Blocks.RED_MUSHROOM).sound(SoundType.SLIME_BLOCK).randomTicks()); }
    protected BlueInkCapBlock(Properties properties) { super(properties.randomTicks()); }
    @Override protected boolean mayPlaceOn(BlockState state, BlockGetter world, BlockPos pos) { return state.getMaterial() == Material.DIRT || super.mayPlaceOn(state, world, pos); }
    @Override public net.minecraft.world.phys.shapes.VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos,
            net.minecraft.world.phys.shapes.CollisionContext context) {
        return Block.box(3.2, 0, 3.2, 12.8, 9.6, 12.8);
    }
    @Override public void randomTick(BlockState state, ServerLevel world, BlockPos origin, RandomSource random) {
        BlockPos target = PlantSpread.choose(origin, random,
                pos -> !world.isOutsideBuildHeight(pos) && LoadedChunks.at(world, pos) && world.getWorldBorder().isWithinBounds(pos),
                pos -> world.getBlockState(pos).is(this),
                pos -> world.isEmptyBlock(pos) && defaultBlockState().canSurvive(world, pos));
        if (target != null) world.setBlock(target, defaultBlockState(), 3);
    }
}