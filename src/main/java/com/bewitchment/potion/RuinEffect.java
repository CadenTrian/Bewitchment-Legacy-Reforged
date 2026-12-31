package com.bewitchment.potion;

import com.bewitchment.Bewitchment;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.TallGrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class RuinEffect extends TerrainBrewEffect {
    public RuinEffect() {
        super(MobEffectCategory.HARMFUL, 0x606060);
    }

    public static int duration(int amplifier) {
        return 200 * UtilityBrewEffect.level(amplifier);
    }

    @Override
    protected void affectLiving(LivingEntity target, int amplifier) {
        target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, duration(amplifier), 1));
        target.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, duration(amplifier), 1));
    }

    @Nullable
    public static BlockState replacement(BlockState state) {
        if (state.hasBlockEntity()) return null;
        Block block = state.getBlock();
        if (block == Blocks.STONE
                || block == Blocks.GRANITE
                || block == Blocks.POLISHED_GRANITE
                || block == Blocks.DIORITE
                || block == Blocks.POLISHED_DIORITE
                || block == Blocks.ANDESITE
                || block == Blocks.POLISHED_ANDESITE) return Blocks.COBBLESTONE.defaultBlockState();
        if (block == Blocks.COBBLESTONE) return Blocks.GRAVEL.defaultBlockState();
        if (block == Blocks.GRAVEL
                || block == Blocks.DIRT
                || block == Blocks.COARSE_DIRT
                || block == Blocks.PODZOL
                || block == Blocks.GRASS_BLOCK) return Blocks.SAND.defaultBlockState();
        if (block instanceof FlowerBlock
                || block instanceof TallGrassBlock
                || block instanceof CropBlock) return Blocks.DEAD_BUSH.defaultBlockState();
        return null;
    }

    private static RuinWork work(ServerLevel world) {
        return SampledTerrainWork.get(world, RuinWork.ID, RuinWork::new);
    }

    @Override
    public int terrain(ServerLevel world, BlockPos center, @Nullable Entity owner, int amplifier) {
        return BrewTerrain.enqueue(world, center, owner, amplifier, RuinEffect::work);
    }

    @SubscribeEvent
    public static void tick(TickEvent.LevelTickEvent event) {
        BrewTerrain.tick(
                event,
                RuinEffect::work,
                (world, actor, pos, selected) -> {
                    if (!selected || !BrewTerrain.editable(world, actor, pos)) return;
                    BlockState before = world.getBlockState(pos);
                    BrewTerrain.replace(world, actor, pos, before, replacement(before));
                });
    }
}
