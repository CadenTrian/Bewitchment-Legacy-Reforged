package com.bewitchment.machine;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.item.ItemStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;

public final class PlacedItemTile extends BlockEntity {
    private ItemStack item = ItemStack.EMPTY;
    public PlacedItemTile(BlockPos pos, BlockState state) { super(ModMachines.PLACED_ITEM.get(), pos, state); }
    public ItemStack getItem() { return item.copy(); }
    public void setItem(ItemStack stack) { item = stack.copy(); if (!item.isEmpty()) item.setCount(1); changed(); }
    public ItemStack takeItem() { ItemStack result = item; item = ItemStack.EMPTY; changed(); return result; }
    private void changed() { setChanged(); if (level != null) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3); }
    @Override protected void saveAdditional(CompoundTag tag) { super.saveAdditional(tag); tag.put("Item", item.save(new CompoundTag())); }
    @Override public void load(CompoundTag tag) { super.load(tag); item = ItemStack.of(tag.getCompound("Item")); if (!item.isEmpty()) item.setCount(1); }
    @Override public CompoundTag getUpdateTag() { return saveWithoutMetadata(); }
    @Override public ClientboundBlockEntityDataPacket getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
}
