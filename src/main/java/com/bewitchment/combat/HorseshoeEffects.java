package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.item.GrimoireMagiaItem;
import com.bewitchment.registry.ModItems;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import top.theillusivec4.curios.api.CuriosApi;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class HorseshoeEffects {
    // The 1.16.5 accessory order spends Nazar's payment before Horseshoe's.
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void hurt(LivingHurtEvent event) {
        if (event.isCanceled()
                || event.getEntityLiving().level.isClientSide
                || !(event.getEntityLiving() instanceof Player player)
                || !Float.isFinite(event.getAmount())
                || event.getAmount() <= 0
                || !(event.getSource().getEntity() instanceof LivingEntity attacker)
                || !attacker.getType().is(MaterialEffects.COLD_IRON_WEAK)) return;
        if (CuriosApi.getCuriosHelper().findFirstCurio(player, ModItems.HORSESHOE.get()).isPresent()
                && GrimoireMagiaItem.drain(player, 20)) event.setAmount(event.getAmount() * .9F);
    }

    private HorseshoeEffects() {}
}
