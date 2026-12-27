package com.bewitchment.registry;

import com.bewitchment.item.WitchClothingItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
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
            EquipmentSlot slot = part.equals("robes") ? EquipmentSlot.CHEST : part.equals("pants") ? EquipmentSlot.LEGS : EquipmentSlot.HEAD;
            ITEMS.put(family + "_" + part, ModItems.ITEMS.register(family + "_" + part, () -> new WitchClothingItem(family, texture, slot, part.equals("hat"))));
        }
    }
    public static boolean hasSet(LivingEntity entity, String family) {
        return matches(entity.getItemBySlot(EquipmentSlot.HEAD), family, EquipmentSlot.HEAD)
                && matches(entity.getItemBySlot(EquipmentSlot.CHEST), family, EquipmentSlot.CHEST)
                && matches(entity.getItemBySlot(EquipmentSlot.LEGS), family, EquipmentSlot.LEGS);
    }
    public static boolean matches(ItemStack stack, String family, EquipmentSlot slot) {
        return stack.getItem() instanceof WitchClothingItem && ((WitchClothingItem)stack.getItem()).family.equals(family)
                && ((WitchClothingItem)stack.getItem()).getSlot() == slot;
    }
    public static void init() {}
    private ModClothing() {}
}

