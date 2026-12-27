package com.bewitchment.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.*;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.BlockState;

/** Legacy temporary demon. Its four skin values intentionally share two textures. */
public final class ShadowPersonEntity extends SummonableMonster {
    private static final EntityDataAccessor<Integer> SKIN =
            SynchedEntityData.defineId(ShadowPersonEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SPECTRAL =
            SynchedEntityData.defineId(ShadowPersonEntity.class, EntityDataSerializers.BOOLEAN);
    private int lifeTime;

    public ShadowPersonEntity(EntityType<? extends ShadowPersonEntity> type, Level world) {
        super(type, world);
        xpReward = 45;
        lifeTime = ShadowPersonRules.lifetime(random.nextInt(31));
        // Enable the legacy door-breaking goal's required ground navigation capability.
        ((net.minecraft.world.entity.ai.navigation.GroundPathNavigation) getNavigation())
                .setCanOpenDoors(true);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 45)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.FOLLOW_RANGE, 16)
                .add(Attributes.MOVEMENT_SPEED, .65)
                .add(Attributes.ARMOR, 2.22)
                .add(Attributes.ARMOR_TOUGHNESS, .5)
                .add(Attributes.KNOCKBACK_RESISTANCE, .9);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SKIN, 0);
        entityData.define(SPECTRAL, true);
    }

    public int skin() {
        return ShadowPersonRules.skin(entityData.get(SKIN));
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
        entityData.set(SKIN, ShadowPersonRules.skin(tag.getInt("skin")));
        entityData.set(SPECTRAL, ShadowPersonRules.savedSpectral(tag));
        lifeTime = ShadowPersonRules.savedLifetime(tag, lifeTime);
    }

    private boolean prey(LivingEntity target) {
        return target != this
                && !target.getUUID().equals(summoner)
                && ShadowPersonRules.prey(
                        target instanceof Player,
                        target instanceof Villager,
                        target instanceof AbstractIllager,
                        target instanceof Witch,
                        target instanceof IronGolem);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(
                0,
                new BreakDoorGoal(this, difficulty -> difficulty == Difficulty.HARD) {
                    @Override
                    public boolean canUse() {
                        return level.getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)
                                && super.canUse();
                    }

                    @Override
                    public boolean canContinueToUse() {
                        return level.getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)
                                && net.minecraftforge.common.ForgeHooks.canEntityDestroy(
                                        level, doorPos, ShadowPersonEntity.this)
                                && super.canContinueToUse();
                    }
                });
        goalSelector.addGoal(1, new MeleeAttackGoal(this, .5, false));
        goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 5, 1));
        goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        goalSelector.addGoal(3, new RandomStrollGoal(this, .65 * 2 / 3));
        goalSelector.addGoal(3, new LeapAtTargetGoal(this, .4F));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, .8));
        targetSelector.addGoal(0, new HurtByTargetGoal(this).setAlertOthers());
        targetSelector.addGoal(
                1,
                new NearestAttackableTargetGoal<>(
                        this, Player.class, 10, false, false, this::prey));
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
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    public boolean canBreatheUnderwater() {
        return true;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return !hasCustomName();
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
        if (ShadowPersonRules.expired(spectral(), lifeTime)) {
            ((ServerLevel) level)
                    .sendParticles(ParticleTypes.SMOKE, getX(), getY(), getZ(), 20, .3, .3, .3, 0);
            discard();
            return;
        }
        if (spectral()) lifeTime--;
        guardSummoner();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENDERMAN_SCREAM;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENDERMAN_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {}
}
