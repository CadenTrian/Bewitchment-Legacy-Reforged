package com.bewitchment.entity;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.registry.ModCreatures;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.*;
import net.minecraft.world.level.*;
import net.minecraft.sounds.*;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.*;
import net.minecraft.world.level.*;
import net.minecraft.sounds.*;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.event.ForgeEventFactory;

public final class SnakeEntity extends TamableAnimal {
    private static final EntityDataAccessor<Integer> HISS=SynchedEntityData.defineId(SnakeEntity.class,EntityDataSerializers.INT);
    private int milkTimer;
    private static final EntityDataAccessor<Integer> SKIN=SynchedEntityData.defineId(SnakeEntity.class,EntityDataSerializers.INT);
    public SnakeEntity(EntityType<? extends SnakeEntity> type,Level world){super(type,world);xpReward=5;entityData.set(HISS,random.nextInt(600)+30);}
    public static AttributeSupplier.Builder attributes(){return Animal.createMobAttributes().add(Attributes.MAX_HEALTH,8).add(Attributes.MOVEMENT_SPEED,.3).add(Attributes.FOLLOW_RANGE,15).add(Attributes.ATTACK_DAMAGE,1.5);}
    @Override protected void registerGoals(){
        goalSelector.addGoal(0,new FloatGoal(this));goalSelector.addGoal(1,new SitWhenOrderedToGoal(this));
        goalSelector.addGoal(2,new BreedGoal(this,.15));goalSelector.addGoal(2,new MeleeAttackGoal(this,.5,false));
        goalSelector.addGoal(3,new LookAtPlayerGoal(this,Player.class,5,1));
        goalSelector.addGoal(5,new WaterAvoidingRandomStrollGoal(this,.3));
        goalSelector.addGoal(3,new FollowParentGoal(this,.3));goalSelector.addGoal(3,new RandomStrollGoal(this,.3));
        goalSelector.addGoal(3,new RandomLookAroundGoal(this));goalSelector.addGoal(4,new FollowOwnerGoal(this,.3,10,2,false));
        targetSelector.addGoal(0,new HurtByTargetGoal(this).setAlertOthers());
        targetSelector.addGoal(0,new OwnerHurtByTargetGoal(this));targetSelector.addGoal(1,new OwnerHurtTargetGoal(this));
        targetSelector.addGoal(2,new NonTameRandomTargetGoal<>(this,Player.class,true,e->distanceToSqr(e)<1));
        targetSelector.addGoal(3,new NonTameRandomTargetGoal<>(this,LivingEntity.class,false,e->e instanceof Chicken || e instanceof LizardEntity || e instanceof Rabbit || e instanceof Parrot || e.getClass().getName().endsWith("Rat")));
    }
    @Override protected void defineSynchedData(){super.defineSynchedData();entityData.define(SKIN,0);entityData.define(HISS,80);}
    public int hissTime(){return entityData.get(HISS);}
    public int skin(){return SnakeRules.skin(entityData.get(SKIN));}
    public void skin(int value){entityData.set(SKIN,SnakeRules.skin(value));}
    @Override public void addAdditionalSaveData(CompoundTag tag){super.addAdditionalSaveData(tag);tag.putInt("skin",skin());tag.putInt("milkTimer",milkTimer);}
    @Override public void readAdditionalSaveData(CompoundTag tag){super.readAdditionalSaveData(tag);skin(tag.getInt("skin"));milkTimer=SnakeRules.cooldown(tag.getInt("milkTimer"));}
    @Override public SpawnGroupData finalizeSpawn(ServerLevelAccessor world,DifficultyInstance difficulty,MobSpawnType reason,SpawnGroupData data,CompoundTag tag){
        skin(random.nextInt(6));return super.finalizeSpawn(world,difficulty,reason,data,tag);
    }
    @Override public void setTame(boolean tame){super.setTame(tame);if(getAttribute(Attributes.MAX_HEALTH)!=null)getAttribute(Attributes.MAX_HEALTH).setBaseValue(CreatureRules.health(tame));}
    @Override public SnakeEntity getBreedOffspring(ServerLevel world,AgeableMob other){
        SnakeEntity child=ModCreatures.SNAKE.get().create(world);
        if(child!=null)child.skin(random.nextBoolean()?skin():other instanceof SnakeEntity?((SnakeEntity)other).skin():skin());
        return child; // Legacy offspring inherit a skin, not ownership.
    }
    @Override public boolean canMate(Animal other){
        return other!=this && other instanceof SnakeEntity && isTame() && ((SnakeEntity)other).isTame()
                && isInLove() && other.isInLove() && !isOrderedToSit() && !((SnakeEntity)other).isOrderedToSit();
    }
    @Override public boolean isFood(ItemStack stack){return stack.getItem()==Items.RABBIT;}
    @Override public InteractionResult mobInteract(Player player,InteractionHand hand){
        ItemStack held=player.getItemInHand(hand);
        if(held.getItem()==Items.GLASS_BOTTLE){
            if(!level().isClientSide){
                boolean roll=random.nextBoolean();
                if(SnakeRules.canMilk(isBaby(),milkTimer,roll)){
                    ItemStack venom=new ItemStack(com.bewitchment.registry.ModItems.SNAKE_VENOM.get());
                    player.setItemInHand(hand,ItemUtils.createFilledResult(held,player,venom));
                    milkTimer=3600;playSound(SoundEvents.BOTTLE_FILL,1,1);
                }else if(SnakeRules.milkAngers(milkTimer,roll)){
                    setOrderedToSit(false);setTarget(player);setLastHurtByMob(player);
                }
            }
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        if(!isTame() && SnakeRules.tamingFood(held.getItem())){
            if(!level().isClientSide){
                if(!player.isCreative())held.shrink(1);
                if(!isSilent())playSound(SoundEvents.PARROT_EAT,1,1+(random.nextFloat()-random.nextFloat())*.2F);
                if(CreatureRules.tameRoll(random.nextInt(5)) && !ForgeEventFactory.onAnimalTame(this,player)){
                    tame(player);heal(getMaxHealth());setTarget(null);level().broadcastEntityEvent(this,(byte)7);
                }else level().broadcastEntityEvent(this,(byte)6);
            }
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        if(isTame() && isOwnedBy(player) && !isFood(held)){
            if(!level().isClientSide){setOrderedToSit(!isOrderedToSit());setJumping(false);getNavigation().stop();setTarget(null);}
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        return super.mobInteract(player,hand);
    }
    @Override public boolean hurt(DamageSource source,float amount){
        Entity attacker=source.getEntity();
        boolean hit=super.hurt(source,CreatureRules.reducedDamage(amount,attacker!=null && !(attacker instanceof Player) && !(attacker instanceof AbstractArrow)));
        if(hit && !level().isClientSide)setOrderedToSit(false);
        return hit;
    }
    @Override public boolean doHurtTarget(Entity target){
        if(level().isClientSide)return false;
        boolean hit=super.doHurtTarget(target);
        if(hit && target instanceof LivingEntity)((LivingEntity)target).addEffect(new MobEffectInstance(MobEffects.POISON,100,0,false,false));
        return hit;
    }
    @Override public boolean canBeAffected(MobEffectInstance effect){return effect.getEffect()!=MobEffects.POISON && super.canBeAffected(effect);}
    @Override public int getMaxSpawnClusterSize(){return 6;}
    @Override public void aiStep(){
        super.aiStep();
        if(!onGround() && getDeltaMovement().y<=0)setDeltaMovement(getDeltaMovement().multiply(1,.6,1));
        if(!level().isClientSide){
            if(CreatureRules.lizardHeals(tickCount))heal(2);
            if(milkTimer>0)milkTimer--;
            int hiss=hissTime();
            if((!onGround() || getMoveControl().hasWanted()) && hiss<=61)hiss=80;
            entityData.set(HISS,--hiss<=0?random.nextInt(600)+30:hiss);
        }
    }
    @Override protected void playStepSound(net.minecraft.core.BlockPos pos,net.minecraft.world.level.block.state.BlockState state){}
    @Override public void thunderHit(ServerLevel world,net.minecraft.world.entity.LightningBolt bolt){
        if(!isAlive() || world.getDifficulty()==Difficulty.PEACEFUL)return;
        FeuerwurmEntity converted=ModCreatures.FEUERWURM.get().create(world);
        if(converted==null)return;
        converted.moveTo(getX(),getY(),getZ(),getYRot(),getXRot());converted.setNoAi(isNoAi());
        if(hasCustomName()){converted.setCustomName(getCustomName());converted.setCustomNameVisible(isCustomNameVisible());}
        if(isPersistenceRequired())converted.setPersistenceRequired();
        net.minecraft.world.phys.AABB box=converted.getBoundingBox();
        if(box.minY<world.getMinBuildHeight() || box.maxY>world.getMaxBuildHeight() || !world.getWorldBorder().isWithinBounds(box)
                || !LoadedChunks.cover(world, net.minecraft.core.BlockPos.containing(box.minX,box.minY,box.minZ),net.minecraft.core.BlockPos.containing(box.maxX,box.maxY,box.maxZ))
                || !world.noCollision(this,box) || world.containsAnyLiquid(box))return;
        // Legacy conversion starts with skin zero; ownership and baby state are not inherited.
        if(world.addFreshEntity(converted))discard();
    }
}
