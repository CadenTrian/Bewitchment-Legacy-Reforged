package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.potion.DefensiveBrewEffects;
import com.bewitchment.registry.ModEffects;

import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class DefensiveBrewEvents {
    // Magic Weakness runs at HIGH; resistance divides the resulting damage at NORMAL.
    @SubscribeEvent
    public static void reduce(LivingDamageEvent event) {
        LivingEntity target = event.getEntityLiving();
        if (event.isCanceled()
                || target.level.isClientSide
                || !Float.isFinite(event.getAmount())
                || event.getAmount() <= 0) return;
        MobEffectInstance effect =
                target.getEffect(
                        event.getSource().isMagic()
                                ? ModEffects.MAGIC_RESISTANCE.get()
                                : ModEffects.GRACE.get());
        if (effect != null
                && (event.getSource().isMagic() || event.getSource() == DamageSource.FALL))
            event.setAmount(DefensiveBrewEffects.reduced(event.getAmount(), effect.getAmplifier()));
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void shell(LivingDamageEvent event) {
        LivingEntity target = event.getEntityLiving();
        if (event.isCanceled() || target.level.isClientSide) return;
        MobEffectInstance effect = target.getEffect(ModEffects.SHELL_ARMOR.get());
        if (effect != null
                && DefensiveBrewEffects.reflect(
                        event.getAmount(),
                        event.getSource().getEntity() instanceof LivingEntity,
                        event.getSource().getEntity() == target,
                        "thorns".equals(event.getSource().getMsgId())))
            event.getSource()
                    .getEntity()
                    .hurt(
                            DamageSource.thorns(target),
                            DefensiveBrewEffects.reflected(effect.getAmplifier()));
    }

    @SubscribeEvent
    public static void jump(LivingEvent.LivingJumpEvent event) {
        LivingEntity target = event.getEntityLiving();
        if (target.level.isClientSide) return;
        MobEffectInstance effect = target.getEffect(ModEffects.SINKING.get());
        if (effect != null
                && DefensiveBrewEffects.sink(
                        effect.getAmplifier(), target.getRandom().nextInt(3))) {
            Vec3 motion = target.getDeltaMovement();
            target.setDeltaMovement(motion.x, 0, motion.z);
            target.hasImpulse = true;
            if (target instanceof ServerPlayer)
                ((ServerPlayer) target)
                        .connection.send(new ClientboundSetEntityMotionPacket(target));
        }
    }

    private DefensiveBrewEvents() {}
}
