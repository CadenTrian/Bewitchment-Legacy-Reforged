package com.bewitchment.entity;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.item.*;
import com.bewitchment.machine.AltarTile;
import com.bewitchment.registry.ModBrooms;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fml.util.ObfuscationReflectionHelper;
import net.minecraftforge.network.NetworkHooks;

public final class BroomEntity extends Entity {
    private static final EntityDataAccessor<ItemStack> ITEM =
            SynchedEntityData.defineId(BroomEntity.class, EntityDataSerializers.ITEM_STACK);
    private static final java.lang.reflect.Field JUMP =
            ObfuscationReflectionHelper.findField(LivingEntity.class, "f_20899_");
    public final BroomRules.Kind kind;
    private int paidTicks, positionSteps, rotationSteps;
    private java.util.UUID riderId;
    private double targetX, targetY, targetZ;
    private float targetYaw, targetPitch;

    public BroomEntity(EntityType<? extends BroomEntity> type, Level world, BroomRules.Kind kind) {
        super(type, world);
        this.kind = kind;
        setNoGravity(true);
    }

    @Override
    protected void defineSynchedData() {
        entityData.define(ITEM, ItemStack.EMPTY);
    }

    public ItemStack item() {
        ItemStack item = entityData.get(ITEM);
        return item.isEmpty() ? new ItemStack(ModBrooms.ITEMS.get(kind).get()) : item.copy();
    }

    public void setItem(ItemStack stack) {
        ItemStack copy = stack.copy();
        copy.setCount(1);
        entityData.set(ITEM, copy);
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.put("item", item().save(new CompoundTag()));
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        ItemStack stack = ItemStack.of(tag.getCompound("item"));
        if (stack.getItem() != ModBrooms.ITEMS.get(kind).get())
            stack = new ItemStack(ModBrooms.ITEMS.get(kind).get());
        setItem(stack);
        paidTicks = 0;
        riderId = null;
        setNoGravity(true);
    }

    @Override
    public boolean isControlledByLocalInstance() {
        return !level().isClientSide;
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return getFirstPassenger() instanceof Player rider ? rider : null;
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return passenger instanceof Player && getPassengers().isEmpty();
    }

    @Override
    public double getPassengersRidingOffset() {
        return .4;
    }

    @Override
    public boolean isPickable() {
        return !isRemoved();
    }

    @Override
    public boolean isPushable() {
        return !isRemoved();
    }

    @Override
    public boolean canRiderInteract() {
        return true;
    }

