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

public final class DrudenEntity extends SummonableMonster {
    private static final EntityDataAccessor<Integer> SKIN =
            SynchedEntityData.defineId(DrudenEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SPECTRAL =
            SynchedEntityData.defineId(DrudenEntity.class, EntityDataSerializers.BOOLEAN);
    private int lifeTime;

    public DrudenEntity(EntityType<? extends DrudenEntity> type, Level world) {
        super(type, world);
        xpReward = 45;
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.FOLLOW_RANGE, 24)
                .add(Attributes.MOVEMENT_SPEED, .8)
                .add(Attributes.ARMOR, 4.14)
                .add(Attributes.ARMOR_TOUGHNESS, 2);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SKIN, 0);
        entityData.define(SPECTRAL, false);
    }

    public int skin() {
        return DrudenRules.skin(entityData.get(SKIN));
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
        data = super.finalizeSpawn(world, difficulty, reason, data, tag);
        int roll = random.nextInt(12);
        if (roll < 2)
            setItemSlot(
                    net.minecraft.world.entity.EquipmentSlot.MAINHAND,
                    new net.minecraft.world.item.ItemStack(
                            com.bewitchment.registry.ModItems.THYRSUS.get()));
        else if (roll > 10) populateDefaultEquipmentSlots(difficulty);
        setCanPickUpLoot(random.nextFloat() < .35F * difficulty.getSpecialMultiplier());
        populateDefaultEquipmentEnchantments(difficulty);
        return data;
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
        entityData.set(SKIN, DrudenRules.skin(tag.getInt("skin")));
        entityData.set(SPECTRAL, tag.getBoolean("spectral"));
        lifeTime = Math.max(0, tag.getInt("lifeTimeTick"));
    }

    private boolean prey(LivingEntity target) {
        boolean explicit =
                target instanceof net.minecraft.world.entity.npc.Villager
                        || target instanceof net.minecraft.world.entity.monster.EnderMan
                        || target instanceof net.minecraft.world.entity.animal.AbstractGolem;
        return target != this
                && !target.getUUID().equals(summoner)
                && DrudenRules.prey(
                        target instanceof Player,
                        explicit,
                        target.fireImmune(),
                        target.getType()
                                .is(
                                        net.minecraft.tags.TagKey.create(
                                                net.minecraft.core.Registry.ENTITY_TYPE_REGISTRY,
                                                net.minecraft.resources.ResourceLocation
                                                        .fromNamespaceAndPath(
                                                                "bewitchment", "demons"))),
                        target.getMobType() == MobType.UNDEAD,
                        distanceToSqr(target),
                        ModClothing.hasSet(target, "besmirched")
                                || ModClothing.hasSet(target, "green_witch"));
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, .5, false));
        goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 5, 1));
        goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        goalSelector.addGoal(3, new RandomStrollGoal(this, .8 * 2 / 3));
        goalSelector.addGoal(3, new LeapAtTargetGoal(this, .4F));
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
            playSound(SoundEvents.GHAST_SCREAM, 1.3F, 1);
            ((LivingEntity) target)
                    .addEffect(
                            new MobEffectInstance(
                                    com.bewitchment.registry.ModEffects.FEAR.get(),
                                    500,
                                    0,
                                    false,
                                    false));
        }
        return hit;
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
    public boolean canBreatheUnderwater() {
        return true;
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
        int healing = DrudenRules.waterHealing(tickCount, isInWater(), isInWaterRainOrBubble());
        if (healing > 0) heal(healing);
        if (DrudenRules.recovery(tickCount, getHealth() < getMaxHealth())) {
            heal(2);
            addEffect(new MobEffectInstance(MobEffects.REGENERATION, 80, 2));
            playSound(SoundEvents.GRASS_PLACE, 3, 1);
        }
        if (isOnFire() && hurt(DamageSource.ON_FIRE, 6.66F)) {
            ((ServerLevel) level)
                    .sendParticles(
                            ParticleTypes.LARGE_SMOKE,
                            getX(),
                            getY() + getBbHeight() / 2,
                            getZ(),
                            20,
                            getBbWidth() / 2,
                            getBbHeight() / 2,
                            getBbWidth() / 2,
                            0);
            playSound(SoundEvents.GHAST_HURT, 1.3F, 1);
        }
        guardSummoner();
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return !hasCustomName();
    }

    @Override
    public int getMaxSpawnClusterSize() {
        return 2;
    }

    @Override
    protected void playStepSound(
            net.minecraft.core.BlockPos pos,
            net.minecraft.world.level.block.state.BlockState state) {}

    @Override
    public boolean hurt(DamageSource source, float damage) {
        Entity direct = source.getDirectEntity();
        return super.hurt(
                source,
                DrudenRules.axeDamage(
                        damage,
                        direct instanceof LivingEntity
                                && ((LivingEntity) direct).getMainHandItem().getItem()
                                        instanceof net.minecraft.world.item.AxeItem));
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        if (!spectral()) super.dropCustomDeathLoot(source, looting, recentlyHit);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.GHAST_SCREAM;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.GHAST_DEATH;
    }
}
