package com.bewitchment.item;

import com.bewitchment.registry.ModItems;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.effect.*;
import net.minecraft.stats.Stats;
import net.minecraft.world.*;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerPlayer;

public final class BloodBottleItem extends Item {
    public BloodBottleItem() { super(new Properties().tab(ModItems.TAB).craftRemainder(Items.GLASS_BOTTLE)); }
    @Override public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) { return ItemUtils.startUsingInstantly(world, player, hand); }
    @Override public int getUseDuration(ItemStack stack) { return 32; }
    @Override public UseAnim getUseAnimation(ItemStack stack) { return UseAnim.DRINK; }
    @Override public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity entity) {
        if (!(entity instanceof Player)) return stack;
        Player player = (Player) entity;
        if (!world.isClientSide) {
            if (player instanceof ServerPlayer) CriteriaTriggers.CONSUME_ITEM.trigger((ServerPlayer) player, stack);
            player.awardStat(Stats.ITEM_USED.get(this));
            player.getFoodData().eat(3, 0);
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 400));
            if (player.getRandom().nextDouble() < 0.8) player.addEffect(new MobEffectInstance(MobEffects.HUNGER, 200, 1));
        }
        if (player.getAbilities().instabuild) return stack;
        stack.shrink(1);
        if (stack.isEmpty()) return new ItemStack(Items.GLASS_BOTTLE);
        if (!world.isClientSide && !player.getInventory().add(new ItemStack(Items.GLASS_BOTTLE))) player.drop(new ItemStack(Items.GLASS_BOTTLE), false);
        return stack;
    }
}
