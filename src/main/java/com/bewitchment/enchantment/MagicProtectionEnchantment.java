package com.bewitchment.enchantment;

import com.bewitchment.combat.LegacyDamage;

import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ProtectionEnchantment;

public final class MagicProtectionEnchantment extends Enchantment {
    public MagicProtectionEnchantment() {
        super(
                Rarity.VERY_RARE,
                EnchantmentCategory.ARMOR,
                new EquipmentSlot[] {
                    EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
                });
    }

    @Override
    public int getMaxLevel() {
        return 4;
    }

    @Override
    public int getDamageProtection(int level, DamageSource source) {
        return !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) && LegacyDamage.isMagic(source) ? Math.max(0, level) : 0;
    }

    @Override
    public boolean checkCompatibility(Enchantment other) {
        return other instanceof ProtectionEnchantment
                ? other == Enchantments.FALL_PROTECTION
                : super.checkCompatibility(other);
    }

    public static float reduce(float damage, int total, boolean magic, boolean bypass) {
        return Float.isFinite(damage) && damage > 0 && magic && !bypass
                ? damage * (1 - Math.max(0, Math.min(20, total)) / 75F)
                : damage;
    }
}
