package com.bewitchment.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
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

public final class WerewolfEntity extends SummonableMonster {
    private static final EntityDataAccessor<Integer> SKIN =
            SynchedEntityData.defineId(WerewolfEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SPECTRAL =
            SynchedEntityData.defineId(WerewolfEntity.class, EntityDataSerializers.BOOLEAN);
    private int lifeTime;

    public WerewolfEntity(EntityType<? extends WerewolfEntity> type, Level world) {
        super(type, world);
        xpReward = 35;
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 55)
                .add(Attributes.ATTACK_DAMAGE, 2.5)
                .add(Attributes.FOLLOW_RANGE, 32)
                .add(Attributes.MOVEMENT_SPEED, .8)
                .add(Attributes.ARMOR, 3)
                .add(Attributes.ARMOR_TOUGHNESS, 1)
                .add(Attributes.KNOCKBACK_RESISTANCE, .5);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SKIN, 0);
        entityData.define(SPECTRAL, false);
    }

    public int skin() {
        return WerewolfRules.skin(entityData.get(SKIN));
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
        data = super.finalizeSpawn(world, difficulty, reason, data, tag);
        net.minecraft.resources.ResourceKey<net.minecraft.world.level.biome.Biome> key =
                world.getBiome(blockPosition()).unwrapKey().orElse(null);
        int variant =
                WerewolfRules.variant(
                        hasBiome(key, net.minecraftforge.common.BiomeDictionary.Type.SNOWY),
                        hasBiome(key, net.minecraftforge.common.BiomeDictionary.Type.CONIFEROUS),
                        hasBiome(key, net.minecraftforge.common.BiomeDictionary.Type.SWAMP),
                        random.nextBoolean());
        if (data instanceof GroupData) variant = ((GroupData) data).variant;
        else data = new GroupData(variant);
        entityData.set(SKIN, WerewolfRules.skin(variant));
        return data;
    }

    private static boolean hasBiome(
            net.minecraft.resources.ResourceKey<net.minecraft.world.level.biome.Biome> key,
            net.minecraftforge.common.BiomeDictionary.Type type) {
        return key != null && net.minecraftforge.common.BiomeDictionary.hasType(key, type);
    }

    public static final class GroupData implements SpawnGroupData {
        final int variant;

        public GroupData(int variant) {
            this.variant = WerewolfRules.skin(variant);
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("WerewolfType", skin());
        tag.putBoolean("spectral", spectral());
        tag.putInt("lifeTimeTick", lifeTime);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(SKIN, WerewolfRules.skin(tag.getInt("WerewolfType")));
        entityData.set(SPECTRAL, tag.getBoolean("spectral"));
        lifeTime = Math.max(0, tag.getInt("lifeTimeTick"));
    }

    private boolean prey(LivingEntity target) {
        return target != this
                && !target.getUUID().equals(summoner)
                && (target instanceof net.minecraft.world.entity.npc.Villager
                        || target instanceof net.minecraft.world.entity.monster.AbstractIllager
                        || target instanceof net.minecraft.world.entity.monster.Witch
                        || target instanceof net.minecraft.world.entity.animal.IronGolem
                        || target instanceof net.minecraft.world.entity.animal.Sheep
                        || target instanceof net.minecraft.world.entity.animal.Cow
                        || target instanceof net.minecraft.world.entity.animal.Chicken
                        || target instanceof net.minecraft.world.entity.animal.horse.Llama
                        || target instanceof net.minecraft.world.entity.animal.Pig
                        || target instanceof CambionEntity
                        || target instanceof net.minecraft.world.entity.animal.Rabbit
                        || target instanceof net.minecraft.world.entity.animal.horse.AbstractHorse);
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

        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, false));
        targetSelector.addGoal(0, new HurtByTargetGoal(this).setAlertOthers());

        targetSelector.addGoal(
                2,
                new NearestAttackableTargetGoal<>(
                        this, LivingEntity.class, 10, false, false, this::prey));
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (level.isClientSide) return false;
        boolean hit =
                target.hurt(
                        DamageSource.mobAttack(this),
                        WerewolfRules.damage(getAttributeValue(Attributes.ATTACK_DAMAGE)));
        if (hit) {
            doEnchantDamageEffects(this, target);
            setLastHurtMob(target);
        }
        return hit;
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
    public void aiStep() {
        super.aiStep();
        if (level.isClientSide) return;
        if (spectral() && lifeTime-- <= 0) {
            ((ServerLevel) level)
                    .sendParticles(ParticleTypes.SMOKE, getX(), getY(), getZ(), 20, .3, .3, .3, 0);
            discard();
            return;
        }
        if (WerewolfRules.vanishes(level.isDay(), hasCustomName())) {
            discard();
            return;
        }
        if (WerewolfRules.heals(tickCount, getHealth() < getMaxHealth())) heal(4);
        guardSummoner();
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        if (!spectral()) super.dropCustomDeathLoot(source, looting, recentlyHit);
    }

    @Override
    protected float getSoundVolume() {
        return 5;
    }

    @Override
    public int getAmbientSoundInterval() {
        return 2000;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return com.bewitchment.registry.ModSounds.WEREWOLF_HOWL.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.WOLF_GROWL;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.WOLF_DEATH;
    }
}
