package com.bewitchment.machine;

import com.bewitchment.item.*;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/** Persistent server-owned sigil; client packets expose presence only. */
public final class DragonsBloodSigilTile extends BlockEntity {
    public final ChestSigilData sigil = new ChestSigilData();
    private boolean visible;
    public DragonsBloodSigilTile(BlockPos pos, BlockState state) { super(ModMachines.DRAGONS_BLOOD_SIGIL.get(), pos, state); }
    public boolean hasSigil() { return level != null && level.isClientSide ? visible : sigil.kind() != null; }
    public void activate(Player player, InteractionHand hand, BlockHitResult hit) {
        if (level == null || level.isClientSide || !player.isAlive() || player.isSpectator()
                || player.distanceToSqr(worldPosition.getX()+.5, worldPosition.getY()+.5, worldPosition.getZ()+.5) > 64) return;
        var held = player.getItemInHand(hand);
        boolean editing = (sigil.kind() == null && held.getItem() instanceof ChestSigilItem)
                || (sigil.kind() != null && held.getItem() instanceof TaglockItem && TaglockItem.bound(held));
        if (!editing) {
            if (SigilEffects.trigger(sigil, player)) setChanged();
            return;
        }
        var result = DoorSigilInteraction.apply(sigil, player.getUUID(),
                held.getItem() instanceof ChestSigilItem item ? item.kind : null,
                held.getItem() instanceof TaglockItem && TaglockItem.bound(held) ? held.getTag().getString("boundId") : null,
                player.getAbilities().mayBuild && level.mayInteract(player, worldPosition)
                        && player.mayUseItemAt(hit.getBlockPos(), hit.getDirection(), held),
                () -> held.shrink(1), kind -> {});
        if (result == DoorSigilInteraction.Result.INSTALLED || result == DoorSigilInteraction.Result.TOGGLED) {
            setChanged();
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
        String key = switch (result) {
            case INSTALLED -> "installed";
            case TOGGLED -> "toggled";
            case INVALID_TAGLOCK -> "invalid";
            default -> null;
        };
        if (key != null) player.displayClientMessage(new TranslatableComponent("message.bewitchment.chest_sigil_" + key), true);
    }
    public void tick() { if (level != null && !level.isClientSide && sigil.cooldown() > 0) { sigil.tick(); setChanged(); } }
    @Override protected void saveAdditional(CompoundTag tag) { super.saveAdditional(tag); tag.put("DoorSigil", sigil.save()); }
    @Override public void load(CompoundTag tag) { super.load(tag); sigil.load(tag.contains("DoorSigil", 10) ? tag.getCompound("DoorSigil") : tag); }
    @Override public CompoundTag getUpdateTag() { var tag = new CompoundTag(); tag.putBoolean("HasSigil", hasSigil()); return tag; }
    @Override public void handleUpdateTag(CompoundTag tag) { visible = tag.getBoolean("HasSigil"); }
    @Override public ClientboundBlockEntityDataPacket getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
    @Override public void onDataPacket(Connection connection, ClientboundBlockEntityDataPacket packet) { if (packet.getTag() != null) handleUpdateTag(packet.getTag()); }
}
