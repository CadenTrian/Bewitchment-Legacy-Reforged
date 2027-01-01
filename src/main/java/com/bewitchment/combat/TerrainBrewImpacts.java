package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.potion.TerrainBrewEffect;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class TerrainBrewImpacts {
    public static BlockPos center(HitResult hit) {
        if (hit instanceof BlockHitResult && hit.getType() == HitResult.Type.BLOCK)
            return ((BlockHitResult) hit).getBlockPos();
        if (hit instanceof EntityHitResult)
            return ((EntityHitResult) hit).getEntity().blockPosition();
        return null;
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void impact(ProjectileImpactEvent event) {
        if (event.isCanceled()
                || !(event.getEntity() instanceof ThrownPotion)
                || !(event.getEntity().level() instanceof ServerLevel)) return;
        BlockPos pos = center(event.getRayTraceResult());
        if (pos == null) return;
        ThrownPotion potion = (ThrownPotion) event.getEntity();
        for (MobEffectInstance effect : PotionUtils.getMobEffects(potion.getItem()))
            if (effect.getEffect() instanceof TerrainBrewEffect)
                ((TerrainBrewEffect) effect.getEffect())
                        .terrain(
                                (ServerLevel) potion.level(),
                                pos,
                                potion.getOwner(),
                                effect.getAmplifier());
    }

    private TerrainBrewImpacts() {}
}
