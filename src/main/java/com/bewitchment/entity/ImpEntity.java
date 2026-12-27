package com.bewitchment.entity;

import com.bewitchment.registry.ModClothing;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.pathfinder.BlockPathTypes;

public final class ImpEntity extends SummonableMonster {
    private static final EntityDataAccessor<Integer> SKIN =
            SynchedEntityData.defineId(ImpEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SPECTRAL =
            SynchedEntityData.defineId(ImpEntity.class, EntityDataSerializers.BOOLEAN);
    private int lifeTime;

    public ImpEntity(EntityType<? extends ImpEntity> type, Level world) {
        super(type, world);
        xpReward = 75;
        setPathfindingMalus(BlockPathTypes.WATER, -1);
        setPathfindingMalus(BlockPathTypes.LAVA, 8);
        setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0);
        setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 85)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.FOLLOW_RANGE, 16)
                .add(Attributes.MOVEMENT_SPEED, .6)
                .add(Attributes.ARMOR, 5)
                .add(Attributes.ARMOR_TOUGHNESS, 2.5)
                .add(Attributes.KNOCKBACK_RESISTANCE, .5);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SKIN, 0);
        entityData.define(SPECTRAL, false);
    }

    public int skin() {
        return ImpRules.skin(entityData.get(SKIN));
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
        entityData.set(SKIN, random.nextInt(7));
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
        entityData.set(SKIN, ImpRules.skin(tag.getInt("skin")));
        entityData.set(SPECTRAL, tag.getBoolean("spectral"));
        lifeTime = Math.max(0, tag.getInt("lifeTimeTick"));
    }

    private int attackTimer;

    public int attackTimer() {
        return attackTimer;
    }

    private boolean prey(LivingEntity target) {
        return target != this
                && !target.getUUID().equals(summoner)
                && ImpRules.prey(
                        target instanceof Player,
                        target instanceof HellhoundEntity || target instanceof FeuerwurmEntity,
                        distanceToSqr(target),
                        ModClothing.hasSet(target, "besmirched"));
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, .5, false));
        goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 5, 1));
        goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        goalSelector.addGoal(3, new RandomStrollGoal(this, .4));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, .8));

        targetSelector.addGoal(
                1,
                new NearestAttackableTargetGoal<>(
                        this, Player.class, 10, false, false, this::prey));
        targetSelector.addGoal(0, new HurtByTargetGoal(this).setAlertOthers());

        targetSelector.addGoal(
                2,
                new NearestAttackableTargetGoal<>(
                        this,
                        LivingEntity.class,
                        10,
                        false,
                        false,
                        e -> !(e instanceof Player) && prey(e)));
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (level.isClientSide) return false;
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity) {
            attackTimer = 10;
            level.broadcastEntityEvent(this, (byte) 4);
            ((LivingEntity) target)
                    .addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 1, false, false));
            target.setSecondsOnFire(20);
            target.setDeltaMovement(target.getDeltaMovement().add(0, .2, 0));
            target.hasImpulse = true;
            if (target instanceof net.minecraft.server.level.ServerPlayer)
                ((net.minecraft.server.level.ServerPlayer) target)
                        .connection.send(
                                new net.minecraft.network.protocol.game
                                        .ClientboundSetEntityMotionPacket(target));
        }
        return hit;
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event == 4) attackTimer = 10;
        else super.handleEntityEvent(event);
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effect) {
        return effect.getEffect() != MobEffects.POISON
                && effect.getEffect() != MobEffects.WITHER
                && super.canBeAffected(effect);
    }

    @Override
    public boolean causeFallDamage(
            float distance,
            float multiplier,
            net.minecraft.world.damagesource.DamageSource source) {
        return false;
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
    public boolean canBreatheUnderwater() {
        return true;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        attackTimer = ImpRules.nextAttackTimer(attackTimer);
        if (level.isClientSide) return;
        if (spectral() && lifeTime-- <= 0) {
            ((ServerLevel) level)
                    .sendParticles(ParticleTypes.SMOKE, getX(), getY(), getZ(), 20, .3, .3, .3, 0);
            discard();
            return;
        }
        if (ImpRules.lavaHeals(tickCount, isInLava())) heal(4);
        guardSummoner();
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.BLAZE_AMBIENT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.BLAZE_DEATH;
    }
}
