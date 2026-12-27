package com.bewitchment.potion;

import com.bewitchment.Bewitchment;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.PolarBear;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class IceworldEffect extends TerrainBrewEffect {
    public IceworldEffect() {
        super(MobEffectCategory.HARMFUL, 0x10dcdc);
    }

    @Override
    protected void affectLiving(LivingEntity target, int amplifier) {
        for (MobEffectInstance effect : IceworldRules.effects(target instanceof PolarBear))
            target.addEffect(effect);
        target.clearFire();
    }

    private static IceworldWork work(ServerLevel world) {
        return SampledTerrainWork.get(world, IceworldWork.ID, IceworldWork::new);
    }

    @Override
    public int terrain(ServerLevel world, BlockPos center, @Nullable Entity owner, int amplifier) {
        return BrewTerrain.enqueue(world, center, owner, amplifier, IceworldEffect::work);
    }

    @SubscribeEvent
    public static void tick(TickEvent.WorldTickEvent event) {
        BrewTerrain.tick(
                event,
                IceworldEffect::work,
                (world, actor, pos, selected) -> {
                    if (!BrewTerrain.editable(world, actor, pos)) return;
                    BlockState before = world.getBlockState(pos),
                            after =
                                    IceworldRules.replacement(
                                            before,
                                            selected,
                                            before.is(BlockTags.LOGS),
                                            ForgeRegistries.BLOCKS::getValue);
                    if (after != null
                            && !after.equals(before)
                            && !BrewTerrain.replace(world, actor, pos, before, after)) return;
                    if (world.random.nextInt(5) != 0 || !BrewTerrain.editable(world, actor, pos))
                        return;
                    BlockPos above = pos.above();
                    if (!BrewTerrain.editable(world, actor, above)) return;
                    BlockState top = world.getBlockState(above);
                    if (!top.isAir()
                            || !world.getBlockState(pos).isCollisionShapeFullBlock(world, pos))
                        return;
                    BrewTerrain.replace(
                            world,
                            actor,
                            above,
                            top,
                            Blocks.SNOW.defaultBlockState(),
                            () ->
                                    BrewTerrain.editable(world, actor, pos)
                                            && world.getBlockState(pos)
                                                    .isCollisionShapeFullBlock(world, pos));
                });
    }
}
