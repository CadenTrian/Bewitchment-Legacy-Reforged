package com.bewitchment.item;
import com.bewitchment.world.LoadedChunks;
import com.bewitchment.block.GlyphBlock;
import com.bewitchment.registry.*;
import net.minecraft.core.*;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
public final class ChalkItem extends Item {
    private final int type;
    public ChalkItem(int type) { super(new Properties().durability(128).tab(ModItems.TAB)); this.type = type; }
    public int glyphType() { return type; }
    @Override public boolean isRepairable(ItemStack stack) { return false; }
    @Override public boolean isValidRepairItem(ItemStack stack, ItemStack ingredient) { return false; }
    @Override public InteractionResult useOn(UseOnContext context) {
        Level world = context.getLevel(); Player player = context.getPlayer();
        if (player == null || player.isSpectator() || !player.getAbilities().mayBuild || context.getClickedFace() != Direction.UP) return InteractionResult.PASS;
        BlockPos clicked = context.getClickedPos();
        BlockPos pos = world.getBlockState(clicked).canBeReplaced(new BlockPlaceContext(context)) ? clicked : clicked.above();
        if (world.isOutsideBuildHeight(pos) || !LoadedChunks.at(world, pos)
                || !world.getWorldBorder().isWithinBounds(pos)) return InteractionResult.FAIL;
        BlockState previous = world.getBlockState(pos);
        if (!ChalkPlacement.canReplace(previous, !world.getFluidState(pos).isEmpty())
                || !world.mayInteract(player, pos) || !player.mayUseItemAt(pos, Direction.UP, context.getItemInHand())) return InteractionResult.FAIL;
        BlockState state = ModRituals.GLYPH.get().defaultBlockState().setValue(GlyphBlock.TYPE, type)
                .setValue(GlyphBlock.LETTER, GlyphBlock.letter(pos)).setValue(GlyphBlock.FACING, Direction.from2DDataValue(world.random.nextInt(4)));
        if (!state.canSurvive(world, pos)) return InteractionResult.FAIL;
        return com.bewitchment.block.BlockInteractionCommit.apply(true, world.isClientSide,
                () -> world.setBlock(pos, state, 3), () -> {
                    world.playSound(null, pos, ModSounds.CHALK_SCRIBBLE.get(), SoundSource.BLOCKS, .5F, 1 + world.random.nextFloat() * .5F);
                    if (!player.isCreative()) context.getItemInHand().hurtAndBreak(1, player, p -> p.broadcastBreakEvent(context.getHand()));
                });
    }
    @Override public boolean isEnchantable(ItemStack stack) { return false; }
    @Override public boolean isBookEnchantable(ItemStack stack, ItemStack book) { return false; }
    @Override public boolean canApplyAtEnchantingTable(ItemStack stack, net.minecraft.world.item.enchantment.Enchantment enchantment) { return false; }
}

