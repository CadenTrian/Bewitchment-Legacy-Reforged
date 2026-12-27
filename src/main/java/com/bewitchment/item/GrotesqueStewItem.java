package com.bewitchment.item;

import com.bewitchment.registry.ModItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.level.Level;

/** Legacy food behavior with a server-side greater-demon pledge hook. */
public final class GrotesqueStewItem extends Item {
    public GrotesqueStewItem() {
        super(new Properties().tab(ModItems.TAB).craftRemainder(Items.BOWL).food(new net.minecraft.world.food.FoodProperties.Builder()
                .nutrition(8).saturationMod(1.25F).alwaysEat()
                .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 750, 3), 1)
                .effect(() -> new MobEffectInstance(MobEffects.WEAKNESS, 750, 3), 1)
                .effect(() -> new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 750, 3), 1)
                .effect(() -> new MobEffectInstance(MobEffects.HUNGER, 750, 3), 1)
                .effect(() -> new MobEffectInstance(MobEffects.POISON, 750, 3), 1).build()));
    }
    @Override public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity entity) {
        ItemStack result = super.finishUsingItem(stack, world, entity);
        if (!world.isClientSide && entity instanceof Player) com.bewitchment.combat.PledgeEffects.eat((Player)entity);
        if (entity instanceof Player && ((Player)entity).isCreative()) return result;
        if (result.isEmpty()) return new ItemStack(Items.BOWL);
        if (!world.isClientSide && entity instanceof Player) {
            Player player = (Player)entity;
            ItemStack bowl = new ItemStack(Items.BOWL);
            if (!player.getInventory().add(bowl)) player.drop(bowl, false);
        }
        return result;
    }
}

