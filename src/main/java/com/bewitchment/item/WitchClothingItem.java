package com.bewitchment.item;

import com.bewitchment.registry.ModItems;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import net.minecraft.world.item.TooltipFlag;
import net.minecraftforge.api.distmarker.*;
import java.util.Locale;

public final class WitchClothingItem extends ArmorItem {
    public final String family, texture;
    public final boolean pointed;
    public WitchClothingItem(String family, String texture, EquipmentSlot slot, boolean pointed) {
        super(WitchArmorMaterial.INSTANCE, slot, new Properties().tab(ModItems.TAB));
        this.family = family; this.texture = texture; this.pointed = pointed;
    }
    public boolean faithVariant(ItemStack stack) {
        return pointed && family.equals("witches") && stack.getHoverName().getString().toLowerCase(Locale.ROOT).contains("faith");
    }
    @Override public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        return "bewitchment:textures/models/armor/" + texture + (faithVariant(stack) ? "_variant" : "") + ".png";
    }
    @Override public void appendHoverText(ItemStack stack, net.minecraft.world.level.Level world, java.util.List<net.minecraft.network.chat.Component> lines, TooltipFlag flag) {
        if (family.equals("alchemist") || family.equals("green_witch")) {
            lines.add(net.minecraft.network.chat.Component.translatable("tooltip.bewitchment.clothing_set").withStyle(net.minecraft.ChatFormatting.GRAY));
            lines.add(net.minecraft.network.chat.Component.translatable("tooltip.bewitchment." + family + "_set").withStyle(net.minecraft.ChatFormatting.DARK_GREEN));
        }
    }
    @Override public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
        consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
            @Override public net.minecraft.client.model.HumanoidModel<?> getHumanoidArmorModel(LivingEntity entity, ItemStack stack, EquipmentSlot slot, net.minecraft.client.model.HumanoidModel<?> original) {
                return com.bewitchment.client.model.armor.ModelWitchesArmor.create(slot, pointed);
            }
        });
    }
}
