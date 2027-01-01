package com.bewitchment.entity;

import com.bewitchment.registry.*;
import com.bewitchment.world.DemonPledges;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Witch;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

public final class LeonardEntity extends GreaterDemonEntity {
    private int stewTimer;

    public LeonardEntity(EntityType<? extends LeonardEntity> type, Level world) {
        super(type, world);
        xpReward = 165;
        setPersistenceRequired();
        setDropChance(EquipmentSlot.MAINHAND, 0);
    }

    public static AttributeSupplier.Builder attributes() {
        return LeonardRules.attributes(Monster.createMonsterAttributes());
    }

    @Override
    public DemonPledges.Patron patron() {
        return DemonPledges.Patron.LEONARD;
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, .5, false));
        goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 5, 1));
        goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        goalSelector.addGoal(3, new RandomStrollGoal(this, .5 * 2 / 3));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, .8));
        targetSelector.addGoal(0, new HurtByTargetGoal(this).setAlertOthers());
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, false));
        targetSelector.addGoal(
                2,
                new NearestAttackableTargetGoal<>(
                        this,
                        LivingEntity.class,
                        10,
                        false,
                        false,
                        e ->
                                e instanceof Villager
                                        || e instanceof AbstractIllager
                                        || e instanceof Witch
                                        || e instanceof IronGolem));
    }

    @Override
    public SpawnGroupData finalizeSpawn(
            ServerLevelAccessor world,
            DifficultyInstance difficulty,
            MobSpawnType reason,
            SpawnGroupData data,
            CompoundTag tag) {
        setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.LEONARDS_WAND.get()));
        return super.finalizeSpawn(world, difficulty, reason, data, tag);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!level().isClientSide
                && isAlive()
                && LeonardRules.stew(
                        DemonPledges.get((ServerLevel) level()).has(player.getUUID(), patron()),
                        hand == InteractionHand.MAIN_HAND,
                        player.getItemInHand(hand).getItem() == Items.BOWL,
                        player.experienceLevel,
                        stewTimer)) {
            ItemStack bowls = player.getItemInHand(hand);
            bowls.shrink(1);
            ItemStack stew = new ItemStack(ModItems.STEW_OF_THE_GROTESQUE.get());
            if (bowls.isEmpty()) player.setItemInHand(hand, stew);
            else if (!player.getInventory().add(stew)) player.drop(stew, false);
            stewTimer = 24000;
            level().playSound(
                    null,
                    player.blockPosition(),
                    SoundEvents.BOTTLE_FILL,
                    SoundSource.PLAYERS,
                    1,
                    1);
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive()) return;
        if (stewTimer > 0) stewTimer--;
        if (LeonardRules.pulse(tickCount, 200)) {
            if (getHealth() < getMaxHealth()) buff(MobEffects.REGENERATION, 100, 1, 6);
            if (getHealth() / getMaxHealth() < .4F) buff(MobEffects.DAMAGE_RESISTANCE, 100, 0, 6);
        }
        LivingEntity target = getTarget();
        if (getHealth() / getMaxHealth() < .25F
                && target != null
                && target.isAlive()
                && !target.hasEffect(ModEffects.MORTAL_COIL.get()))
            target.addEffect(new MobEffectInstance(ModEffects.MORTAL_COIL.get(), 6000));
        if (LeonardRules.pulse(tickCount, 450)) {
            ((ServerLevel) level())
                    .sendParticles(
                            ParticleTypes.ENCHANT,
                            getX(),
                            getY(),
                            getZ(),
                            128,
                            getBbWidth(),
                            getBbHeight() + 1,
                            getBbWidth(),
                            .1);
            buff(MobEffects.DAMAGE_BOOST, 300, 1, 5);
            addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 300, 1));
            addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, 1));
            return;
        }
        if (target instanceof Player
                && target.isAlive()
                && LeonardRules.pulse(tickCount, 100)
                && distanceToSqr(target) > 16) {
            double spread = DemonRules.spread(distanceToSqr(target));
            SmallFireball ball =
                    new SmallFireball(
                            level(),
                            this,
                            target.getX() - getX() + random.nextGaussian() * spread,
                            target.getY() + target.getBbHeight() / 2 - (getY() + getBbHeight() / 2),
                            target.getZ() - getZ() + random.nextGaussian() * spread);
            ball.setPos(getX(), getY() + getBbHeight() / 2 + .5, getZ());
            if (level().addFreshEntity(ball)) level().levelEvent(null, 1018, blockPosition(), 0);
            swing(InteractionHand.MAIN_HAND);
        }
    }

    private void buff(MobEffect effect, int ticks, int amp, float volume) {
        addEffect(new MobEffectInstance(effect, ticks, amp));
        level().playSound(
                null,
                blockPosition(),
                SoundEvents.ENCHANTMENT_TABLE_USE,
                SoundSource.HOSTILE,
                volume,
                1);
        swing(InteractionHand.MAIN_HAND);
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        if (!level().isClientSide && entity instanceof Player)
            ((Player) entity).addEffect(new MobEffectInstance(ModEffects.MAGIC_WEAKNESS.get(), 60));
        return super.doHurtTarget(entity);
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effect) {
        return effect.getEffect().getCategory() != MobEffectCategory.HARMFUL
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
    public boolean canBreatheUnderwater() {
        return true;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }

    @Override
    public void die(DamageSource source) {
        if (!level().isClientSide)
            for (Player player :
                    level().getEntitiesOfClass(
                            Player.class,
                            new net.minecraft.world.phys.AABB(
                                    getX() - 16, getY() - 16, getZ() - 16, getX() + 16, getY() + 16,
                                    getZ() + 16)))
                player.removeEffect(ModEffects.MORTAL_COIL.get());
        super.die(source);
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.parse("bewitchment:entities/leonard");
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModCreatures.BAFOMETYR_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModCreatures.BAFOMETYR_DEATH.get();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("timer", stewTimer);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        stewTimer = LeonardRules.timer(tag.getInt("timer"));
    }
}
