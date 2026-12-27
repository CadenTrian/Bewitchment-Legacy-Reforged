package com.bewitchment.item;

import com.bewitchment.registry.ModItems;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.sounds.*;

public enum WitchArmorMaterial implements ArmorMaterial {
    INSTANCE;
    @Override public int getDurabilityForSlot(EquipmentSlot slot) { return new int[]{13,15,16,11}[slot.getIndex()] * 8; }
    @Override public int getDefenseForSlot(EquipmentSlot slot) { return new int[]{1,2,3,1}[slot.getIndex()]; }
    @Override public int getEnchantmentValue() { return 20; }
    @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_LEATHER; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.of(ModItems.WITCHES_STITCHING.get()); }
    @Override public String getName() { return "bewitchment:witches"; }
    @Override public float getToughness() { return 0; }
    @Override public float getKnockbackResistance() { return 0; }
}

