package com.bewitchment.block;

import com.bewitchment.machine.DistilleryTile;
import com.bewitchment.machine.ModMachines;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.*;
import net.minecraftforge.network.NetworkHooks;

public final class DistilleryBlock extends Block implements EntityBlock {
    public static final BooleanProperty IN_USE=BooleanProperty.create("in_use");
    public static final DirectionProperty FACING=BlockStateProperties.HORIZONTAL_FACING;
    private static final VoxelShape SHAPE=Block.box(0,0,4,16,15,12);
    public DistilleryBlock() {
        super(Properties.copy(Blocks.IRON_BLOCK).strength(5,6).requiresCorrectToolForDrops().noOcclusion());
        registerDefaultState(stateDefinition.any().setValue(FACING,Direction.NORTH).setValue(IN_USE,false));
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState> b) {b.add(FACING,IN_USE);}
    @Override public BlockState getStateForPlacement(BlockPlaceContext c) {return defaultBlockState().setValue(FACING,c.getHorizontalDirection().getOpposite());}
    @Override public BlockEntity newBlockEntity(BlockPos pos,BlockState state) {return new DistilleryTile(pos,state);}
    @Override public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level,BlockState state,BlockEntityType<T> type) {
        return !level.isClientSide && type==ModMachines.DISTILLERY.get() ? (world,pos,s,tile)->((DistilleryTile)tile).tick() : null;
    }
    @Override public VoxelShape getShape(BlockState s,BlockGetter world,BlockPos pos,CollisionContext c) {return s.getValue(FACING).getAxis() == Direction.Axis.X ? Block.box(4,0,0,12,15,16) : SHAPE;}
    @Override public InteractionResult use(BlockState s,Level world,BlockPos pos,Player player,InteractionHand hand,BlockHitResult hit) {
        if(!world.isClientSide && world.getBlockEntity(pos) instanceof DistilleryTile oven) NetworkHooks.openScreen((ServerPlayer)player,oven);
        return InteractionResult.sidedSuccess(world.isClientSide);
    }
    @Override public void onRemove(BlockState state,Level world,BlockPos pos,BlockState replacement,boolean moving) {
        if(!state.is(replacement.getBlock())) {
            if(!world.isClientSide && world.getBlockEntity(pos) instanceof DistilleryTile oven)
                for(int i=0;i<13;i++) Containers.dropItemStack(world,pos.getX(),pos.getY(),pos.getZ(),oven.inventory.getStackInSlot(i));
            super.onRemove(state,world,pos,replacement,moving);
        }
    }
    @Override public BlockState rotate(BlockState s,Rotation r) {return s.setValue(FACING,r.rotate(s.getValue(FACING)));}
    @Override public BlockState mirror(BlockState s,Mirror m) {return s.rotate(m.getRotation(s.getValue(FACING)));}
}
