package com.bewitchment.entity;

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
import net.minecraft.world.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.world.level.*;
import net.minecraft.sounds.*;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.ai.goal.target.*;

public abstract class LegacyBirdEntity extends TamableAnimal implements net.minecraft.world.entity.animal.FlyingAnimal {
    private static final EntityDataAccessor<Integer> SKIN=SynchedEntityData.defineId(LegacyBirdEntity.class,EntityDataSerializers.INT);
    private int shearTimer, shedTime;
    private static final EntityDataAccessor<Integer> PECK=SynchedEntityData.defineId(LegacyBirdEntity.class,EntityDataSerializers.INT);
    protected abstract boolean owl();
    protected LegacyBirdEntity(EntityType<? extends LegacyBirdEntity> type,Level world){
        super(type,world);xpReward=5;
        moveControl=new net.minecraft.world.entity.ai.control.FlyingMoveControl(this,10,false);
        shedTime=BirdRules.shedDelay(random);entityData.set(PECK,random.nextInt(600)+30);
    }
    public static AttributeSupplier.Builder attributes(boolean owl){return Animal.createMobAttributes()
        .add(Attributes.MAX_HEALTH,8).add(Attributes.MOVEMENT_SPEED,.1).add(Attributes.FOLLOW_RANGE,10)
        .add(Attributes.ATTACK_DAMAGE,owl?2.5:1.5).add(Attributes.FLYING_SPEED,owl?.8:1);}
    @Override protected net.minecraft.world.entity.ai.navigation.PathNavigation createNavigation(Level world){
        net.minecraft.world.entity.ai.navigation.FlyingPathNavigation path=new net.minecraft.world.entity.ai.navigation.FlyingPathNavigation(this,world);
        path.setCanPassDoors(true);path.setCanFloat(true);path.setCanOpenDoors(false);return path;
    }
    @Override protected void registerGoals(){
        double flight=owl()?.8:1;
        goalSelector.addGoal(0,new FloatGoal(this));goalSelector.addGoal(1,new SitWhenOrderedToGoal(this));
        if(owl())goalSelector.addGoal(1,new OwlShadeGoal(this));
        goalSelector.addGoal(2,new BreedGoal(this,.05));goalSelector.addGoal(2,new MeleeAttackGoal(this,.5,false));
        goalSelector.addGoal(3,new LookAtPlayerGoal(this,Player.class,5,1));
        goalSelector.addGoal(3,new FollowParentGoal(this,flight));
        goalSelector.addGoal(3,new WaterAvoidingRandomFlyingGoal(this,flight));
        goalSelector.addGoal(4,new FollowOwnerGoal(this,flight,10,2,true));
        targetSelector.addGoal(0,new HurtByTargetGoal(this).setAlertOthers());
        targetSelector.addGoal(0,new OwnerHurtByTargetGoal(this));targetSelector.addGoal(1,new OwnerHurtTargetGoal(this));
        if(owl())targetSelector.addGoal(2,new NonTameRandomTargetGoal<>(this,LivingEntity.class,false,e->e instanceof net.minecraft.world.entity.ambient.Bat || e instanceof Chicken || net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("bewitchment","lizard").equals(e.getType().getRegistryName()) || e instanceof Rabbit || e instanceof Parrot || e.getClass().getName().endsWith("Rat")));
    }
    @Override protected void defineSynchedData(){super.defineSynchedData();entityData.define(SKIN,0);entityData.define(PECK,80);}
    public int skin(){return owl()?CreatureRules.skin(entityData.get(SKIN)):0;}
    public void skin(int value){entityData.set(SKIN,CreatureRules.skin(value));}
    @Override public void addAdditionalSaveData(CompoundTag tag){super.addAdditionalSaveData(tag);tag.putInt("skin",skin());tag.putInt("shearTimer",shearTimer);tag.putInt("shedTime",shedTime);}
    @Override public void readAdditionalSaveData(CompoundTag tag){super.readAdditionalSaveData(tag);skin(tag.getInt("skin"));shearTimer=BirdRules.shearTimer(tag.getInt("shearTimer"));if(tag.contains("shedTime",3))shedTime=BirdRules.shedTimer(tag.getInt("shedTime"));}
    @Override public SpawnGroupData finalizeSpawn(ServerLevelAccessor world,DifficultyInstance difficulty,MobSpawnType reason,SpawnGroupData data,CompoundTag tag){
        skin(random.nextInt(owl()?4:1));return super.finalizeSpawn(world,difficulty,reason,data,tag);
    }
    @Override public void setTame(boolean tame){super.setTame(tame);if(getAttribute(Attributes.MAX_HEALTH)!=null)getAttribute(Attributes.MAX_HEALTH).setBaseValue(CreatureRules.health(tame));}
    @Override public LegacyBirdEntity getBreedOffspring(ServerLevel world,AgeableMob other){
        LegacyBirdEntity child=(LegacyBirdEntity)getType().create(world);
        if(child!=null)child.skin(random.nextBoolean()?skin():other instanceof LegacyBirdEntity?((LegacyBirdEntity)other).skin():skin());
        return child; // Legacy offspring inherit a skin, not ownership.
    }
    @Override public boolean canMate(Animal other){
        return other!=this && other instanceof LegacyBirdEntity && other.getType()==getType() && isTame() && ((LegacyBirdEntity)other).isTame()
                && isInLove() && other.isInLove() && !isOrderedToSit() && !((LegacyBirdEntity)other).isOrderedToSit();
    }
    @Override public boolean isFood(ItemStack stack){return owl()?stack.getItem()==Items.RABBIT:stack.is(net.minecraftforge.common.Tags.Items.SEEDS);}
    @Override public InteractionResult mobInteract(Player player,InteractionHand hand){
        ItemStack held=player.getItemInHand(hand);
        if(held.getItem() instanceof com.bewitchment.item.BolineItem){
            if(!level.isClientSide && shearTimer==0){
                spawnAtLocation(new ItemStack(feather(),BirdRules.featherCount(random)));
                shearTimer=12000;
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        if(!isTame() && tamingFood(held.getItem())){
            if(!level.isClientSide){
                if(!player.isCreative())held.shrink(1);
                if(!isSilent())playSound(SoundEvents.PARROT_EAT,1,1+(random.nextFloat()-random.nextFloat())*.2F);
                if(CreatureRules.tameRoll(random.nextInt(5)) && !ForgeEventFactory.onAnimalTame(this,player)){
                    tame(player);heal(getMaxHealth());setTarget(null);level.broadcastEntityEvent(this,(byte)7);
                }else level.broadcastEntityEvent(this,(byte)6);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        if(isTame() && isOwnedBy(player) && !isFood(held)){
            if(!level.isClientSide){setOrderedToSit(!isOrderedToSit());setJumping(false);getNavigation().stop();setTarget(null);}
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        return super.mobInteract(player,hand);
    }
    @Override public boolean hurt(DamageSource source,float amount){
        Entity attacker=source.getEntity();
        boolean hit=super.hurt(source,CreatureRules.reducedDamage(amount,attacker!=null && !(attacker instanceof Player) && !(attacker instanceof AbstractArrow)));
        if(hit && !level.isClientSide)setOrderedToSit(false);
        return hit;
    }
    private Item feather(){return owl()?Items.FEATHER:com.bewitchment.registry.ModItems.RAVENS_FEATHER.get();}
    private boolean tamingFood(Item item){
        if(owl())return item==Items.CHICKEN || item==Items.RABBIT || item==Items.EGG || item==Items.RABBIT_FOOT || net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("bewitchment","lizard_leg").equals(item.getRegistryName());
        return item==Items.GOLD_NUGGET || item==Items.IRON_NUGGET || item==com.bewitchment.registry.ModItems.COLD_IRON_NUGGET.get() || item==com.bewitchment.registry.ModItems.SILVER_NUGGET.get();
    }
    @Override public boolean doHurtTarget(Entity target){return target.hurt(DamageSource.mobAttack(this),(float)getAttributeValue(Attributes.ATTACK_DAMAGE));}
    @Override public int getMaxSpawnClusterSize(){return 6;}
    public int peckTime(){return entityData.get(PECK);}
    public boolean isFlying(){return !isOnGround();}
    @Override public boolean causeFallDamage(float distance,float multiplier,DamageSource source){return false;}
    @Override protected void checkFallDamage(double y,boolean grounded,net.minecraft.world.level.block.state.BlockState state,net.minecraft.core.BlockPos pos){}
    @Override public void aiStep(){
        super.aiStep();
        if(!isOnGround() && getDeltaMovement().y<=0)setDeltaMovement(getDeltaMovement().multiply(1,.6,1));
        if(!level.isClientSide){
            if(CreatureRules.lizardHeals(tickCount))heal(2);
            if(shearTimer>0)shearTimer--;
            if(!isBaby() && --shedTime<=0){spawnAtLocation(feather());shedTime=BirdRules.shedDelay(random);}
            if(!owl()){
                int peck=peckTime();if((!isOnGround() || getMoveControl().hasWanted()) && peck<=61)peck=80;
                entityData.set(PECK,--peck<=0?random.nextInt(600)+30:peck);
            }
        }
    }
    @Override protected SoundEvent getAmbientSound(){return owl()?ModCreatures.OWL_HOOT.get():ModCreatures.RAVEN_CRY.get();}
    @Override protected float getSoundVolume(){return owl()?.5F:super.getSoundVolume();}
}
