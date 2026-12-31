package com.bewitchment.item;
import com.bewitchment.world.LoadedChunks;
import com.bewitchment.machine.SigilKind;
import com.bewitchment.registry.ModItems;
import com.bewitchment.registry.ModBlocks;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.NonNullList;
import java.util.Map;
/** Each sigil retains its own identity while sharing a placed block. */
public final class ChestSigilItem extends BlockItem {
    public final SigilKind kind;
    public ChestSigilItem(SigilKind kind) { super(ModBlocks.SIGIL.get(), new Properties().tab(ModItems.TAB)); this.kind = kind; }
    @Override public String getDescriptionId() { return "item." + kind.id().replace(':', '.'); }
    @Override public void fillItemCategory(CreativeModeTab tab, NonNullList<ItemStack> items) { if (allowedIn(tab)) items.add(new ItemStack(this)); }
    @Override public void registerBlocks(Map<Block, Item> map, Item item) {}
    @Override public void removeFromBlockToItemMap(Map<Block, Item> map, Item item) {}
    @Override protected net.minecraft.sounds.SoundEvent getPlaceSound(BlockState state, net.minecraft.world.level.Level level, net.minecraft.core.BlockPos pos, net.minecraft.world.entity.player.Player player) { return com.bewitchment.registry.ModSounds.CHALK_SCRIBBLE.get(); }
    @Override protected boolean canPlace(BlockPlaceContext context, BlockState state) {
        var player = context.getPlayer(); var level = context.getLevel(); var pos = context.getClickedPos();
        return player != null && player.getAbilities().mayBuild && !player.isSpectator()
                && LoadedChunks.at(level, pos) && level.getWorldBorder().isWithinBounds(pos) && level.getFluidState(pos).isEmpty()
                && level.mayInteract(player, pos) && player.mayUseItemAt(pos, context.getClickedFace(), context.getItemInHand())
                && super.canPlace(context, state);
    }
}

