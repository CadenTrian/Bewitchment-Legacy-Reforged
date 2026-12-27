package com.bewitchment.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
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
import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

public final class CambionEntity extends SummonableMonster {
    private static final EntityDataAccessor<Integer> SKIN =
            SynchedEntityData.defineId(CambionEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SPECTRAL =
            SynchedEntityData.defineId(CambionEntity.class, EntityDataSerializers.BOOLEAN);
    private int lifeTime;

    public CambionEntity(EntityType<? extends CambionEntity> type, Level world) {
        super(type, world);
        xpReward = 25;
        ((net.minecraft.world.entity.ai.navigation.GroundPathNavigation) getNavigation())
                .setCanOpenDoors(true);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 35)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.FOLLOW_RANGE, 32)
                .add(Attributes.MOVEMENT_SPEED, .6)
                .add(Attributes.ARMOR, 1)
                .add(Attributes.ARMOR_TOUGHNESS, 1)
                .add(Attributes.KNOCKBACK_RESISTANCE, .2);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SKIN, 0);
        entityData.define(SPECTRAL, false);
    }

    public int skin() {
        return CreatureRules.skin(entityData.get(SKIN));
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
        int variant = random.nextInt(4),
                a = random.nextInt(6),
                b = random.nextInt(8),
                c = random.nextInt(4),
                d = random.nextInt(8);
        if (data instanceof GroupData) variant = ((GroupData) data).variant;
        else data = new GroupData(variant);
        entityData.set(SKIN, CreatureRules.skin(variant));
        net.minecraft.world.item.Item chest = CambionRules.chest(a),
                weapon = CambionRules.weapon(b, d);
        if (chest != net.minecraft.world.item.Items.AIR)
            setItemSlot(
                    net.minecraft.world.entity.EquipmentSlot.CHEST,
                    new net.minecraft.world.item.ItemStack(chest));
        if (weapon != net.minecraft.world.item.Items.AIR)
            setItemSlot(
                    net.minecraft.world.entity.EquipmentSlot.MAINHAND,
                    new net.minecraft.world.item.ItemStack(weapon));
        if (c < 2)
            setItemSlot(
                    net.minecraft.world.entity.EquipmentSlot.OFFHAND,
                    new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.SHIELD));
        else if (c > 2) populateDefaultEquipmentSlots(difficulty);
        setCanPickUpLoot(random.nextFloat() < .55F * difficulty.getSpecialMultiplier());
        populateDefaultEquipmentEnchantments(difficulty);
        return data;
    }

    public static final class GroupData implements SpawnGroupData {
        final int variant;

        public GroupData(int variant) {
            this.variant = CreatureRules.skin(variant);
        }
    }

    @Override
    protected void pickUpItem(net.minecraft.world.entity.item.ItemEntity item) {
        if (CambionRules.canPickUp(item.getItem().getItem())) super.pickUpItem(item);
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath("minecraft", "entities/witch");
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("CambionType", skin());
        tag.putBoolean("spectral", spectral());
        tag.putInt("lifeTimeTick", lifeTime);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(SKIN, CreatureRules.skin(tag.getInt("CambionType")));
        entityData.set(SPECTRAL, tag.getBoolean("spectral"));
        lifeTime = Math.max(0, tag.getInt("lifeTimeTick"));
    }

    private int attackTimer;

    public int attackTimer() {
        return attackTimer;
    }

    private boolean prey(LivingEntity target) {
        return target != this && !target.getUUID().equals(summoner) && CambionRules.prey(target);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, .35, false));
        goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 5, 1));
        goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        goalSelector.addGoal(3, new RandomStrollGoal(this, .4));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, .8));

        goalSelector.addGoal(3, new OpenDoorGoal(this, true));
        targetSelector.addGoal(0, new HurtByTargetGoal(this));

        targetSelector.addGoal(
                1,
                new NearestAttackableTargetGoal<>(
                        this, LivingEntity.class, 10, true, false, this::prey));
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (level.isClientSide) return false;
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity) {
            attackTimer = 10;
            level.broadcastEntityEvent(this, (byte) 4);
            int effect = CambionRules.attackEffect(random.nextInt(100), random.nextInt(100));
            if (effect == 1) target.setSecondsOnFire(25);
            else if (effect == 2)
                ((LivingEntity) target)
                        .addEffect(new MobEffectInstance(MobEffects.POISON, 500, 0, false, true));
        }
        return hit;
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event == 4) attackTimer = 10;
        else super.handleEntityEvent(event);
    }

    @Override
    protected boolean shouldDropLoot() {
        return !spectral() && super.shouldDropLoot();
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        if (!spectral()) super.dropCustomDeathLoot(source, looting, recentlyHit);
    }

    @Override
    protected int getExperienceReward(Player player) {
        return spectral() ? 0 : super.getExperienceReward(player);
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
        guardSummoner();
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.EVOKER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.EVOKER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.EVOKER_DEATH;
    }
}
