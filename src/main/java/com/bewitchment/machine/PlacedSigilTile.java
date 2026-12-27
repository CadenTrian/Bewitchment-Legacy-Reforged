package com.bewitchment.machine;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import java.util.UUID;
public final class PlacedSigilTile extends BlockEntity {
    public final PlacedSigilData data = new PlacedSigilData();
    private SigilKind visibleKind;
    public PlacedSigilTile(BlockPos pos, BlockState state) { super(ModMachines.PLACED_SIGIL.get(), pos, state); }
    public SigilKind kind() { return level != null && level.isClientSide ? visibleKind : data.targets.kind(); }
    public void install(SigilKind kind, UUID owner) {
        if (SigilEffects.supported(kind) && data.install(kind, owner)) {
            setChanged();
            if (level != null) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }
    public void tick() {
        if (!(level instanceof ServerLevel server)) return;
        var step = PlacedSigilPulse.tick(data, server, worldPosition);
        setChanged();
        if (step == PlacedSigilData.Step.EXPIRE) {
            server.sendParticles(DustParticleOptions.REDSTONE, worldPosition.getX()+.5, worldPosition.getY()+.5, worldPosition.getZ()+.5, 100, .3, 0, .3, 0);
            level.removeBlock(worldPosition, false);
        }
    }
    @Override protected void saveAdditional(CompoundTag tag) { super.saveAdditional(tag); tag.put("sigilData", data.save()); }
    @Override public void load(CompoundTag tag) { super.load(tag); data.load(tag.getCompound("sigilData")); }
    @Override public CompoundTag getUpdateTag() { var tag = new CompoundTag(); tag.putString("sigil", kind() == null ? "" : kind().id()); return tag; }
    @Override public void handleUpdateTag(CompoundTag tag) { visibleKind = SigilKind.fromId(tag.getString("sigil")); }
    @Override public ClientboundBlockEntityDataPacket getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
    @Override public void onDataPacket(Connection connection, ClientboundBlockEntityDataPacket packet) { if (packet.getTag() != null) handleUpdateTag(packet.getTag()); }
}
