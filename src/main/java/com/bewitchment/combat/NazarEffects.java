package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.item.GrimoireMagiaItem;
import com.bewitchment.registry.ModItems;

import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import top.theillusivec4.curios.api.CuriosApi;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class NazarEffects {
    // Spend only after Hellish (NORMAL), before Horseshoe (LOWEST).
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void hurt(LivingHurtEvent event) {
        if (event.isCanceled()
                || event.getEntityLiving().level.isClientSide
                || !(event.getEntityLiving() instanceof Player player)
                || !Float.isFinite(event.getAmount())
                || event.getAmount() <= 0
                || !event.getSource().isMagic()) return;
        if (CuriosApi.getCuriosHelper().findFirstCurio(player, ModItems.NAZAR.get()).isPresent()
                && GrimoireMagiaItem.drain(player, 20)) event.setAmount(event.getAmount() * .9F);
    }

    private NazarEffects() {}
}
