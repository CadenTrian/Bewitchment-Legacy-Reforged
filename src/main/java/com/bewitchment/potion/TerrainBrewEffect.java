package com.bewitchment.potion;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.InstantenousMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrownPotion;

import javax.annotation.Nullable;

public abstract class TerrainBrewEffect extends InstantenousMobEffect {
    protected TerrainBrewEffect(MobEffectCategory type, int color) {
        super(type, color);
    }

    public abstract int terrain(
            ServerLevel world, BlockPos center, @Nullable Entity owner, int amplifier);

    protected abstract void affectLiving(LivingEntity target, int amplifier);

    @Override
    public void applyEffectTick(LivingEntity target, int amplifier) {
        applyInstantenousEffect(null, null, target, amplifier, 1);
    }

    @Override
    public void applyInstantenousEffect(
            @Nullable Entity source,
            @Nullable Entity owner,
            LivingEntity target,
            int amplifier,
            double intensity) {
        if (!(target.level() instanceof ServerLevel)) return;
        ServerLevel world = (ServerLevel) target.level();
        if (source instanceof AreaEffectCloud) {
            String key = "bewitchment:terrain_" + ForgeRegistries.MOB_EFFECTS.getKey(this);
            if (BrewTerrain.cloudPulse(source.getPersistentData(), key, world.getGameTime()))
                terrain(world, source.blockPosition(), owner, amplifier);
        } else if (!(source instanceof ThrownPotion))
            terrain(world, target.blockPosition(), owner, amplifier);
        // Thrown potions already perform one terrain pass at their impact position.
        if (target.isAlive()) affectLiving(target, amplifier);
    }
}
