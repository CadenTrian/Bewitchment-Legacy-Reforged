package com.bewitchment.entity;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.registry.*;
import com.bewitchment.world.DemonPledges;
import com.bewitchment.combat.PlayerCurses;
import com.bewitchment.combat.LevelPayment;
import com.bewitchment.machine.CurseData;

import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.item.ItemStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.*;
import net.minecraft.world.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.*;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.*;
import net.minecraft.server.level.*;
public final class BaphometEntity extends GreaterDemonEntity {
    private int mobSpawnTicks,pullCooldown;
    public BaphometEntity(EntityType<? extends BaphometEntity> type,Level world){super(type,world);xpReward=185;setPersistenceRequired();setDropChance(EquipmentSlot.MAINHAND,0);}
    public static AttributeSupplier.Builder attributes(){return BaphometRules.attributes(Monster.createMonsterAttributes());}
    @Override public DemonPledges.Patron patron(){return DemonPledges.Patron.BAPHOMET;}
    @Override protected void registerGoals(){
        goalSelector.addGoal(0,new FloatGoal(this));goalSelector.addGoal(1,new MeleeAttackGoal(this,.5,false));
        goalSelector.addGoal(2,new LookAtPlayerGoal(this,Player.class,5,1));goalSelector.addGoal(3,new RandomLookAroundGoal(this));
        goalSelector.addGoal(3,new RandomStrollGoal(this,.7*2/3));goalSelector.addGoal(5,new WaterAvoidingRandomStrollGoal(this,.8));goalSelector.addGoal(3,new LeapAtTargetGoal(this,.4F));
        targetSelector.addGoal(0,new HurtByTargetGoal(this).setAlertOthers());targetSelector.addGoal(1,new NearestAttackableTargetGoal<>(this,Player.class,false));
        targetSelector.addGoal(2,new NearestAttackableTargetGoal<>(this,LivingEntity.class,10,false,false,e->e instanceof Villager || e instanceof AbstractIllager || e instanceof Witch || e instanceof IronGolem));
    }
    @Override public SpawnGroupData finalizeSpawn(ServerLevelAccessor world,DifficultyInstance difficulty,MobSpawnType reason,SpawnGroupData data,CompoundTag tag){setItemSlot(EquipmentSlot.MAINHAND,new ItemStack(ModItems.CADUCEUS.get()));return super.finalizeSpawn(world,difficulty,reason,data,tag);}
    @Override protected InteractionResult mobInteract(Player player,InteractionHand hand){
        if(hand!=InteractionHand.MAIN_HAND)return super.mobInteract(player,hand);
        if(level().isClientSide)return InteractionResult.SUCCESS;
        if(!isAlive() || !player.isAlive() || player.isSpectator())return InteractionResult.PASS;
        CurseData data=PlayerCurses.read(player);
        String failure=BaphometRules.contractFailure(DemonPledges.get((ServerLevel)level()).has(player.getUUID(),patron()),player.experienceLevel,data);
        if(failure!=null){player.displayClientMessage(Component.translatable("baphomet.bewitchment."+failure),true);return InteractionResult.CONSUME;}
        var before = data.save();
        CurseData.Kind kind=BaphometRules.grant(data,player.getRandom());
        if (kind != null && LevelPayment.charge(player, BaphometRules.CONTRACT_LEVELS,
                () -> isAlive() && player.isAlive() && !player.isSpectator() && player.level() == level()
                        && DemonPledges.get((ServerLevel) level()).has(player.getUUID(), patron())
                        && PlayerCurses.read(player).save().equals(before))) {
            PlayerCurses.write(player,data);
            player.displayClientMessage(Component.translatable("baphomet.bewitchment.getcontract",Component.translatable(kind.id.replace(':','.'))),true);
            level().playSound(null,player.blockPosition(),SoundEvents.EVOKER_CAST_SPELL,SoundSource.PLAYERS,5,1);
        }
        return InteractionResult.CONSUME;
    }
    @Override public void aiStep(){
        super.aiStep();if(level().isClientSide || !isAlive() || !(getTarget() instanceof Player) || !getTarget().isAlive())return;
        Player target=(Player)getTarget();ServerLevel world=(ServerLevel)level();
        if(BaphometRules.pulse(tickCount,600)){
            world.sendParticles(ParticleTypes.FLAME,getX(),getY(),getZ(),100,getBbWidth(),getBbHeight()+1,getBbWidth(),.1);
            level().playSound(null,blockPosition(),SoundEvents.FIRECHARGE_USE,SoundSource.HOSTILE,5,1);
            for(MobEffect effect:new MobEffect[]{MobEffects.DAMAGE_BOOST,MobEffects.DAMAGE_RESISTANCE,MobEffects.MOVEMENT_SPEED})addEffect(new MobEffectInstance(effect,300,1));return;
        }
        BaphometRules.Summons summons=BaphometRules.summons(getHealth()/getMaxHealth(),mobSpawnTicks);mobSpawnTicks=summons.timer;
        if(summons.kind!=0)summonMinions(world,target,summons.kind);
        if(BaphometRules.pull(distanceToSqr(target),pullCooldown)){
            target.setDeltaMovement(target.getDeltaMovement().add((getX()-target.getX())/10,0,(getZ()-target.getZ())/10));
            target.hurtMarked=true;
            if(target instanceof ServerPlayer)((ServerPlayer)target).connection.send(new ClientboundSetEntityMotionPacket(target));
            pullCooldown=40;
        }else if(pullCooldown>0)pullCooldown--;
        if(BaphometRules.fireball(tickCount,distanceToSqr(target))){
            double spread=BafometyrRules.spread(distanceToSqr(target));
            SmallFireball ball=new SmallFireball(level(),this,target.getX()-getX()+random.nextGaussian()*spread,target.getY()+target.getBbHeight()/2-(getY()+getBbHeight()/2),target.getZ()-getZ()+random.nextGaussian()*spread);
            ball.setPos(getX(),getY()+getBbHeight()/2+.5,getZ());if(level().addFreshEntity(ball))level().levelEvent(null,1018,blockPosition(),0);
        }
    }
    private void summonMinions(ServerLevel world,Player target,int kind){
        int amount=1+random.nextInt(3);
        for(int i=0;i<amount;i++){
            Mob mob=kind==1?ModCreatures.FEUERWURM.get().create(world):ModCreatures.BAFOMETYR.get().create(world);
            if(mob==null)continue;
            mob.moveTo(getX()+random.nextGaussian()*.8,getY()+.5,getZ()+random.nextGaussian()*.8,0,0);
            if(!LoadedChunks.at(world, mob.blockPosition()) || !world.getWorldBorder().isWithinBounds(mob.blockPosition()))continue;
            mob.finalizeSpawn(world,world.getCurrentDifficultyAt(mob.blockPosition()),MobSpawnType.MOB_SUMMONED,null,null);
            mob.setTarget(target);mob.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,600,2));
            if(world.addFreshEntity(mob))world.sendParticles(ParticleTypes.FLAME,getX(),getY(),getZ(),16,mob.getBbWidth(),mob.getBbHeight()+1,mob.getBbWidth(),.1);
        }
        swing(InteractionHand.MAIN_HAND);
    }
    @Override public boolean doHurtTarget(Entity entity){if(!level().isClientSide && entity instanceof Player){((Player)entity).addEffect(new MobEffectInstance(MobEffects.BLINDNESS,40));heal(2);}return super.doHurtTarget(entity);}
    @Override public boolean causeFallDamage(float distance,float multiplier,DamageSource source){return false;}
    // The original resets its air supply every underwater tick.
    @Override public boolean canBreatheUnderwater(){return true;}
    @Override public boolean removeWhenFarAway(double distance){return false;}
    @Override protected ResourceLocation getDefaultLootTable(){return ResourceLocation.parse("bewitchment:entities/baphomet");}
    @Override protected SoundEvent getHurtSound(DamageSource source){return ModCreatures.BAFOMETYR_HURT.get();}
    @Override protected SoundEvent getDeathSound(){return ModCreatures.BAFOMETYR_DEATH.get();}
    @Override public void addAdditionalSaveData(CompoundTag tag){super.addAdditionalSaveData(tag);tag.putInt("mobSpawnTicks",mobSpawnTicks);tag.putInt("pullCooldown",pullCooldown);}
    @Override public void readAdditionalSaveData(CompoundTag tag){super.readAdditionalSaveData(tag);mobSpawnTicks=BaphometRules.timer(tag.getInt("mobSpawnTicks"),180);pullCooldown=BaphometRules.timer(tag.getInt("pullCooldown"),40);}
}



