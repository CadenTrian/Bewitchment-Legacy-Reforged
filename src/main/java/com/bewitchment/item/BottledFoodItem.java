package com.bewitchment.item;

import com.bewitchment.registry.ModItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;

public final class BottledFoodItem extends Item {
    private final boolean tea;
    public BottledFoodItem(boolean tea) {
        super(new Properties().tab(ModItems.TAB).food(new net.minecraft.world.food.FoodProperties.Builder().nutrition(tea ? 6 : 5)
                .saturationMod(tea ? 0.55F : 0.8F).build()).craftRemainder(Items.GLASS_BOTTLE));
        this.tea = tea;
    }
    @Override public UseAnim getUseAnimation(ItemStack stack) { return tea ? UseAnim.DRINK : UseAnim.EAT; }
    @Override public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity entity) {
        ItemStack result = super.finishUsingItem(stack, world, entity);
        if (!world.isClientSide && tea && world.random.nextFloat() < 0.2F) entity.removeAllEffects();
        if (entity instanceof Player && ((Player) entity).getAbilities().instabuild) return result;
        if (result.isEmpty()) return new ItemStack(Items.GLASS_BOTTLE);
        if (!world.isClientSide && entity instanceof Player) {
            Player player = (Player) entity;
            ItemStack bottle = new ItemStack(Items.GLASS_BOTTLE);
            if (!player.getInventory().add(bottle)) player.drop(bottle, false);
        }
        return result;
    }
}
