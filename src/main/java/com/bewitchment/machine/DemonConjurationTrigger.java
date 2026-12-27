package com.bewitchment.machine;

import com.bewitchment.Bewitchment;

import net.minecraft.world.entity.monster.SpellcasterIllager;
import net.minecraft.world.entity.monster.Vindicator;
import net.minecraft.world.entity.monster.Witch;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class DemonConjurationTrigger {
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void death(LivingDeathEvent event) {
        if (event.isCanceled()) return;
        var victim = event.getEntityLiving();
        if (victim instanceof Villager
                || victim instanceof Witch
                || victim instanceof SpellcasterIllager
                || victim instanceof Vindicator
                || victim instanceof Player)
            RitualConjuration.sacrifice(victim, RitualEffect.CONJURE_DEMON);
    }

    private DemonConjurationTrigger() {}
}
