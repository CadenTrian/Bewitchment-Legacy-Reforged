package com.bewitchment.machine;

import com.bewitchment.Bewitchment;

import net.minecraft.world.entity.animal.Chicken;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class ImpConjurationTrigger {
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void death(LivingDeathEvent event) {
        if (event.isCanceled()) return;
        var victim = event.getEntityLiving();
        if (victim instanceof Chicken)
            RitualConjuration.sacrifice(victim, RitualEffect.CONJURE_IMP);
    }

    private ImpConjurationTrigger() {}
}
