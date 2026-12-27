package com.bewitchment.machine;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import java.util.UUID;

public final class SiphoningFlowerTile extends BlockEntity {
    public UUID owner, boundId;
    public String boundName = "";
    public SiphoningFlowerTile(BlockPos pos, BlockState state) { super(ModMachines.SIPHONING_FLOWER.get(), pos, state); }
    public void changed() { setChanged(); if (level != null) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3); }
    public void clear() { boundId = null; boundName = ""; changed(); }
    @Override protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        if (owner != null) tag.putUUID("Owner", owner);
        if (boundId != null) { tag.putUUID("Bound", boundId); tag.putString("BoundName", boundName); }
    }
    @Override public void load(CompoundTag tag) {
        super.load(tag);
        owner = tag.hasUUID("Owner") ? tag.getUUID("Owner") : null;
        boundId = tag.hasUUID("Bound") ? tag.getUUID("Bound") : null;
        boundName = boundId == null ? "" : tag.getString("BoundName");
    }
    @Override public CompoundTag getUpdateTag() { return saveWithoutMetadata(); }
    @Override public ClientboundBlockEntityDataPacket getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
}
