package com.bewitchment.block;

import com.bewitchment.machine.CauldronTile;
import com.bewitchment.machine.ModMachines;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class WitchesCauldronBlock extends Block implements EntityBlock {
    public static final BooleanProperty FILLED = BooleanProperty.create("filled");
    public static final BooleanProperty LAVA = BooleanProperty.create("lava");
    private static final VoxelShape SHAPE =
            Shapes.or(
                    Block.box(0, 0, 0, 16, 5, 16),
                    Block.box(0, 0, 0, 2, 11, 16),
                    Block.box(14, 0, 0, 16, 11, 16),
                    Block.box(0, 0, 0, 16, 11, 2),
                    Block.box(0, 0, 14, 16, 11, 16));

    public WitchesCauldronBlock() {
        super(Properties.copy(Blocks.CAULDRON).noOcclusion());
        registerDefaultState(stateDefinition.any().setValue(FILLED, false).setValue(LAVA, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FILLED, LAVA);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CauldronTile(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> type) {
        return !level.isClientSide && type == ModMachines.CAULDRON.get()
                ? (world, pos, current, tile) -> ((CauldronTile) tile).tick()
                : null;
    }

    @Override
    public VoxelShape getShape(
            BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    private static boolean fluidContainer(ItemStack stack) {
        return stack.is(Items.GLASS_BOTTLE)
                || stack.is(Items.BUCKET)
                || stack.is(Items.LAVA_BUCKET)
                || stack.is(Items.WATER_BUCKET);
    }

    @Override
    public InteractionResult use(
            BlockState state,
            Level world,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hit) {
        if (!player.isAlive() || player.isSpectator()) return InteractionResult.PASS;
        ItemStack stack = player.getItemInHand(hand);
        // Let Minecraft try the other hand before reporting status or consuming the click.
        if (hand == InteractionHand.MAIN_HAND
                && !fluidContainer(stack)
                && fluidContainer(player.getOffhandItem())) return InteractionResult.PASS;
        if (world.isClientSide) return InteractionResult.SUCCESS;
        if (!(world.getBlockEntity(pos) instanceof CauldronTile cauldron))
            return InteractionResult.PASS;
        boolean lavaBucket = stack.is(Items.LAVA_BUCKET);
        if (stack.is(Items.GLASS_BOTTLE)
                && !player.isShiftKeyDown()
                && player instanceof ServerPlayer serverPlayer) {
            ItemStack output = cauldron.bottle(serverPlayer, hand);
            if (!output.isEmpty()) {
                stack.shrink(1);
                if (stack.isEmpty()) player.setItemInHand(hand, output);
                else if (!player.getInventory().add(output)) player.drop(output, false);
                world.playSound(null, pos, SoundEvents.BOTTLE_FILL, SoundSource.BLOCKS, 1, 1);
            }
        } else if ((stack.is(Items.WATER_BUCKET) || lavaBucket) && cauldron.fill(lavaBucket)) {
            player.setItemInHand(
                    hand, ItemUtils.createFilledResult(stack, player, new ItemStack(Items.BUCKET)));
            world.playSound(
                    null,
                    pos,
                    lavaBucket ? SoundEvents.BUCKET_EMPTY_LAVA : SoundEvents.BUCKET_EMPTY,
                    SoundSource.BLOCKS,
                    1,
                    1);
        } else if (stack.is(Items.BUCKET) && cauldron.drainClean()) {
            player.setItemInHand(
                    hand,
                    ItemUtils.createFilledResult(
                            stack,
                            player,
                            new ItemStack(
                                    state.getValue(LAVA)
                                            ? Items.LAVA_BUCKET
                                            : Items.WATER_BUCKET)));
            world.playSound(
                    null,
                    pos,
                    state.getValue(LAVA) ? SoundEvents.BUCKET_FILL_LAVA : SoundEvents.BUCKET_FILL,
                    SoundSource.BLOCKS,
                    1,
                    1);
        } else if (stack.isEmpty()) {
            player.displayClientMessage(
                    new TranslatableComponent(
                            "cauldron.bewitchment.status",
                            cauldron.getHeat(),
                            cauldron.getIngredientCount(),
                            new TranslatableComponent(
                                    cauldron.isLava()
                                            ? "cauldron.bewitchment.lava"
                                            : cauldron.isFailed()
                                                    ? "cauldron.bewitchment.failed"
                                                    : cauldron.isBrewing()
                                                            ? "cauldron.bewitchment.brewing"
                                                            : "cauldron.bewitchment.instructions")),
                    true);
        }
        return InteractionResult.CONSUME;
    }

    @Override
    public void onRemove(
            BlockState state, Level world, BlockPos pos, BlockState replacement, boolean moving) {
        if (!state.is(replacement.getBlock())) {
            BlockEntity tile = world.getBlockEntity(pos);
            if (!world.isClientSide && tile instanceof CauldronTile)
                ((CauldronTile) tile).dropContents();
        }
        super.onRemove(state, world, pos, replacement, moving);
    }
}
