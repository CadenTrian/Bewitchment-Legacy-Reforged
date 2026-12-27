package com.bewitchment.entity;

import com.bewitchment.registry.ModClothing;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.*;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.*;
import net.minecraft.world.level.pathfinder.BlockPathTypes;

public final class HellhoundEntity extends SummonableMonster {
    private static final EntityDataAccessor<Integer> SKIN =
            SynchedEntityData.defineId(HellhoundEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SPECTRAL =
            SynchedEntityData.defineId(HellhoundEntity.class, EntityDataSerializers.BOOLEAN);
    private int lifeTime;

    public HellhoundEntity(EntityType<? extends HellhoundEntity> type, Level world) {
        super(type, world);
        xpReward = 20;
        setPathfindingMalus(BlockPathTypes.WATER, -1);
        setPathfindingMalus(BlockPathTypes.LAVA, 8);
        setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0);
        setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.FOLLOW_RANGE, 32)
                .add(Attributes.MOVEMENT_SPEED, .95)
                .add(Attributes.ARMOR, 2.25)
                .add(Attributes.ARMOR_TOUGHNESS, 1);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SKIN, 0);
        entityData.define(SPECTRAL, false);
    }

    public int skin() {
        return HellhoundRules.skin(entityData.get(SKIN));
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
        entityData.set(SKIN, random.nextInt(4));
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
        entityData.set(SKIN, HellhoundRules.skin(tag.getInt("skin")));
        entityData.set(SPECTRAL, tag.getBoolean("spectral"));
        lifeTime = Math.max(0, tag.getInt("lifeTimeTick"));
    }

    private int attackTimer;

    public int attackTimer() {
        return attackTimer;
    }

    private boolean prey(LivingEntity target) {
        boolean special =
                target instanceof Player
                        || target instanceof FeuerwurmEntity
                        || target instanceof net.minecraft.world.entity.animal.Sheep
                        || target instanceof net.minecraft.world.entity.animal.Cow
                        || target instanceof net.minecraft.world.entity.animal.Chicken
                        || target instanceof net.minecraft.world.entity.animal.horse.Llama
                        || target instanceof net.minecraft.world.entity.animal.Pig
                        || target instanceof net.minecraft.world.entity.animal.Rabbit
                        || target instanceof net.minecraft.world.entity.animal.horse.AbstractHorse;
        return target != this
                && !target.getUUID().equals(summoner)
                && HellhoundRules.prey(
                        special,
                        target.fireImmune(),
                        target.getType()
                                .is(
                                        net.minecraft.tags.TagKey.create(
                                                net.minecraft.core.Registry.ENTITY_TYPE_REGISTRY,
                                                net.minecraft.resources.ResourceLocation
                                                        .fromNamespaceAndPath(
                                                                "bewitchment", "demons"))),
                        target.getMobType() == MobType.UNDEAD,
                        ModClothing.hasSet(target, "besmirched"));
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, .5, false));
        goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 5, 1));
        goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        goalSelector.addGoal(3, new RandomStrollGoal(this, .95 * 2 / 3));
        goalSelector.addGoal(3, new LeapAtTargetGoal(this, .4F));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, .8));
        goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1, 0));
        targetSelector.addGoal(0, new HurtByTargetGoal(this).setAlertOthers());

        targetSelector.addGoal(
                1,
                new NearestAttackableTargetGoal<>(
                        this, LivingEntity.class, 10, false, false, this::prey));
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (level.isClientSide) return false;
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity) {
            attackTimer = 5;
            level.broadcastEntityEvent(this, (byte) 4);
            ((LivingEntity) target)
                    .addEffect(
                            new MobEffectInstance(
                                    MobEffects.MOVEMENT_SLOWDOWN, 100, 1, false, false));
            target.setSecondsOnFire(3);
        }
        return hit;
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event == 4) attackTimer = 5;
        else super.handleEntityEvent(event);
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effect) {
        return effect.getEffect() != MobEffects.POISON
                && effect.getEffect() != MobEffects.WITHER
                && super.canBeAffected(effect);
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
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
    public boolean removeWhenFarAway(double distance) {
        return !hasCustomName();
    }

    @Override
    public int getMaxSpawnClusterSize() {
        return 6;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        attackTimer = HellhoundRules.nextAttackTimer(attackTimer);
        if (level.isClientSide) return;
        if (spectral() && lifeTime-- <= 0) {
            ((ServerLevel) level)
                    .sendParticles(ParticleTypes.SMOKE, getX(), getY(), getZ(), 20, .3, .3, .3, 0);
            discard();
            return;
        }
        if (isInWaterRainOrBubble()) {
            if (hurt(DamageSource.MAGIC, 2.5F)) {
                ((ServerLevel) level)
                        .sendParticles(
                                ParticleTypes.SMOKE, getX(), getY(), getZ(), 20, .5, .4, .5, 0);
                playSound(SoundEvents.FIRE_EXTINGUISH, 1, 1);
            }
        } else if (FeuerwurmRules.lavaHeals(tickCount, false, isInLava())) heal(2);
        guardSummoner();
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.WOLF_GROWL;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.WOLF_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.WOLF_DEATH;
    }
}
