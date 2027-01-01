package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.registry.ModClothing;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.effect.*;


import net.minecraft.tags.BiomeTags;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class WitchArmorEffects {
    @SubscribeEvent public static void damage(LivingDamageEvent event) {
        if (!event.getEntity().level().isClientSide && event.getEntity() instanceof Player
                && event.getSource().is(DamageTypes.INDIRECT_MAGIC) && ModClothing.hasSet(event.getEntity(), "alchemist"))
            event.setAmount(event.getAmount() * 0.5F);
    }
    @SubscribeEvent public static void tick(TickEvent.PlayerTickEvent event) {
        Player player = event.player;
        if (event.phase != TickEvent.Phase.END || player.level().isClientSide || player.level().getGameTime() % 40 != 0) return;
        if (ModClothing.hasSet(player, "alchemist")) {
            player.removeEffect(MobEffects.WITHER); player.removeEffect(MobEffects.POISON);
        }
        if (ModClothing.hasSet(player, "green_witch") && player.level().isDay()
                && player.level().getBlockState(player.blockPosition().below()).is(Blocks.GRASS_BLOCK)) {
            if (player.level().getBiome(player.blockPosition()).is(BiomeTags.IS_FOREST))
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 80));
        }
    }
    private WitchArmorEffects() {}
}

