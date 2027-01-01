package com.bewitchment.item;

import com.bewitchment.registry.ModItems;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.sounds.*;

public enum WitchArmorMaterial implements ArmorMaterial {
    INSTANCE;
    // Equipment slot indices run from boots to helmet, opposite to ArmorItem.Type declaration order.
    private static final int[] DURABILITY = {13, 15, 16, 11};
    private static final int[] DEFENSE = {1, 2, 3, 1};
    @Override public int getDurabilityForType(ArmorItem.Type type) { return DURABILITY[type.getSlot().getIndex()] * 8; }
    @Override public int getDefenseForType(ArmorItem.Type type) { return DEFENSE[type.getSlot().getIndex()]; }
    @Override public int getEnchantmentValue() { return 20; }
    @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_LEATHER; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.of(ModItems.WITCHES_STITCHING.get()); }
    @Override public String getName() { return "bewitchment:witches"; }
    @Override public float getToughness() { return 0; }
    @Override public float getKnockbackResistance() { return 0; }
}

