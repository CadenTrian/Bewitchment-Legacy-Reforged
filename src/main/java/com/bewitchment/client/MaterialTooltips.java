package com.bewitchment.client;

import com.bewitchment.Bewitchment;
import com.bewitchment.combat.MaterialEffects;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID, value = Dist.CLIENT)
public final class MaterialTooltips {
    @SubscribeEvent
    public static void tooltip(ItemTooltipEvent event) {
        var stack = event.getItemStack();
        if (stack.is(MaterialEffects.SILVER_TOOLS) || stack.is(MaterialEffects.COLD_IRON_TOOLS)) {
            event.getToolTip()
                    .add(
                            new TranslatableComponent("tooltip.bewitchment.material_tool")
                                    .withStyle(ChatFormatting.GOLD));
        }
        if (stack.is(MaterialEffects.SILVER_ARMOR) || stack.is(MaterialEffects.COLD_IRON_ARMOR)) {
            event.getToolTip()
                    .add(
                            new TranslatableComponent("tooltip.bewitchment.material_armor")
                                    .withStyle(ChatFormatting.GOLD));
        }
    }

    private MaterialTooltips() {}
}
