package com.bewitchment.item;

import com.bewitchment.registry.ModItems;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.*;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurio;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

/** Cleanses the three legacy ailments together for one payment, matching the 1.16.5 port. */
public final class TokenOfRemediesItem extends Item implements ICurioItem {
    public TokenOfRemediesItem() { super(new Properties().stacksTo(1).tab(ModItems.TAB)); }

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
                || !(context.entity() instanceof Player player) || player.tickCount % 80 != 0) return;
        if (!CuriosApi.getCuriosHelper().findFirstCurio(player, this).map(result ->
                result.slotContext().identifier().equals(context.identifier())
                        && result.slotContext().index() == context.index()).orElse(false)) return;
        if ((player.hasEffect(MobEffects.BLINDNESS) || player.hasEffect(MobEffects.CONFUSION)
                || player.hasEffect(MobEffects.WEAKNESS)) && GrimoireMagiaItem.drain(player, 20)) {
            player.removeEffect(MobEffects.BLINDNESS);
            player.removeEffect(MobEffects.CONFUSION);
            player.removeEffect(MobEffects.WEAKNESS);
        }
    }
}
