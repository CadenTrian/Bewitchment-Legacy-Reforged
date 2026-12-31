package com.bewitchment.block;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.*;
import net.minecraft.core.*;
import net.minecraft.world.phys.shapes.*;
import net.minecraft.world.*;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.sounds.*;

public final class CandleBlock extends Block {
    private static final VoxelShape CANDLE_SHAPE = Block.box(6.08, 0, 6.08, 9.92, 8, 9.92);
    private static final VoxelShape CANDELABRA_SHAPE = Block.box(1, 0, 1, 15, 18, 15);
    public static final BooleanProperty LIT = BooleanProperty.create("lit");
    private final boolean candelabra;
    public CandleBlock(boolean candelabra) {
        super((candelabra ? Properties.copy(Blocks.IRON_BLOCK)
                : Properties.copy(Blocks.WHITE_WOOL)).strength(1, 1).noOcclusion().lightLevel(state -> state.getValue(LIT) ? 9 : 0));
        this.candelabra = candelabra;
        registerDefaultState(stateDefinition.any().setValue(LIT, false));
    }
    public boolean isCandelabra() { return candelabra; }
    public int altarBonus() { return (int) (64 * (candelabra ? 1.225 : 1.125)); }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) { builder.add(LIT); }
    @Override public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return candelabra ? CANDELABRA_SHAPE : CANDLE_SHAPE;
    }
    @Override public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) { return Block.canSupportCenter(world, pos.below(), Direction.UP); }
    @Override public BlockState updateShape(BlockState state, Direction face, BlockState neighbor, LevelAccessor world, BlockPos pos, BlockPos other) {
        return face == Direction.DOWN && !canSurvive(state, world, pos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, face, neighbor, world, pos, other);
    }
    @Override public PushReaction getPistonPushReaction(BlockState state) { return PushReaction.DESTROY; }
    @Override public float getEnchantPowerBonus(BlockState state, LevelReader world, BlockPos pos) { return candelabra ? 1.5F : 0.5F; }
    @Override public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        boolean lit = state.getValue(LIT);
        ItemStack stack = player.getItemInHand(hand);
        boolean allowed = !player.isSpectator() && player.getAbilities().mayBuild && world.mayInteract(player, pos)
                && player.mayUseItemAt(pos, hit.getDirection(), stack);
        return CandleInteraction.use(lit, stack.getItem() == Items.FLINT_AND_STEEL, allowed, world.isClientSide,
                () -> world.setBlock(pos, state.setValue(LIT, !lit), 3),
                () -> stack.hurtAndBreak(1, player, entity -> entity.broadcastBreakEvent(hand)),
                () -> world.playSound(null, pos, lit ? SoundEvents.FIRE_EXTINGUISH : SoundEvents.FLINTANDSTEEL_USE,
                        SoundSource.BLOCKS, CandleInteraction.volume(lit), CandleInteraction.pitch(lit, world.random)));
    }    @Override public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
        if (!state.getValue(LIT)) return;
        world.addParticle(ParticleTypes.FLAME, pos.getX() + 0.5, pos.getY() + (candelabra ? 1.175 : 0.7), pos.getZ() + 0.5, 0, 0, 0);
        if (candelabra) for (Direction direction : Direction.Plane.HORIZONTAL)
            world.addParticle(ParticleTypes.FLAME, pos.getX() + 0.5 + direction.getStepX() * 0.375, pos.getY() + 1.075, pos.getZ() + 0.5 + direction.getStepZ() * 0.375, 0, 0, 0);
    }
}
