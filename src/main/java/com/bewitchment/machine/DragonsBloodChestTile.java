package com.bewitchment.machine;


import net.minecraft.core.*;
import net.minecraft.network.chat.*;
import net.minecraft.sounds.*;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.BlockState;




/** Independent 27-slot chest with normal automation and opening sigils. */
public final class DragonsBloodChestTile extends ChestBlockEntity {
    private final ChestLidController lid = new ChestLidController();
    // Vanilla ChestBlockEntity's opener sounds expect ChestBlock.TYPE, which this independent chest does not have.
    private final ContainerOpenersCounter viewers = new ContainerOpenersCounter() {
        protected void onOpen(Level world, BlockPos pos, BlockState state) { sound(SoundEvents.CHEST_OPEN); }
        protected void onClose(Level world, BlockPos pos, BlockState state) { sound(SoundEvents.CHEST_CLOSE); }
        protected void openerCountChanged(Level world, BlockPos pos, BlockState state, int before, int after) {
            world.blockEvent(pos, state.getBlock(), 1, Math.max(0, after));
        }
        protected boolean isOwnContainer(Player player) { return player.containerMenu instanceof ChestMenu menu && menu.getContainer() == DragonsBloodChestTile.this; }
    };
    public DragonsBloodChestTile(BlockPos pos, BlockState state) { super(ModMachines.DRAGONS_BLOOD_CHEST.get(), pos, state); }
    @Override protected Component getDefaultName() { return new TranslatableComponent("block.bewitchment.dragons_blood_chest"); }
    @Override public boolean canOpen(Player player) {
        return level != null && !level.isClientSide && !player.isSpectator() && stillValid(player)
                && !level.getBlockState(worldPosition.above()).isRedstoneConductor(level, worldPosition.above())
                && super.canOpen(player);
    }
    @Override public void startOpen(Player player) {
        if (!isRemoved() && level != null && !level.isClientSide && !player.isSpectator()) viewers.incrementOpeners(player, level, worldPosition, getBlockState());
    }
    @Override public void stopOpen(Player player) {
        if (!isRemoved() && level != null && !level.isClientSide && !player.isSpectator() && viewers.getOpenerCount() > 0) viewers.decrementOpeners(player, level, worldPosition, getBlockState());
    }
    @Override public void recheckOpen() {
        if (!isRemoved() && level != null && !level.isClientSide) viewers.recheckOpeners(level, worldPosition, getBlockState());
    }
    public int viewers() { return viewers.getOpenerCount(); }
    @Override public boolean triggerEvent(int id, int value) {
        if (id == 1) { lid.shouldBeOpen(value > 0); return true; }
        return super.triggerEvent(id, value);
    }
    public static void clientTick(Level world, BlockPos pos, BlockState state, DragonsBloodChestTile tile) { tile.lid.tickLid(); }
    @Override public float getOpenNess(float partial) { return lid.getOpenness(partial); }
    private void sound(SoundEvent sound) {
        if (level != null && !level.isClientSide) level.playSound(null, worldPosition, sound, SoundSource.BLOCKS, .5F, .9F + level.random.nextFloat() * .1F);
    }
    public final ChestSigilData sigil = new ChestSigilData();
    public void activate(Player player, net.minecraft.world.InteractionHand hand, net.minecraft.world.phys.BlockHitResult hit) {
        if (level == null || level.isClientSide || !player.isAlive() || player.isSpectator() || !stillValid(player)) return;
        var held = player.getItemInHand(hand);
        boolean edit = sigil.kind() == null && held.getItem() instanceof com.bewitchment.item.ChestSigilItem
                || sigil.kind() != null && held.getItem() instanceof com.bewitchment.item.TaglockItem && com.bewitchment.item.TaglockItem.bound(held);
        if (!edit) { player.openMenu(this); return; }
        var result = DoorSigilInteraction.apply(sigil, player.getUUID(),
                held.getItem() instanceof com.bewitchment.item.ChestSigilItem item ? item.kind : null,
                held.getItem() instanceof com.bewitchment.item.TaglockItem && com.bewitchment.item.TaglockItem.bound(held) ? held.getTag().getString("boundId") : null,
                player.getAbilities().mayBuild && level.mayInteract(player, worldPosition) && player.mayUseItemAt(worldPosition, hit.getDirection(), held),
                () -> held.shrink(1), kind -> {});
        if (result == DoorSigilInteraction.Result.INSTALLED || result == DoorSigilInteraction.Result.TOGGLED) setChanged();
        String key = switch(result) { case INSTALLED -> "installed"; case TOGGLED -> "toggled"; case INVALID_TAGLOCK -> "invalid"; default -> null; };
        if (key != null) player.displayClientMessage(new TranslatableComponent("message.bewitchment.chest_sigil_" + key), true);
    }
    @Override protected net.minecraft.world.inventory.AbstractContainerMenu createMenu(int id, net.minecraft.world.entity.player.Inventory inventory) {
        if (SigilEffects.trigger(sigil, inventory.player)) setChanged();
        return super.createMenu(id, inventory);
    }
    public static void serverTick(Level level, BlockPos pos, BlockState state, DragonsBloodChestTile tile) {
        if (tile.sigil.cooldown() > 0) { tile.sigil.tick(); tile.setChanged(); }
    }
    @Override protected void saveAdditional(net.minecraft.nbt.CompoundTag tag) { super.saveAdditional(tag); tag.put("ChestSigil", sigil.save()); }
    @Override public void load(net.minecraft.nbt.CompoundTag tag) { super.load(tag); sigil.load(tag.getCompound("ChestSigil")); }
}

