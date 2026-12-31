package com.bewitchment.potion;

import com.bewitchment.Bewitchment;
import com.bewitchment.registry.ModEntityTags;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.util.ObfuscationReflectionHelper;

import java.lang.reflect.Method;
import java.util.UUID;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class MendingEffect extends TerrainBrewEffect {
    private static final class Conversion {
        static final Method START =
                ObfuscationReflectionHelper.findMethod(
                        ZombieVillager.class, "m_34383_", UUID.class, int.class);
    }

    public MendingEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xffff00);
    }

    public static void validateConversionHook() {
        if (Conversion.START.getReturnType() != void.class)
            throw new IllegalStateException("Unexpected zombie conversion method");
    }

    public static boolean heals(MobType type, boolean demon, boolean spirit) {
        return type != MobType.UNDEAD && !demon && !spirit;
    }

    public static float healing(int amplifier) {
        return 6F * UtilityBrewEffect.level(amplifier);
    }

    @Nullable
    public static UUID existingCurer(CompoundTag saved) {
        return saved.hasUUID("ConversionPlayer") ? saved.getUUID("ConversionPlayer") : null;
    }

    @Override
    protected void affectLiving(LivingEntity target, int amplifier) {
        if (target instanceof ZombieVillager) {
            // Let vanilla tick complete the conversion, preserving its Forge conversion events.
            UUID starter = existingCurer(target.saveWithoutId(new CompoundTag()));
            try {
                Conversion.START.invoke(target, starter, 0);
            } catch (ReflectiveOperationException exception) {
                throw new IllegalStateException("Cannot start Mending conversion", exception);
            }
        }
        if (heals(
                target.getMobType(),
                target.getType().is(ModEntityTags.DEMONS),
                target.getType().is(ModEntityTags.SPIRITS))) target.heal(healing(amplifier));
    }

    public static boolean eligible(BlockState state) {
        Block b = state.getBlock();
        return !state.hasBlockEntity()
                && (b == Blocks.DIRT
                        || b == Blocks.COARSE_DIRT
                        || b == Blocks.PODZOL
                        || b == Blocks.MYCELIUM);
    }

    public static boolean canRestore(BlockState state, boolean opaqueAbove) {
        return eligible(state) && !opaqueAbove;
    }

    private static MendingWork work(ServerLevel world) {
        return SampledTerrainWork.get(world, MendingWork.ID, MendingWork::new);
    }

    @Override
    public int terrain(ServerLevel world, BlockPos center, @Nullable Entity owner, int amplifier) {
        return BrewTerrain.enqueue(world, center, owner, amplifier, MendingEffect::work);
    }

    @SubscribeEvent
    public static void tick(TickEvent.LevelTickEvent event) {
        BrewTerrain.tick(
                event,
                MendingEffect::work,
                (world, actor, pos, selected) -> {
                    if (!selected || !BrewTerrain.editable(world, actor, pos)) return;
                    BlockState before = world.getBlockState(pos);
                    if (!eligible(before)) return;
                    BlockPos above = pos.above();
                    BrewTerrain.replace(
                            world,
                            actor,
                            pos,
                            before,
                            Blocks.GRASS_BLOCK.defaultBlockState(),
                            () -> !world.getBlockState(above).isSolidRender(world, above));
                });
    }
}
