package com.bewitchment.entity;



import com.bewitchment.registry.ModClothing;
import com.bewitchment.trade.DemonMerchantState;


















import java.util.EnumSet;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.*;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.*;
import net.minecraft.world.item.trading.*;
import net.minecraft.nbt.*;
import net.minecraft.network.syncher.*;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.effect.*;
import net.minecraft.world.*;
import net.minecraft.world.level.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.*;
import net.minecraft.sounds.*;
import net.minecraft.world.damagesource.DamageSource;

public class DemonEntity extends Monster implements Merchant {
    private static final EntityDataAccessor<Integer> SKIN=SynchedEntityData.defineId(DemonEntity.class,EntityDataSerializers.INT);
    private DemonMerchantState trades;
    private Player buyer;
    private AbstractContainerMenu tradingMenu;
    private MerchantOffers clientOffers=new MerchantOffers();
    private boolean opening,invalidTrades,generationBlocked;
    private int attackTimer;
    public DemonEntity(EntityType<? extends DemonEntity> type,Level world){
        super(type,world);xpReward=75;setPersistenceRequired();
        setPathfindingMalus(BlockPathTypes.WATER,-1);setPathfindingMalus(BlockPathTypes.LAVA,8);
        setPathfindingMalus(BlockPathTypes.DANGER_FIRE,0);setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE,0);
        trades=DemonMerchantState.random(random);
    }
    public static AttributeSupplier.Builder attributes(){return DemonRules.attributes(Monster.createMonsterAttributes());}
    @Override protected void defineSynchedData(){super.defineSynchedData();entityData.define(SKIN,0);}
    public int skin(){return DemonRules.skin(entityData.get(SKIN));}
    public int attackTimer(){return attackTimer;}
    @Override public SpawnGroupData finalizeSpawn(ServerLevelAccessor world,DifficultyInstance difficulty,MobSpawnType reason,SpawnGroupData data,CompoundTag tag){
        entityData.set(SKIN,random.nextInt(4));
        MutableComponent name=Component.empty();
        if(random.nextInt(3)==0)name.append(Component.translatable("entity.bewitchment.prefix."+random.nextInt(102))).append(" ");
        name.append(Component.translatable("entity.bewitchment.given_name."+random.nextInt(518)));setCustomName(name);
        return super.finalizeSpawn(world,difficulty,reason,data,tag);
    }
    private boolean prey(LivingEntity target){return buyer==null && target!=this && target.isAlive() && !(target instanceof Player && ((Player)target).isCreative()) && !target.isSpectator()
        && DemonRules.prey(target.fireImmune(),com.bewitchment.combat.AccessoryEffects.wearing(target,com.bewitchment.item.LegacyAccessoryItem.Kind.HELLISH),ModClothing.hasSet(target,"besmirched"),random.nextInt(4));}
    @Override protected void registerGoals(){
        goalSelector.addGoal(0,new FloatGoal(this));
        goalSelector.addGoal(0,new Goal(){ {setFlags(EnumSet.of(Flag.MOVE,Flag.LOOK));} @Override public boolean canUse(){return buyer!=null;} @Override public void tick(){getNavigation().stop();if(buyer!=null)getLookControl().setLookAt(buyer,10,40);} });
        goalSelector.addGoal(1,new MeleeAttackGoal(this,.5,false));goalSelector.addGoal(2,new LookAtPlayerGoal(this,Player.class,5,1));
        goalSelector.addGoal(3,new RandomLookAroundGoal(this));goalSelector.addGoal(3,new RandomStrollGoal(this,.8*2/3));
        targetSelector.addGoal(0,new HurtByTargetGoal(this).setAlertOthers());targetSelector.addGoal(1,new NearestAttackableTargetGoal<>(this,LivingEntity.class,10,false,false,this::prey));
    }
    private boolean validCustomer(){return buyer!=null && DemonRules.customer(isAlive() && !isRemoved(),buyer.isAlive(),buyer.isSpectator(),buyer.level()==level(),isInWater(),onGround(),hurtMarked,getTarget()!=null,distanceToSqr(buyer))
        && (!(buyer instanceof ServerPlayer) || !((ServerPlayer)buyer).hasDisconnected()) && (opening || buyer.containerMenu==tradingMenu);}
    private void closeTrade(){Player old=buyer;AbstractContainerMenu menu=tradingMenu;buyer=null;tradingMenu=null;opening=false;if(old!=null && menu!=null && old.containerMenu==menu)old.closeContainer();}
    @Override protected InteractionResult mobInteract(Player player,InteractionHand hand){
        if(player.getItemInHand(hand).getItem()==Items.NAME_TAG || player.getItemInHand(hand).getItem()==Items.LEAD)return super.mobInteract(player,hand);
        if(invalidTrades || buyer!=null || player.isShiftKeyDown() || !DemonRules.customer(isAlive(),player.isAlive(),player.isSpectator(),player.level()==level(),isInWater(),onGround(),hurtMarked,getTarget()!=null,distanceToSqr(player)))return InteractionResult.PASS;
        if(!level().isClientSide){
            buyer=player;opening=true;getNavigation().stop();
            try{trades.open(random,ModClothing.hasSet(player,"besmirched"));openTradingScreen(player,getDisplayName(),trades.level());tradingMenu=player.containerMenu;if(hand==InteractionHand.MAIN_HAND)player.awardStat(net.minecraft.stats.Stats.TALKED_TO_VILLAGER);}
            catch(IllegalArgumentException ex){closeTrade();return InteractionResult.PASS;}
            finally{opening=false;}
            if(tradingMenu==player.inventoryMenu)closeTrade();
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }
    @Override public void setTradingPlayer(Player player){buyer=player;if(player==null){tradingMenu=null;opening=false;}}
    @Override public Player getTradingPlayer(){return level().isClientSide?buyer:validCustomer()?buyer:null;}
    @Override public MerchantOffers getOffers(){
        if(level().isClientSide)return clientOffers;
        MerchantOffers offers=new MerchantOffers();if(!invalidTrades)offers.addAll(trades.offers());return offers;
    }
    @Override public void overrideOffers(MerchantOffers offers){if(level().isClientSide)clientOffers=offers==null?new MerchantOffers():offers;}
    @Override public void notifyTrade(MerchantOffer offer){
        if(level().isClientSide || !validCustomer() || invalidTrades)return;
        DemonMerchantState.TradeResult result=trades.completeTrade(offer,buyer.getUUID(),random);
        if(result.accepted && result.xp>0)level().addFreshEntity(new ExperienceOrb(level(),getX()+.5,getY(),getZ(),result.xp));
    }
    @Override public void notifyTradeUpdated(ItemStack stack){}
    @Override public boolean isClientSide(){return level().isClientSide;}
    @Override public int getVillagerXp(){return 0;}
    @Override public void overrideXp(int xp){}
    @Override public boolean showProgressBar(){return false;}
    @Override public boolean canRestock(){return true;}
    @Override public SoundEvent getNotifyTradeSound(){return SoundEvents.VILLAGER_YES;}
    @Override public void setTarget(LivingEntity target){if(target!=null && buyer!=null)closeTrade();super.setTarget(target);}
    @Override public boolean hurt(DamageSource source,float amount){boolean hit=super.hurt(source,amount);if(hit && !level().isClientSide)closeTrade();return hit;}
    @Override public void die(DamageSource source){closeTrade();super.die(source);}
    @Override public void remove(RemovalReason reason){closeTrade();super.remove(reason);}
    @Override public boolean doHurtTarget(Entity target){
        boolean hit=super.doHurtTarget(target);
        if(hit && !level().isClientSide){attackTimer=10;level().broadcastEntityEvent(this,(byte)4);
            if(target instanceof LivingEntity){((LivingEntity)target).addEffect(new MobEffectInstance(MobEffects.CONFUSION,200,1,false,false));target.setSecondsOnFire(25);target.setDeltaMovement(target.getDeltaMovement().add(0,.6,0));
                if(target instanceof ServerPlayer)((ServerPlayer)target).connection.send(new ClientboundSetEntityMotionPacket(target));}}
        return hit;
    }
    @Override public void handleEntityEvent(byte id){if(id==4)attackTimer=10;else super.handleEntityEvent(id);}
    @Override public boolean canBeAffected(MobEffectInstance effect){return effect.getEffect()!=MobEffects.POISON && effect.getEffect()!=MobEffects.WITHER && super.canBeAffected(effect);}
    @Override public boolean causeFallDamage(float distance,float multiplier,DamageSource source){return false;}
    @Override public boolean canBreatheUnderwater(){return true;}
    @Override public boolean removeWhenFarAway(double distance){return false;}
    @Override protected ResourceLocation getDefaultLootTable(){return ResourceLocation.fromNamespaceAndPath("bewitchment","entities/demon"+skin());}
    @Override public void aiStep(){
        if(!level().isClientSide && buyer!=null && !validCustomer())closeTrade();
        super.aiStep();if(attackTimer>0)attackTimer--;if(level().isClientSide)return;
        if(tickCount%20==0 && isInLava())heal(6);
        if(isAlive() && !invalidTrades && !generationBlocked){Player last=trades.lastBuyer()==null?null:level().getServer().getPlayerList().getPlayer(trades.lastBuyer());
            try{if(trades.tick(buyer!=null,last!=null && ModClothing.hasSet(last,"besmirched"),random))addEffect(new MobEffectInstance(MobEffects.REGENERATION,200,0));}catch(IllegalArgumentException ex){generationBlocked=true;org.apache.logging.log4j.LogManager.getLogger().warn("Demon trade progression paused: {}",ex.getMessage());}}
        LivingEntity target=getTarget();
        if(isAlive() && buyer==null && target!=null && target.isAlive() && DemonRules.fires(tickCount,distanceToSqr(target))){
            double spread=DemonRules.spread(distanceToSqr(target));SmallFireball ball=new SmallFireball(level(),this,target.getX()-getX()+random.nextGaussian()*spread,target.getY()+target.getBbHeight()/2-(getY()+getBbHeight()/2),target.getZ()-getZ()+random.nextGaussian()*spread);
            ball.setPos(getX(),getY()+getBbHeight()/2+.5,getZ());swing(InteractionHand.MAIN_HAND);if(level().addFreshEntity(ball))level().levelEvent(null,1018,blockPosition(),0);
        }
    }
    @Override public void addAdditionalSaveData(CompoundTag tag){super.addAdditionalSaveData(tag);tag.putInt("skin",skin());if(!invalidTrades)tag.put("demonTrades",trades.save());tag.putBoolean("invalidTrades",invalidTrades);}
    @Override public void readAdditionalSaveData(CompoundTag tag){
        super.readAdditionalSaveData(tag);entityData.set(SKIN,DemonRules.skin(tag.getInt("skin")));invalidTrades=tag.getBoolean("invalidTrades");buyer=null;tradingMenu=null;
        if(tag.contains("demonTrades")){try{trades=DemonMerchantState.load(tag.getCompound("demonTrades"));}catch(IllegalArgumentException ex){invalidTrades=true;org.apache.logging.log4j.LogManager.getLogger().warn("Disabled malformed demon merchant state for {}",getUUID());}}
    }
    @Override protected SoundEvent getAmbientSound(){return SoundEvents.BLAZE_AMBIENT;}
    @Override protected SoundEvent getHurtSound(DamageSource source){return SoundEvents.ENDER_DRAGON_GROWL;}
    @Override protected SoundEvent getDeathSound(){return SoundEvents.BLAZE_DEATH;}
}


