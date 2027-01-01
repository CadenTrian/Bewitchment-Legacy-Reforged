package com.bewitchment.machine;

import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.*;
import net.minecraftforge.items.wrapper.PlayerMainInvWrapper;

public final class PoppetShelfTile extends BlockEntity {
    public final ShelfInventory inventory = new ShelfInventory(this::changed);
    private LazyOptional<IItemHandler> capability = LazyOptional.of(() -> inventory);
    private boolean capsInvalid;
    private boolean transferring;

    public PoppetShelfTile(net.minecraft.core.BlockPos pos, BlockState state) {
        super(ModMachines.POPPET_SHELF.get(), pos, state);
    }

    private void changed() {
        setChanged();
        if (level != null && !level.isClientSide)
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
    }

    public void interact(Player player, int slot) {
        if (level == null
                || level.isClientSide
                || player.level() != level
                || capsInvalid
                || isRemoved()
                || transferring
                || slot < 0
                || slot >= inventory.getSlots()) return;
        transferring = true;
        try {
            if (inventory.getStackInSlot(slot).isEmpty()) {
                ItemStack held = player.getMainHandItem();
                ItemStack remaining = inventory.insertItem(slot, held, false);
                player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, remaining);
            } else {
                take(player, slot);
            }
        } finally {
            transferring = false;
        }
        player.getInventory().setChanged();
    }

    private void take(Player player, int slot) {
        // Forge's giveItemToPlayer does not report a cancelled overflow drop. Transfer
        // only what fits first, keeping the remainder on the shelf until its drop succeeds.
        ItemStack preview = inventory.extractItem(slot, 64, true);
        ItemStack overflow =
                ItemHandlerHelper.insertItemStacked(
                        new PlayerMainInvWrapper(player.getInventory()), preview, true);
        int fits = preview.getCount() - overflow.getCount();
        if (fits > 0)
            ItemHandlerHelper.giveItemToPlayer(player, inventory.extractItem(slot, fits, false));
        if (overflow.isEmpty()) return;

        ItemStack stored = inventory.getStackInSlot(slot);
        if (isRemoved() || capsInvalid || !ItemStack.matches(stored, overflow)) return;
        var drop =
                new ItemEntity(
                        level, player.getX(), player.getY() + 0.5, player.getZ(), overflow.copy());
        drop.setPickUpDelay(40);
        drop.setDeltaMovement(drop.getDeltaMovement().multiply(0, 1, 0));
        if (!level.addFreshEntity(drop) || drop.isRemoved()) return;
        // A Forge listener may have withdrawn the poppet, used a charge or broken the shelf.
        if (isRemoved()
                || capsInvalid
                || inventory.getStackInSlot(slot) != stored
                || !ItemStack.matches(stored, overflow)) {
            drop.discard();
            return;
        }
        inventory.extractItem(slot, overflow.getCount(), false);
    }

    @Override
    public void onLoad() {
        super.onLoad();
        if (capsInvalid) reviveCaps();
        PoppetShelfNetwork.add(level, worldPosition);
    }

    @Override
    public void setRemoved() {
        PoppetShelfNetwork.remove(level, worldPosition);
        super.setRemoved();
    }

    @Override
    public void onChunkUnloaded() {
        PoppetShelfNetwork.remove(level, worldPosition);
        super.onChunkUnloaded();
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        capability.invalidate();
        capsInvalid = true;
    }

    @Override
    public void reviveCaps() {
        super.reviveCaps();
        capability = LazyOptional.of(() -> inventory);
        capsInvalid = false;
    }

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
        if (!isRemoved() && cap == ForgeCapabilities.ITEM_HANDLER)
            return capability.cast();
        return super.getCapability(cap, side);
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.put("ItemStackHandler", inventory.serializeNBT());
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        inventory.deserializeNBT(tag.getCompound("ItemStackHandler"));
    }

    @Override
    public CompoundTag getUpdateTag() {
        return saveWithoutMetadata();
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void onDataPacket(Connection manager, ClientboundBlockEntityDataPacket packet) {
        load(packet.getTag());
    }
}
