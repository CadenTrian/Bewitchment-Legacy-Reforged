package com.bewitchment.block;

import com.bewitchment.machine.DragonsBloodSigilTile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;

public final class DragonsBloodSigils {
    public static DragonsBloodSigilTile tile(BlockState state, BlockGetter world, BlockPos pos) {
        BlockPos base = state.getBlock() instanceof DragonsBloodDoor && state.getValue(DoorBlock.HALF) == DoubleBlockHalf.UPPER ? pos.below() : pos;
        return world.getBlockState(base).is(state.getBlock()) && world.getBlockEntity(base) instanceof DragonsBloodSigilTile tile ? tile : null;
    }
    static void particles(BlockState state, Level world, BlockPos pos) {
        var tile = tile(state, world, pos);
        if (tile != null && tile.hasSigil()) world.addParticle(ParticleTypes.ENTITY_EFFECT, pos.getX(), pos.getY(), pos.getZ(), 1, 0, 0);
    }
    private DragonsBloodSigils() {}
}
