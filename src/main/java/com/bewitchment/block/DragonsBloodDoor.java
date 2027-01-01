package com.bewitchment.block;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import com.bewitchment.machine.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.util.RandomSource;
public final class DragonsBloodDoor extends DoorBlock implements EntityBlock {
    public DragonsBloodDoor() { super(Properties.copy(Blocks.OAK_DOOR), BlockSetType.OAK); }
    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return state.getValue(HALF) == net.minecraft.world.level.block.state.properties.DoubleBlockHalf.LOWER ? new DragonsBloodSigilTile(pos, state) : null; }
    @Override public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return !level.isClientSide && type == ModMachines.DRAGONS_BLOOD_SIGIL.get() ? (world, pos, current, tile) -> ((DragonsBloodSigilTile)tile).tick() : null;
    }
    @Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (player.isSpectator()) return InteractionResult.PASS;
        var tile = DragonsBloodSigils.tile(state, level, pos);
        if (tile != null) tile.activate(player, hand, hit);
        return super.use(state, level, pos, player, hand, hit);
    }
    @Override public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) { DragonsBloodSigils.particles(state, level, pos); }
}
