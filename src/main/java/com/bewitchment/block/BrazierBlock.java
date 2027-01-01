package com.bewitchment.block;

import net.minecraft.world.level.material.MapColor;
import com.bewitchment.machine.BrazierTile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class BrazierBlock extends BaseEntityBlock {
    public static final BooleanProperty HANGING = BooleanProperty.create("hanging"),
            LIT = BooleanProperty.create("lit");

    public BrazierBlock() {
        super(Properties.of().mapColor(MapColor.METAL).strength(5, 30).sound(SoundType.STONE).noOcclusion());
        registerDefaultState(stateDefinition.any().setValue(HANGING, false).setValue(LIT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(HANGING, LIT);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(HANGING, context.getClickedFace() == Direction.DOWN);
    }

    @Override
    public VoxelShape getShape(
            BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Block.box(3, 0, 3, 13, 16, 13);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BrazierTile(pos, state);
    }

    @Override
    public <T extends BlockEntity>
            net.minecraft.world.level.block.entity.BlockEntityTicker<T> getTicker(
                    Level level,
                    BlockState state,
                    net.minecraft.world.level.block.entity.BlockEntityType<T> type) {
        return level.isClientSide
                ? null
                : createTickerHelper(
                        type,
                        com.bewitchment.machine.ModMachines.BRAZIER.get(),
                        (world, pos, current, brazier) -> brazier.tick());
    }

    @Override
    public InteractionResult use(
            BlockState state,
            Level world,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hit) {
        if (player.isSpectator()
                || !player.getAbilities().mayBuild
                || !world.mayInteract(player, pos)
                || !player.mayUseItemAt(pos, hit.getDirection(), player.getItemInHand(hand)))
            return InteractionResult.FAIL;
        if (!world.isClientSide
                && player instanceof ServerPlayer
                && world.getBlockEntity(pos) instanceof BrazierTile)
            ((BrazierTile) world.getBlockEntity(pos)).use((ServerPlayer) player, hand);
        return InteractionResult.sidedSuccess(world.isClientSide);
    }

    @Override
    public void onRemove(
            BlockState state, Level world, BlockPos pos, BlockState next, boolean moving) {
        if (!state.is(next.getBlock())) {
            if (world.getBlockEntity(pos) instanceof BrazierTile)
                ((BrazierTile) world.getBlockEntity(pos)).dropContents();
            super.onRemove(state, world, pos, next, moving);
        }
    }

    @Override
    public void animateTick(BlockState state, Level world, BlockPos pos, net.minecraft.util.RandomSource random) {
        if (state.getValue(LIT) && random.nextDouble() < .33)
            for (int i = 0; i < 8; i++)
                world.addParticle(
                        net.minecraft.core.particles.ParticleTypes.CLOUD,
                        pos.getX() + .5 + random.nextGaussian() / 4,
                        pos.getY() + 1.2,
                        pos.getZ() + .5 + random.nextGaussian() / 4,
                        0,
                        .01,
                        0);
    }
}
