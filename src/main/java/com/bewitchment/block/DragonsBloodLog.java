package com.bewitchment.block;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.registry.ModItems;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.core.*;
import net.minecraft.world.*;
import net.minecraft.world.level.*;
import net.minecraft.sounds.*;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.*;
import net.minecraft.world.level.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;

public final class DragonsBloodLog extends RotatedPillarBlock {
    public static final BooleanProperty NATURAL = BooleanProperty.create("natural");
    public static final BooleanProperty SLASHED = BooleanProperty.create("slashed");
    public DragonsBloodLog() {
        super(Properties.copy(Blocks.OAK_LOG).randomTicks());
        registerDefaultState(stateDefinition.any().setValue(AXIS, Direction.Axis.Y).setValue(NATURAL, false).setValue(SLASHED, false));
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder); builder.add(NATURAL, SLASHED);
    }
    @Override public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack tool = player.getItemInHand(hand);
        boolean eligible = !player.isSpectator() && player.getAbilities().mayBuild && world.mayInteract(player, pos)
                && player.mayUseItemAt(pos, hit.getDirection(), tool) && tool.getItem() == ModItems.BOLINE.get()
                && state.getValue(NATURAL) && !state.getValue(SLASHED);
        return BlockInteractionCommit.apply(eligible, world.isClientSide,
                () -> world.setBlock(pos, state.setValue(SLASHED, true), 3), () -> {
                    tool.hurtAndBreak(1, player, wearer -> wearer.broadcastBreakEvent(hand));
                    world.playSound(null, pos, SoundEvents.WOOD_HIT, SoundSource.BLOCKS, 1, 1);
                });
    }    @Override public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (state.getValue(NATURAL) && state.getValue(SLASHED) && random.nextInt(100) <= 7) {
            BlockPos drop = pos.relative(Direction.from2DDataValue(random.nextInt(4)));
            if (LoadedChunks.at(world, drop)) Block.popResource(world, drop, new ItemStack(ModItems.DRAGONS_BLOOD_RESIN.get()));
        }
    }
    @Override public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) { return 5; }
    @Override public int getFireSpreadSpeed(BlockState state, BlockGetter world, BlockPos pos, Direction face) { return 5; }
}
