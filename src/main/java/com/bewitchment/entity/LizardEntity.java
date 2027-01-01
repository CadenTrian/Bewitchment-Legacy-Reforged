package com.bewitchment.entity;

import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.*;
import net.minecraft.world.*;
import net.minecraft.world.level.*;
import net.minecraft.sounds.*;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.server.level.ServerLevel;
import com.bewitchment.registry.ModCreatures;

public final class LizardEntity extends Animal {
    private static final EntityDataAccessor<Integer> SKIN=SynchedEntityData.defineId(LizardEntity.class,EntityDataSerializers.INT);
    public LizardEntity(EntityType<? extends LizardEntity> type,Level world){super(type,world);xpReward=5;}
    public static AttributeSupplier.Builder attributes(){return Animal.createMobAttributes().add(Attributes.MAX_HEALTH,10).add(Attributes.MOVEMENT_SPEED,.6).add(Attributes.FOLLOW_RANGE,6);}
    @Override protected void registerGoals(){
        goalSelector.addGoal(0,new PanicGoal(this,.6));
        goalSelector.addGoal(0,new FloatGoal(this));
        goalSelector.addGoal(1,new BreedGoal(this,.3));
        goalSelector.addGoal(2,new LookAtPlayerGoal(this,Player.class,5,1));
        goalSelector.addGoal(2,new FollowParentGoal(this,.6));
        goalSelector.addGoal(3,new RandomLookAroundGoal(this));
        goalSelector.addGoal(4,new RandomStrollGoal(this,.4));
        goalSelector.addGoal(5,new WaterAvoidingRandomStrollGoal(this,.5));
    }
    @Override protected void defineSynchedData(){super.defineSynchedData();entityData.define(SKIN,0);}
    public int skin(){return CreatureRules.skin(entityData.get(SKIN));}
    public void skin(int value){entityData.set(SKIN,CreatureRules.skin(value));}
    @Override public void addAdditionalSaveData(CompoundTag tag){super.addAdditionalSaveData(tag);tag.putInt("skin",skin());}
    @Override public void readAdditionalSaveData(CompoundTag tag){super.readAdditionalSaveData(tag);skin(tag.getInt("skin"));}
    @Override public SpawnGroupData finalizeSpawn(ServerLevelAccessor world,DifficultyInstance difficulty,MobSpawnType reason,SpawnGroupData data,CompoundTag tag){
        skin(random.nextInt(4));return super.finalizeSpawn(world,difficulty,reason,data,tag);
    }
    @Override public LizardEntity getBreedOffspring(ServerLevel world,AgeableMob other){
        LizardEntity child=ModCreatures.LIZARD.get().create(world);
        if(child!=null)child.skin(random.nextBoolean()?skin():other instanceof LizardEntity?((LizardEntity)other).skin():skin());
        return child;
    }
    @Override public boolean isFood(ItemStack stack){return stack.getItem()==Items.SPIDER_EYE;}
    @Override public int getMaxSpawnClusterSize(){return 6;}
    @Override public void aiStep(){super.aiStep();if(!level().isClientSide && getHealth()<getMaxHealth() && CreatureRules.lizardHeals(tickCount))heal(2);}
}
