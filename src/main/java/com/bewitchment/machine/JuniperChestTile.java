package com.bewitchment.machine;

import com.bewitchment.block.JuniperLocks;
import net.minecraft.core.*;
import net.minecraft.network.chat.*;
import net.minecraft.sounds.*;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.CapabilityItemHandler;

/** Independent 27-slot keyed chest; no sided or unsided automation access. */
public final class JuniperChestTile extends ChestBlockEntity implements WorldlyContainer {
    private final ChestLidController lid = new ChestLidController();
    // Vanilla ChestBlockEntity's opener sounds expect ChestBlock.TYPE, which this independent chest does not have.
    private final ContainerOpenersCounter viewers = new ContainerOpenersCounter() {
        protected void onOpen(Level world, BlockPos pos, BlockState state) { sound(SoundEvents.CHEST_OPEN); }
        protected void onClose(Level world, BlockPos pos, BlockState state) { sound(SoundEvents.CHEST_CLOSE); }
        protected void openerCountChanged(Level world, BlockPos pos, BlockState state, int before, int after) {
            world.blockEvent(pos, state.getBlock(), 1, Math.max(0, after));
        }
        protected boolean isOwnContainer(Player player) { return player.containerMenu instanceof ChestMenu menu && menu.getContainer() == JuniperChestTile.this; }
    };
    public JuniperChestTile(BlockPos pos, BlockState state) { super(ModMachines.JUNIPER_CHEST.get(), pos, state); }
    @Override protected Component getDefaultName() { return new TranslatableComponent("block.bewitchment.juniper_chest"); }
    @Override public boolean canOpen(Player player) {
        return level != null && !level.isClientSide && !player.isSpectator() && stillValid(player)
                && !level.getBlockState(worldPosition.above()).isRedstoneConductor(level, worldPosition.above())
                && super.canOpen(player) && JuniperLocks.access(player, level, worldPosition, true);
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
    public static void clientTick(Level world, BlockPos pos, BlockState state, JuniperChestTile tile) { tile.lid.tickLid(); }
    @Override public float getOpenNess(float partial) { return lid.getOpenness(partial); }
    private void sound(SoundEvent sound) {
        if (level != null && !level.isClientSide) level.playSound(null, worldPosition, sound, SoundSource.BLOCKS, .5F, .9F + level.random.nextFloat() * .1F);
    }
    @Override public int[] getSlotsForFace(Direction side) { return new int[0]; }
    @Override public boolean canPlaceItemThroughFace(int slot, ItemStack stack, Direction side) { return false; }
    @Override public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction side) { return false; }
    @Override public <T> LazyOptional<T> getCapability(Capability<T> capability, Direction side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY ? LazyOptional.empty() : super.getCapability(capability, side);
    }
}
