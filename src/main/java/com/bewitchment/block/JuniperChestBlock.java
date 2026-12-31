package com.bewitchment.block;

import com.bewitchment.machine.JuniperChestTile;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.Containers;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.*;
import net.minecraft.core.*;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.*;
import net.minecraft.world.*;

/** Independent, keyed chest; adjacent chests never merge. */
public final class JuniperChestBlock extends BaseEntityBlock {
    @Override public <T extends BlockEntity> net.minecraft.world.level.block.entity.BlockEntityTicker<T> getTicker(net.minecraft.world.level.Level world, BlockState state, net.minecraft.world.level.block.entity.BlockEntityType<T> type) {
        return world.isClientSide ? createTickerHelper(type, com.bewitchment.machine.ModMachines.JUNIPER_CHEST.get(), JuniperChestTile::clientTick) : null;
    }
    @Override public void tick(BlockState state, net.minecraft.server.level.ServerLevel world, BlockPos pos, net.minecraft.util.RandomSource random) {
        if (world.getBlockEntity(pos) instanceof JuniperChestTile chest) chest.recheckOpen();
    }
    public static final DirectionProperty FACING=BlockStateProperties.HORIZONTAL_FACING;
    private static final VoxelShape SHAPE=Block.box(1,0,1,15,14,15);
    public JuniperChestBlock(){super(Properties.copy(Blocks.CHEST).strength(2.5F,Integer.MAX_VALUE));registerDefaultState(stateDefinition.any().setValue(FACING,Direction.NORTH));}
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState> builder){builder.add(FACING);}
    @Override public BlockState getStateForPlacement(net.minecraft.world.item.context.BlockPlaceContext context){return defaultBlockState().setValue(FACING,context.getHorizontalDirection().getOpposite());}
    @Override public BlockEntity newBlockEntity(BlockPos pos,BlockState state){return new JuniperChestTile(pos,state);}
    @Override public RenderShape getRenderShape(BlockState state){return RenderShape.ENTITYBLOCK_ANIMATED;}
    @Override public VoxelShape getShape(BlockState state,net.minecraft.world.level.BlockGetter world,BlockPos pos,CollisionContext context){return SHAPE;}
    @Override public PushReaction getPistonPushReaction(BlockState state){return PushReaction.BLOCK;}
    @Override public BlockState rotate(BlockState state,Rotation rotation){return state.setValue(FACING,rotation.rotate(state.getValue(FACING)));}
    @Override public BlockState mirror(BlockState state,Mirror mirror){return state.rotate(mirror.getRotation(state.getValue(FACING)));}
    @Override public void setPlacedBy(net.minecraft.world.level.Level world,BlockPos pos,BlockState state,LivingEntity placer,ItemStack stack){
        super.setPlacedBy(world,pos,state,placer,stack);
        if(stack.hasCustomHoverName() && world.getBlockEntity(pos) instanceof JuniperChestTile)((JuniperChestTile)world.getBlockEntity(pos)).setCustomName(stack.getHoverName());
        JuniperLocks.placed(world,pos,placer);
    }
    @Override public InteractionResult use(BlockState state,net.minecraft.world.level.Level world,BlockPos pos,Player player,InteractionHand hand,BlockHitResult hit){
        if(player.isShiftKeyDown() && !player.getItemInHand(hand).isEmpty())return InteractionResult.PASS;
        if(!world.isClientSide && world.getBlockEntity(pos) instanceof JuniperChestTile)player.openMenu((JuniperChestTile)world.getBlockEntity(pos));
        return InteractionResult.sidedSuccess(world.isClientSide);
    }
    @Override public float getDestroyProgress(BlockState state,Player player,net.minecraft.world.level.BlockGetter world,BlockPos pos){return JuniperLocks.access(player,world,pos,false)?super.getDestroyProgress(state,player,world,pos):0;}
    @Override public void onRemove(BlockState state,net.minecraft.world.level.Level world,BlockPos pos,BlockState replacement,boolean moving){
        if(!state.is(replacement.getBlock())){
            BlockEntity tile=world.getBlockEntity(pos);
            if(!world.isClientSide && tile instanceof JuniperChestTile)Containers.dropContents(world,pos,(JuniperChestTile)tile);
            super.onRemove(state,world,pos,replacement,moving);
        }
    }
}