    @Override
    public void lerpTo(
            double x, double y, double z, float yaw, float pitch, int steps, boolean teleport) {
        // Vanilla fills omitted packet fields with the current interpolated values.
        // A position-only update must let a turn finish, and vice versa.
        if (teleport || x != getX() || y != getY() || z != getZ()) {
            targetX = x;
            targetY = y;
            targetZ = z;
            positionSteps = Math.max(1, steps);
        }
        if (teleport || yaw != getYRot() || pitch != getXRot()) {
            targetYaw = yaw;
            targetPitch = pitch;
            rotationSteps = Math.max(1, steps);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) {
            if (positionSteps > 0) {
                setPos(
                        getX() + (targetX - getX()) / positionSteps,
                        getY() + (targetY - getY()) / positionSteps,
                        getZ() + (targetZ - getZ()) / positionSteps);
                positionSteps--;
            }
            if (rotationSteps > 0) {
                setYRot(getYRot() + Mth.wrapDegrees(targetYaw - getYRot()) / rotationSteps);
                setXRot(getXRot() + (targetPitch - getXRot()) / rotationSteps);
                rotationSteps--;
            }
            return;
        }
        Entity passenger = getControllingPassenger();
        Player player = passenger instanceof Player ? (Player) passenger : null;
        boolean jump = false, powered = kind.cost == 0;
        float strafe = 0, forward = 0;
        if (player != null) {
            if (!player.getUUID().equals(riderId)) {
                riderId = player.getUUID();
                paidTicks = 0;
            }
            setYRot(player.getYRot());
            strafe = player.xxa;
            forward = player.zza;
            try {
                jump = JUMP.getBoolean(player);
            } catch (IllegalAccessException error) {
                throw new IllegalStateException("Cannot read vanilla rider input", error);
            }
            if (kind.cost > 0 && (!onGround() || jump)) {
                if (paidTicks <= 0) {
                    AltarTile altar = AltarTile.nearest((ServerLevel) level(), blockPosition());
                    if ((altar != null && altar.tryDrainMagic(kind.cost))
                            || GrimoireMagiaItem.drain(player, kind.cost)) paidTicks = 20;
                }
                powered = paidTicks > 0;
                if (paidTicks > 0) paidTicks--;
            }
            if (kind == BroomRules.Kind.CYPRESS && !player.hasEffect(MobEffects.DAMAGE_RESISTANCE))
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 100, 1));
            if (kind == BroomRules.Kind.DRAGONS_BLOOD && level().getGameTime() % 100 == 0) {
                ItemStack stack = item();
                com.bewitchment.machine.SigilKind sigil =
                        stack.hasTag() ? BroomRules.sigil(stack.getTag().getString("sigil")) : null;
                if (sigil != null) com.bewitchment.machine.SigilEffects.apply(sigil, player);
            }
        } else {
            riderId = null;
            paidTicks = 0;
        }
        Vec3 motion =
                BroomRules.motion(
                        kind,
                        getDeltaMovement(),
                        getYRot(),
                        strafe,
                        forward,
                        jump,
                        powered,
                        onGround(),
                        horizontalCollision);
        AABB destination = getBoundingBox().move(motion);
        if (!loadedSpace((ServerLevel) level(), destination)) motion = Vec3.ZERO;
        setDeltaMovement(motion);
        move(MoverType.SELF, motion);
        hasImpulse = true;
        fallDistance = 0;
    }

    public static boolean loadedSpace(ServerLevel world, AABB box) {
        return box.minY >= world.getMinBuildHeight()
                && box.maxY <= world.getMaxBuildHeight()
                && box.minX >= world.getWorldBorder().getMinX()
                && box.maxX <= world.getWorldBorder().getMaxX()
                && box.minZ >= world.getWorldBorder().getMinZ()
                && box.maxZ <= world.getWorldBorder().getMaxZ()
                && LoadedChunks.cover(world,
                        BlockPos.containing(box.minX - 1, box.minY - 1, box.minZ - 1),
                        BlockPos.containing(box.maxX + 1, box.maxY + 1, box.maxZ + 1));
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        if (player.isSpectator() || !player.isAlive()) return InteractionResult.PASS;
        if (level().isClientSide) return InteractionResult.SUCCESS;
        ItemStack held = player.getItemInHand(hand), stored = item();
        if (kind == BroomRules.Kind.DRAGONS_BLOOD
                && held.getItem() instanceof ChestSigilItem
                && (!stored.hasTag()
                        || BroomRules.sigil(stored.getTag().getString("sigil")) == null)) {
            stored.getOrCreateTag().putString("sigil", ((ChestSigilItem) held.getItem()).kind.id());
            setItem(stored);
            held.shrink(1);
            return InteractionResult.CONSUME;
        }
        return !isVehicle() && player.startRiding(this)
                ? InteractionResult.CONSUME
                : InteractionResult.PASS;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level().isClientSide
                || isRemoved()
                || isVehicle()
                || source.getDirectEntity() == null
                || !Float.isFinite(amount)
                || amount <= 0
                || isInvulnerableTo(source)) return false;
        ItemStack drop = item();
        discard();
        if (level().getGameRules().getBoolean(GameRules.RULE_DOENTITYDROPS)) spawnAtLocation(drop);
        return true;
    }
}
