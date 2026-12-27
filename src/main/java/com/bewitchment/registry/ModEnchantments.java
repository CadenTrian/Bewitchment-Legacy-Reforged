package com.bewitchment.registry;

import com.bewitchment.enchantment.MagicProtectionEnchantment;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.*;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = "bewitchment")
public final class ModEnchantments {
    public static final DeferredRegister<Enchantment> ENCHANTMENTS =
            DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, "bewitchment");
    public static final RegistryObject<Enchantment> MAGIC_PROTECTION =
            ENCHANTMENTS.register("magic_protection", MagicProtectionEnchantment::new);

    @SubscribeEvent
    public static void hurt(LivingHurtEvent event) {
        if (event.isCanceled() || event.getEntityLiving().level.isClientSide) return;
        int total = 0;
        for (ItemStack stack : event.getEntityLiving().getArmorSlots())
            total += EnchantmentHelper.getItemEnchantmentLevel(MAGIC_PROTECTION.get(), stack);
        event.setAmount(
                MagicProtectionEnchantment.reduce(
                        event.getAmount(),
                        total,
                        event.getSource().isMagic(),
                        event.getSource().isBypassInvul()));
    }

    private ModEnchantments() {}
}
