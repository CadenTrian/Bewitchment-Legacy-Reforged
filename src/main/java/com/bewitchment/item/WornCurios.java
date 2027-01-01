package com.bewitchment.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.SlotResult;

import java.util.Optional;

/** Only the first equipped copy of an accessory may spend power on its periodic effect. */
public final class WornCurios {
    private WornCurios() {}

    public static Optional<SlotResult> first(LivingEntity wearer, Item item) {
        return CuriosApi.getCuriosInventory(wearer).resolve()
                .flatMap(inventory -> inventory.findFirstCurio(item));
    }

    static boolean isFirst(SlotContext context, Item item) {
        return !context.cosmetic() && first(context.entity(), item)
                .map(SlotResult::slotContext)
                .filter(slot -> slot.identifier().equals(context.identifier()) && slot.index() == context.index())
                .isPresent();
    }
}
