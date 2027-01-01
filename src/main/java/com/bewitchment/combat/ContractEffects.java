package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.machine.CurseData.Kind;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.effect.*;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.fml.common.Mod;

/** Event-driven positive contract benefits; contract task items are a separate port. */
@Mod.EventBusSubscriber(modid=Bewitchment.MOD_ID)
public final class ContractEffects {
    public static float berserker(float amount,float health,float maximum){
        if(!validDamage(amount) || !Float.isFinite(health) || !Float.isFinite(maximum) || health<=0 || maximum<=0)return amount;
        return (float)Math.min(Float.MAX_VALUE,(double)amount/Math.min(1D,(double)health/maximum));
    }
    public static boolean salamandrineSource(DamageSource source) {
        return source != null && (source.is(DamageTypes.IN_FIRE)
                || source.is(DamageTypes.ON_FIRE) || source.is(DamageTypes.LAVA));
    }
    public static float salamandrine(float amount,DamageSource source){return validDamage(amount) && salamandrineSource(source)?amount/3:amount;}
    public static MobEffectInstance regeneration(){return new MobEffectInstance(MobEffects.REGENERATION,20,9);}
    public static MobEffectInstance cropStrength(){return new MobEffectInstance(MobEffects.DAMAGE_BOOST,1200,2);}
    public static final float DEVOURING_HEAL=3;
    private static boolean active(Player player,Kind kind){return !player.level().isClientSide && player.isAlive() && !player.isSpectator() && PlayerCurses.read(player).remaining(kind)>0;}
    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void hurt(LivingHurtEvent event){
        if(event.isCanceled() || event.getEntity().level().isClientSide || !validDamage(event.getAmount()))return;
        float amount=event.getAmount();
        if(event.getSource().getEntity() instanceof Player){Player attacker=(Player)event.getSource().getEntity();if(active(attacker,Kind.BERSERKER))amount=berserker(amount,attacker.getHealth(),attacker.getMaxHealth());}
        if(event.getEntity() instanceof Player && active((Player)event.getEntity(),Kind.SALAMANDRINE_TOLERANCE))amount=salamandrine(amount,event.getSource());
        event.setAmount(amount);
    }
    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void kill(LivingDeathEvent event){
        if(event.isCanceled() || event.getEntity().level().isClientSide || !(event.getEntity() instanceof Animal) || !(event.getSource().getEntity() instanceof Player))return;
        Player player=(Player)event.getSource().getEntity();if(active(player,Kind.DEVOURING_RAGE)){player.heal(DEVOURING_HEAL);player.addEffect(regeneration());}
    }
    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void harvest(BlockEvent.BreakEvent event){
        if(event.isCanceled() || !(event.getState().getBlock() instanceof CropBlock))return;
        Player player=event.getPlayer();if(player!=null && active(player,Kind.DESICCATION))player.addEffect(cropStrength());
    }
    private static boolean validDamage(float amount){return Float.isFinite(amount)&&amount>0;}
    private ContractEffects(){}
}

