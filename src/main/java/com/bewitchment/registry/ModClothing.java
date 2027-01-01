package com.bewitchment.registry;

import com.bewitchment.item.WitchClothingItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.RegistryObject;
import java.util.*;

public final class ModClothing {
    public static final Map<String, RegistryObject<WitchClothingItem>> ITEMS = new LinkedHashMap<>();
    static {
        family("witches", "witches"); family("alchemist", "alchemists_attire");
        family("besmirched", "besmirched_cloak"); family("green_witch", "green_witch_robes");
    }
    private static void family(String family, String texture) {
        for (String part : Arrays.asList("hat", family.equals("witches") ? "cowl" : "hood", "robes", "pants")) {
            ArmorItem.Type type = switch (part) {
                case "robes" -> ArmorItem.Type.CHESTPLATE;
                case "pants" -> ArmorItem.Type.LEGGINGS;
                default -> ArmorItem.Type.HELMET;
            };
            ITEMS.put(family + "_" + part, ModItems.ITEMS.register(family + "_" + part, () -> new WitchClothingItem(family, texture, type, part.equals("hat"))));
        }
    }
    public static boolean hasSet(LivingEntity entity, String family) {
        return matches(entity.getItemBySlot(EquipmentSlot.HEAD), family, EquipmentSlot.HEAD)
                && matches(entity.getItemBySlot(EquipmentSlot.CHEST), family, EquipmentSlot.CHEST)
                && matches(entity.getItemBySlot(EquipmentSlot.LEGS), family, EquipmentSlot.LEGS);
    }
    public static boolean matches(ItemStack stack, String family, EquipmentSlot slot) {
        return stack.getItem() instanceof WitchClothingItem clothing
                && clothing.family.equals(family) && clothing.getEquipmentSlot() == slot;
    }
    public static void init() {}
    private ModClothing() {}
}

