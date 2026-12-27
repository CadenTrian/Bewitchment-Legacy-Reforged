package com.bewitchment.potion;

import com.bewitchment.Bewitchment;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class DesertificationEffect extends TerrainBrewEffect {
    public DesertificationEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xffc400);
    }

    @Override
    protected void affectLiving(LivingEntity target, int amplifier) {
        if (DesertificationRules.susceptible(target.getClass()))
            target.hurt(DamageSource.MAGIC, DesertificationRules.damage(amplifier));
    }

    private static DesertificationWork work(ServerLevel world) {
        return SampledTerrainWork.get(world, DesertificationWork.ID, DesertificationWork::new);
    }

    @Override
    public int terrain(ServerLevel world, BlockPos center, @Nullable Entity owner, int amplifier) {
        return BrewTerrain.enqueue(world, center, owner, amplifier, DesertificationEffect::work);
    }

    @SubscribeEvent
    public static void tick(TickEvent.WorldTickEvent event) {
        BrewTerrain.tick(
                event,
                DesertificationEffect::work,
                (world, actor, pos, selected) -> {
                    if (!BrewTerrain.editable(world, actor, pos)) return;
                    BlockState before = world.getBlockState(pos);
                    BrewTerrain.replace(
                            world,
                            actor,
                            pos,
                            before,
                            DesertificationRules.replacement(before, selected));
                });
    }
}
