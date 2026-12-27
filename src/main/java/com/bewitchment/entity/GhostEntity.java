package com.bewitchment.entity;

import com.bewitchment.block.CandleBlock;
import com.bewitchment.registry.ModBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.*;

/** Legacy Ghost by Joseph: phasing flight, charge attacks and periodic local ward checks. */
public final class GhostEntity extends SummonableMonster {
    private static final EntityDataAccessor<Integer> SKIN =
            SynchedEntityData.defineId(GhostEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SPECTRAL =
            SynchedEntityData.defineId(GhostEntity.class, EntityDataSerializers.BOOLEAN);
    private int lifeTime;
    private boolean charging;

    public GhostEntity(EntityType<? extends GhostEntity> type, Level world) {
        super(type, world);
        xpReward = 35;
        moveControl = new GhostMoveControl();
        setNoGravity(true);
        noPhysics = true;
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.FOLLOW_RANGE, 16)
                .add(Attributes.MOVEMENT_SPEED, .25)
                .add(Attributes.FLYING_SPEED, .25)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SKIN, 0);
        entityData.define(SPECTRAL, false);
    }

    public int skin() {
        return GhostRules.skin(entityData.get(SKIN));
    }

    public boolean spectral() {
        return entityData.get(SPECTRAL);
    }

    @Override
    public SpawnGroupData finalizeSpawn(
            ServerLevelAccessor world,
            DifficultyInstance difficulty,
            MobSpawnType reason,
            SpawnGroupData data,
            CompoundTag tag) {
        entityData.set(SKIN, random.nextInt(5));
        return super.finalizeSpawn(world, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("skin", skin());
        tag.putBoolean("spectral", spectral());
        tag.putInt("lifeTimeTick", lifeTime);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(SKIN, GhostRules.skin(tag.getInt("skin")));
        entityData.set(SPECTRAL, tag.getBoolean("spectral"));
        lifeTime = Math.max(0, tag.getInt("lifeTimeTick"));
        setNoGravity(true);
        noPhysics = true;
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new ChargeGoal());
        goalSelector.addGoal(3, new WanderGoal());
        goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 3, 1));
        targetSelector.addGoal(0, new HurtByTargetGoal(this));
        targetSelector.addGoal(
                1,
                new NearestAttackableTargetGoal<>(
                        this, Player.class, 10, true, false, e -> !e.getUUID().equals(summoner)));
        targetSelector.addGoal(
                2,
                new NearestAttackableTargetGoal<>(
                        this,
                        LivingEntity.class,
                        10,
                        false,
                        false,
                        e ->
                                !e.getUUID().equals(summoner)
                                        && (e instanceof Villager
                                                || e instanceof AbstractIllager
                                                || e instanceof Witch
                                                || e instanceof IronGolem)));
    }

    /** At most 17 cubed loaded block reads per second, with early exit on a ward. */
    private boolean warded() {
        BlockPos center = blockPosition();
        for (BlockPos pos :
                BlockPos.betweenClosed(center.offset(-8, -8, -8), center.offset(8, 8, 8))) {
            if (pos.getY() < level.getMinBuildHeight()
                    || pos.getY() >= level.getMaxBuildHeight()
                    || !level.hasChunkAt(pos)) continue;
            BlockState state = level.getBlockState(pos);
            boolean candle =
                    state.getBlock() instanceof CandleBlock
                            && ((CandleBlock) state.getBlock()).isCandelabra()
                            && state.getValue(CandleBlock.LIT);
            if (GhostRules.ward(
                    pos.getX() - center.getX(),
                    pos.getY() - center.getY(),
                    pos.getZ() - center.getZ(),
                    state.is(ModBlocks.SALT_BARRIER.get()),
                    candle)) return true;
        }
        return false;
    }

    private boolean loaded(net.minecraft.world.phys.AABB box) {
        return level.hasChunksAt(
                new BlockPos(box.minX, box.minY, box.minZ),
                new BlockPos(box.maxX, box.maxY, box.maxZ));
    }

    @Override
    public void travel(Vec3 input) {
        setNoGravity(true);
        noPhysics = true;
        if (!level.isClientSide && !loaded(getBoundingBox().move(getDeltaMovement())))
            setDeltaMovement(Vec3.ZERO);
        super.travel(input);
    }

    @Override
    public boolean onClimbable() {
        return false;
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    public boolean canBreatheUnderwater() {
        return true;
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effect) {
        return effect.getEffect() != MobEffects.POISON
                && effect.getEffect() != MobEffects.WITHER
                && super.canBeAffected(effect);
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return !hasCustomName();
    }

    @Override
    public int getMaxSpawnClusterSize() {
        return 6;
    }

    @Override
    protected boolean shouldDropLoot() {
        return !spectral() && super.shouldDropLoot();
    }

    @Override
    protected int getExperienceReward(Player player) {
        return spectral() ? 0 : super.getExperienceReward(player);
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        if (!spectral()) super.dropCustomDeathLoot(source, looting, recentlyHit);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level.isClientSide) return;
        if (spectral() && lifeTime-- <= 0) {
            ((ServerLevel) level)
                    .sendParticles(ParticleTypes.SMOKE, getX(), getY(), getZ(), 20, .3, .3, .3, 0);
            discard();
            return;
        }
        if (GhostRules.vanishes(level.isDay(), level.isRaining(), hasCustomName())) {
            discard();
            return;
        }
        guardSummoner();
        if (tickCount % 20 == 0 && warded()) setTarget(null);
    }

    private final class GhostMoveControl extends MoveControl {
        GhostMoveControl() {
            super(GhostEntity.this);
        }

        @Override
        public void tick() {
            if (operation != Operation.MOVE_TO) return;
            Vec3 delta = new Vec3(wantedX - getX(), wantedY - getY(), wantedZ - getZ());
            double distance = delta.length();
            if (!level.hasChunkAt(new BlockPos(wantedX, wantedY, wantedZ))) {
                operation = Operation.WAIT;
                setDeltaMovement(Vec3.ZERO);
                return;
            }
            if (distance < getBoundingBox().getSize()) {
                operation = Operation.WAIT;
                setDeltaMovement(getDeltaMovement().scale(.5));
            } else {
                setDeltaMovement(
                        getDeltaMovement().add(delta.scale(.05 * speedModifier / distance)));
                LivingEntity target = getTarget();
                double x = target == null ? getDeltaMovement().x : target.getX() - getX(),
                        z = target == null ? getDeltaMovement().z : target.getZ() - getZ();
                setYRot(-(float) net.minecraft.util.Mth.atan2(x, z) * 57.295776F);
                yBodyRot = getYRot();
            }
        }
    }

    private final class WanderGoal extends Goal {
        WanderGoal() {
            setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return !moveControl.hasWanted() && random.nextInt(7) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            return false;
        }

        @Override
        public void tick() {
            for (int i = 0; i < 3; i++) {
                BlockPos pos =
                        blockPosition()
                                .offset(
                                        random.nextInt(15) - 7,
                                        random.nextInt(7) - 3,
                                        random.nextInt(15) - 7);
                if (level.hasChunkAt(pos) && level.isEmptyBlock(pos)) {
                    moveControl.setWantedPosition(
                            pos.getX() + .5, pos.getY() + .5, pos.getZ() + .5, .25);
                    if (getTarget() == null)
                        getLookControl()
                                .setLookAt(
                                        pos.getX() + .5, pos.getY() + .5, pos.getZ() + .5, 180, 20);
                    break;
                }
            }
        }
    }

    private final class ChargeGoal extends Goal {
        ChargeGoal() {
            setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = getTarget();
            return target != null
                    && !moveControl.hasWanted()
                    && random.nextInt(7) == 0
                    && GhostRules.charge(distanceToSqr(target));
        }

        @Override
        public boolean canContinueToUse() {
            return moveControl.hasWanted()
                    && charging
                    && getTarget() != null
                    && getTarget().isAlive();
        }

        @Override
        public void start() {
            LivingEntity target = getTarget();
            if (target != null) {
                Vec3 eyes = target.getEyePosition(1);
                moveControl.setWantedPosition(eyes.x, eyes.y, eyes.z, 1);
                charging = true;
            }
        }

        @Override
        public void stop() {
            charging = false;
        }

        @Override
        public void tick() {
            LivingEntity target = getTarget();
            if (target == null) return;
            double distance = distanceToSqr(target);
            if (distance <= GhostRules.reach(getBbWidth(), target.getBbWidth())) {
                doHurtTarget(target);
                charging = false;
            } else if (GhostRules.retarget(distance)) {
                Vec3 eyes = target.getEyePosition(1);
                moveControl.setWantedPosition(eyes.x, eyes.y, eyes.z, 1);
            }
        }
    }
}
