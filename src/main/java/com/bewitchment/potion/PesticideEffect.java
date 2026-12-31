package com.bewitchment.potion;

import com.bewitchment.world.LoadedChunks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

public final class PesticideEffect extends TerrainBrewEffect {
    public PesticideEffect() {
        super(MobEffectCategory.HARMFUL, 0x007f00);
    }

    public static boolean eligible(BlockState state) {
        return state.getBlock() instanceof WebBlock && !state.hasBlockEntity();
    }

    public static boolean susceptible(MobType type) {
        return type == MobType.ARTHROPOD;
    }

    public static float damage(int amplifier) {
        return 8F * UtilityBrewEffect.level(amplifier);
    }

    @Override
    protected void affectLiving(LivingEntity target, int amplifier) {
        if (susceptible(target.getMobType())) target.hurt(DamageSource.MAGIC, damage(amplifier));
    }

    @Override
    public int terrain(ServerLevel world, BlockPos center, @Nullable Entity owner, int amplifier) {
        Player actor = BrewTerrain.actor(world, owner);
        if (!BrewTerrain.allowed(world, actor)) return 0;
        return BrewTerrain.clear(
                world,
                center,
                amplifier,
                new BrewTerrain.Terrain() {
                    public boolean loaded(BlockPos pos) {
                        return LoadedChunks.at(world, pos);
                    }

                    public boolean insideBorder(BlockPos pos) {
                        return world.getWorldBorder().isWithinBounds(pos);
                    }

                    public boolean eligible(BlockPos pos) {
                        return PesticideEffect.eligible(world.getBlockState(pos));
                    }

                    public boolean mayEdit(BlockPos pos) {
                        return BrewTerrain.editable(world, actor, pos);
                    }

                    public boolean clear(BlockPos pos) {
                        BlockState before = world.getBlockState(pos);
                        return eligible(pos)
                                && BrewTerrain.replace(
                                        world, actor, pos, before, Blocks.AIR.defaultBlockState());
                    }
                });
    }
}
