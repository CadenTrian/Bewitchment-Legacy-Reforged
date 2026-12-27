package com.bewitchment.entity;

import com.bewitchment.registry.ModClothing;
import com.bewitchment.registry.ModCreatures;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.level.*;
import net.minecraft.world.level.pathfinder.BlockPathTypes;

import java.util.UUID;

/** Port of the original Bafometyr by Joseph, including its six-tick fireball burst. */
public final class BafometyrEntity extends SummonableMonster {
    private static final EntityDataAccessor<Boolean> SPECTRAL =
            SynchedEntityData.defineId(BafometyrEntity.class, EntityDataSerializers.BOOLEAN);
    private int lifeTime, flameTimer, attackTimer;

    public BafometyrEntity(EntityType<? extends BafometyrEntity> type, Level world) {
        super(type, world);
        xpReward = 25;
        setPathfindingMalus(BlockPathTypes.LAVA, 8);
        setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0);
        setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.FOLLOW_RANGE, 32)
                .add(Attributes.MOVEMENT_SPEED, .66)
                .add(Attributes.ARMOR, 1)
                .add(Attributes.ARMOR_TOUGHNESS, 1)
                .add(Attributes.KNOCKBACK_RESISTANCE, .3);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SPECTRAL, false);
    }

    public void summon(UUID owner, int ticks) {
        summoner = owner;
        lifeTime = Math.max(0, ticks);
        entityData.set(SPECTRAL, true);
    }

    public boolean spectral() {
        return entityData.get(SPECTRAL);
    }

    public int flameTimer() {
        return flameTimer;
    }

    public int attackTimer() {
        return attackTimer;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("skin", 0);
        tag.putBoolean("spectral", spectral());
        tag.putInt("lifeTimeTick", lifeTime);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(SPECTRAL, tag.getBoolean("spectral"));
        lifeTime = Math.max(0, tag.getInt("lifeTimeTick"));
    }

    private boolean prey(LivingEntity target) {
        return target != this
                && !target.getUUID().equals(summoner)
                && BafometyrRules.prey(
                        target instanceof Player,
                        ResourceLocation.fromNamespaceAndPath("bewitchment", "hellhound")
                                        .equals(target.getType().getRegistryName())
                                || ResourceLocation.fromNamespaceAndPath("bewitchment", "cleaver")
                                        .equals(target.getType().getRegistryName()),
                        target.fireImmune(),
                        target.getType()
                                .is(
                                        net.minecraft.tags.TagKey.create(
                                                net.minecraft.core.Registry.ENTITY_TYPE_REGISTRY,
                                                ResourceLocation.fromNamespaceAndPath(
                                                        "bewitchment", "demons"))),
                        target.getMobType() == MobType.UNDEAD,
                        ModClothing.hasSet(target, "besmirched"));
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, .75, false));
        goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 5, 1));
        goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        goalSelector.addGoal(3, new RandomStrollGoal(this, .66 * 2 / 3));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, .8));
        targetSelector.addGoal(0, new HurtByTargetGoal(this).setAlertOthers());
        targetSelector.addGoal(
                1,
                new NearestAttackableTargetGoal<>(
                        this, LivingEntity.class, 10, false, false, this::prey));
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        // The original ignites before damage is attempted, even when that damage is rejected.
        if (!level.isClientSide && target instanceof LivingEntity) {
            swing(net.minecraft.world.InteractionHand.MAIN_HAND);
            target.setSecondsOnFire(25);
        }
        return super.doHurtTarget(target);
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event == 4) attackTimer = 40;
        else super.handleEntityEvent(event);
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
        flameTimer = BafometyrRules.flame(flameTimer + 1);
        attackTimer = BafometyrRules.nextAttackTimer(attackTimer);
        if (level.isClientSide) return;
        if (spectral() && lifeTime-- <= 0) {
            ((ServerLevel) level)
                    .sendParticles(ParticleTypes.SMOKE, getX(), getY(), getZ(), 20, .3, .3, .3, 0);
            discard();
            return;
        }
        guardSummoner();
        LivingEntity target = getTarget();
        if (isAlive()
                && target != null
                && target.isAlive()
                && BafometyrRules.fires(tickCount, distanceToSqr(target))) {
            double spread = BafometyrRules.spread(distanceToSqr(target));
            SmallFireball fireball =
                    new SmallFireball(
                            level,
                            this,
                            target.getX() - getX() + random.nextGaussian() * spread,
                            target.getY()
                                    + target.getBbHeight() / 2.0
                                    - (getY() + getBbHeight() / 2.0),
                            target.getZ() - getZ() + random.nextGaussian() * spread);
            fireball.setPos(getX(), getY() + getBbHeight() / 2.0 + .5, getZ());
            if (level.addFreshEntity(fireball)) {
                level.levelEvent(null, 1018, blockPosition(), 0);
                attackTimer = 40;
                level.broadcastEntityEvent(this, (byte) 4);
            }
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return com.bewitchment.registry.ModSounds.BAFOMETYR_LIVING.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModCreatures.BAFOMETYR_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModCreatures.BAFOMETYR_DEATH.get();
    }
}
