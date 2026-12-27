package com.bewitchment.potion;

import com.bewitchment.Bewitchment;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class CitrinitasEffect extends TerrainBrewEffect {
    public CitrinitasEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xffff00);
    }

    @Override
    protected void affectLiving(LivingEntity target, int amplifier) {
        if (target instanceof Sheep) ((Sheep) target).setColor(DyeColor.YELLOW);
        else if (target instanceof Wolf) ((Wolf) target).setCollarColor(DyeColor.YELLOW);
        for (ItemStack stack : target.getArmorSlots()) CitrinitasRules.colorArmor(stack);
    }

    private static CitrinitasWork work(ServerLevel world) {
        return SampledTerrainWork.get(world, CitrinitasWork.ID, CitrinitasWork::new);
    }

    @Override
    public int terrain(ServerLevel world, BlockPos center, @Nullable Entity owner, int amplifier) {
        return BrewTerrain.enqueue(world, center, owner, amplifier, CitrinitasEffect::work);
    }

    @SubscribeEvent
    public static void tick(TickEvent.WorldTickEvent event) {
        BrewTerrain.tick(
                event,
                CitrinitasEffect::work,
                (world, actor, pos, selected) -> {
                    if (!selected || !BrewTerrain.editable(world, actor, pos)) return;
                    BlockState before = world.getBlockState(pos);
                    BrewTerrain.replace(
                            world,
                            actor,
                            pos,
                            before,
                            CitrinitasRules.replacement(before, ForgeRegistries.BLOCKS::getValue));
                });
    }
}
