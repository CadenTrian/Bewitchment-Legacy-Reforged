package com.bewitchment.item;

import com.bewitchment.registry.ModItems;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.*;
import top.theillusivec4.curios.api.*;
import top.theillusivec4.curios.api.type.capability.*;

/** Legacy trinket: refresh Luck every two seconds for twenty carried magic power. */
public final class HorseshoeItem extends Item implements ICurioItem {
    public HorseshoeItem() { super(new Properties().stacksTo(1).tab(ModItems.TAB)); }
    @Override public boolean canEquipFromUse(SlotContext context, ItemStack stack) { return true; }
    @Override public boolean canUnequip(SlotContext context, ItemStack stack) {
        return (context.entity() instanceof Player player && player.isCreative()) || !EnchantmentHelper.hasBindingCurse(stack);
    }
    @Override public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        return enchantment == Enchantments.BINDING_CURSE;
    }
    @Override public ICurio.SoundInfo getEquipSound(SlotContext context, ItemStack stack) {
        return new ICurio.SoundInfo(SoundEvents.ARMOR_EQUIP_IRON, .75F, 1.9F);
    }
    @Override public void curioTick(SlotContext context, ItemStack stack) {
        if (context.cosmetic() || context.entity().level.isClientSide
                || !(context.entity() instanceof Player player) || player.tickCount % 40 != 0) return;
        if (!CuriosApi.getCuriosHelper().findFirstCurio(player, this).map(result ->
                result.slotContext().identifier().equals(context.identifier())
                        && result.slotContext().index() == context.index()).orElse(false)) return;
        if (GrimoireMagiaItem.drain(player, 20)) {
            player.addEffect(new MobEffectInstance(MobEffects.LUCK, 120, 0, true, true));
        }
    }
}
