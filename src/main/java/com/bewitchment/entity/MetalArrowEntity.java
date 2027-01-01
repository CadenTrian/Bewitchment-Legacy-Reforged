package com.bewitchment.entity;

import com.bewitchment.registry.*;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkHooks;

public final class MetalArrowEntity extends AbstractArrow {
    private static final EntityDataAccessor<Boolean> COLD_IRON =
            SynchedEntityData.defineId(MetalArrowEntity.class, EntityDataSerializers.BOOLEAN);

    public MetalArrowEntity(EntityType<? extends MetalArrowEntity> type, Level world) {
        super(type, world);
    }

    public MetalArrowEntity(Level world, LivingEntity shooter, boolean coldIron) {
        super(ModProjectiles.METAL_ARROW.get(), shooter, world);
        setColdIron(coldIron);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(COLD_IRON, false);
    }

    public boolean isColdIron() {
        return entityData.get(COLD_IRON);
    }

    public void setColdIron(boolean value) {
        entityData.set(COLD_IRON, value);
    }

    @Override
    protected ItemStack getPickupItem() {
        return new ItemStack(
                isColdIron() ? ModItems.COLD_IRON_ARROW.get() : ModItems.SILVER_ARROW.get());
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("isColdIron", isColdIron());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setColdIron(tag.getBoolean("isColdIron"));
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }
}
