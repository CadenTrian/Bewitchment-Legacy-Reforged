package com.bewitchment.item;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

/** Armor values retained from the MIT-licensed legacy material definitions. */
public enum ModArmorMaterial implements ArmorMaterial {
    SILVER("silver", 11, new int[]{2, 4, 5, 2}, 25, SoundEvents.ARMOR_EQUIP_GOLD),
    COLD_IRON("cold_iron", 16, new int[]{2, 5, 6, 2}, 9, SoundEvents.ARMOR_EQUIP_IRON);

    private final String name;
    private final int durabilityMultiplier;
    private final int[] defense;
    private final int enchantability;
    private final SoundEvent equipSound;
    private final TagKey<Item> repairTag;

    ModArmorMaterial(String name, int durabilityMultiplier, int[] defense, int enchantability, SoundEvent equipSound) {
        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.defense = defense;
        this.enchantability = enchantability;
        this.equipSound = equipSound;
        this.repairTag = ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", "ingots/" + name));
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return durabilityMultiplier * switch (type) {
            case BOOTS -> 13;
            case LEGGINGS -> 15;
            case CHESTPLATE -> 16;
            case HELMET -> 11;
        };
    }

    @Override public int getDefenseForType(ArmorItem.Type type) { return defense[type.getSlot().getIndex()]; }
    @Override public int getEnchantmentValue() { return enchantability; }
    @Override public SoundEvent getEquipSound() { return equipSound; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.of(repairTag); }
    @Override public String getName() { return "bewitchment:" + name; }
    @Override public float getToughness() { return 0; }
    @Override public float getKnockbackResistance() { return 0; }
}
