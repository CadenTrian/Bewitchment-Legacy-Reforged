package com.bewitchment.item;

import com.bewitchment.registry.ModItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import java.util.function.Supplier;

/** Delegate sheep interaction without replacing vanilla's global dye-color lookup. */
public final class LegacyDyeItem extends Item {
    private final Supplier<Item> vanilla;
    public LegacyDyeItem(Supplier<Item> vanilla) { super(new Properties().tab(ModItems.TAB)); this.vanilla = vanilla; }
    @Override public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        return vanilla.get().interactLivingEntity(stack, player, target, hand);
    }
}
