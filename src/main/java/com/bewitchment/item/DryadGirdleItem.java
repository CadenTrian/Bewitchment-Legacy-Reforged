package com.bewitchment.item;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.network.chat.*;
import net.minecraftforge.api.distmarker.*;
import top.theillusivec4.curios.api.SlotContext;
import java.util.List;
import javax.annotation.Nullable;

public final class DryadGirdleItem extends LegacyAccessoryItem {
    public DryadGirdleItem() { super(Kind.GIRDLE); }
    @Override public void inventoryTick(ItemStack stack, Level world, Entity owner, int slot, boolean selected) {
        // Curios calls inventoryTick with -1. Carried stacks must lose their bark.
        if (!world.isClientSide && slot >= 0) BarkArmor.clear(stack);
    }
    @Override public boolean onEntityItemUpdate(ItemStack stack, ItemEntity dropped) {
        if (!dropped.level().isClientSide) BarkArmor.clear(stack);
        return false;
    }
    @Override public void onUnequip(SlotContext context, ItemStack replacement, ItemStack stack) {
        if (!context.entity().level().isClientSide && replacement.getItem() != this) {
            BarkArmor.clear(stack);
            // Curios passes its previous-stack snapshot here. Also clear the moved live stack.
            if (context.entity() instanceof net.minecraft.world.entity.player.Player) {
                net.minecraft.world.entity.player.Player player = (net.minecraft.world.entity.player.Player)context.entity();
                for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
                    ItemStack carried = player.getInventory().getItem(i);
                    if (carried.getItem() == this) BarkArmor.clear(carried);
                }
                if (player.containerMenu.getCarried().getItem() == this) BarkArmor.clear(player.containerMenu.getCarried());
                player.getInventory().setChanged();
            }
        }
    }
    @Override public void appendHoverText(ItemStack stack, @Nullable Level world, List<Component> lines, TooltipFlag flag) {
        lines.add(Component.translatable("tooltip.bewitchment.girdle_bark", BarkArmor.get(stack)));
    }
}
