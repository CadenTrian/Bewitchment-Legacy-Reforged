package com.bewitchment.entity;

import com.bewitchment.registry.*;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.*;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.pathfinder.BlockPathTypes;

/** Port of Joseph's legacy Cleaver, with server-authoritative combat and safe player packets. */
public final class CleaverEntity extends SummonableMonster {
    private static final EntityDataAccessor<Integer> SKIN =
            SynchedEntityData.defineId(CleaverEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SPECTRAL =
            SynchedEntityData.defineId(CleaverEntity.class, EntityDataSerializers.BOOLEAN);
    private int lifeTime, attackTimer;

    public CleaverEntity(EntityType<? extends CleaverEntity> type, Level world) {
        super(type, world);
        xpReward = 25;
        setPathfindingMalus(BlockPathTypes.LAVA, 8);
        setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0);
        setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 40)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.FOLLOW_RANGE, 32)
                .add(Attributes.MOVEMENT_SPEED, .55)
                .add(Attributes.ARMOR, 3.5)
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
        return CleaverRules.skin(entityData.get(SKIN));
    }

    public boolean spectral() {
        return entityData.get(SPECTRAL);
    }

    public int attackTimer() {
        return attackTimer;
    }

    @Override
    public SpawnGroupData finalizeSpawn(
            ServerLevelAccessor world,
            DifficultyInstance difficulty,
            MobSpawnType reason,
            SpawnGroupData data,
            CompoundTag tag) {
        data = super.finalizeSpawn(world, difficulty, reason, data, tag);
        entityData.set(SKIN, random.nextInt(2));
        populateDefaultEquipmentSlots(difficulty);
        populateDefaultEquipmentEnchantments(difficulty);
        return data;
    }

    @Override
    protected void populateDefaultEquipmentSlots(DifficultyInstance difficulty) {
        super.populateDefaultEquipmentSlots(difficulty);
        setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.CLEAVER_SWORD.get()));
        setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.GOLDEN_HELMET));
        setItemSlot(EquipmentSlot.CHEST, new ItemStack(Items.GOLDEN_CHESTPLATE));
    }

    @Override
    protected void pickUpItem(net.minecraft.world.entity.item.ItemEntity item) {
        if ((item.getItem().getItem() instanceof SwordItem
                || item.getItem().getItem() instanceof ArmorItem
                || item.getItem().getItem() instanceof ShieldItem)) super.pickUpItem(item);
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
        entityData.set(SKIN, CleaverRules.skin(tag.getInt("skin")));
        entityData.set(SPECTRAL, tag.getBoolean("spectral"));
        lifeTime = Math.max(0, tag.getInt("lifeTimeTick"));
    }

    private boolean prey(LivingEntity target) {
        return target != this
                && !target.getUUID().equals(summoner)
                && BafometyrRules.prey(
                        target instanceof Player,
                        target instanceof FeuerwurmEntity
                                || net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                                "bewitchment", "hellhound")
                                        .equals(target.getType().getRegistryName())
                                || target instanceof BafometyrEntity,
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
        goalSelector.addGoal(1, new MeleeAttackGoal(this, .75, false));
        goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 5, 1));
        goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        goalSelector.addGoal(3, new RandomStrollGoal(this, .55 * 2 / 3));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, .8));
        targetSelector.addGoal(0, new HurtByTargetGoal(this));
        targetSelector.addGoal(
                1,
                new NearestAttackableTargetGoal<>(
                        this, LivingEntity.class, 10, false, false, this::prey));
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (level.isClientSide) return false;
        boolean hit =
                target.hurt(
                        DamageSource.mobAttack(this),
                        CleaverRules.damage(getAttributeValue(Attributes.ATTACK_DAMAGE)));
        if (hit) {
            setLastHurtMob(target);
            if (getTarget() != null) {
                doEnchantDamageEffects(this, target);
                int roll = random.nextInt(100);
                if (target instanceof LivingEntity) {
                    attackTimer = 20;
                    level.broadcastEntityEvent(this, (byte) 4);
                    if (CleaverRules.cripples(roll)) {
                        ((LivingEntity) target)
                                .addEffect(
                                        new MobEffectInstance(
                                                MobEffects.MOVEMENT_SLOWDOWN,
                                                500,
                                                3,
                                                false,
                                                false));
                        target.setDeltaMovement(target.getDeltaMovement().add(0, 0, -1.5));
                        target.hasImpulse = true;
                        if (target instanceof net.minecraft.server.level.ServerPlayer)
                            ((net.minecraft.server.level.ServerPlayer) target)
                                    .connection.send(
                                            new net.minecraft.network.protocol.game
                                                    .ClientboundSetEntityMotionPacket(target));
                    }
                }
            }
        }
        return hit;
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event == 4) attackTimer = 20;
        else if (event == 5) attackTimer = Integer.MAX_VALUE - 1;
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
        attackTimer = BafometyrRules.nextAttackTimer(attackTimer);
        if (level.isClientSide) return;
        if (spectral() && lifeTime-- <= 0) {
            ((ServerLevel) level)
                    .sendParticles(ParticleTypes.SMOKE, getX(), getY(), getZ(), 20, .3, .3, .3, 0);
            discard();
            return;
        }
        if (isAlive() && CleaverRules.enrages(tickCount, getHealth(), getMaxHealth())) {
            addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 2000, 0));
            addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 2000, 0));
            level.playSound(
                    null,
                    blockPosition(),
                    ModCreatures.CLEAVER_IDLE.get(),
                    SoundSource.HOSTILE,
                    1,
                    1);
            attackTimer = Integer.MAX_VALUE - 1;
            level.broadcastEntityEvent(this, (byte) 5);
        }
        guardSummoner();
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModCreatures.CLEAVER_IDLE.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModCreatures.CLEAVER_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModCreatures.CLEAVER_DEATH.get();
    }
}
