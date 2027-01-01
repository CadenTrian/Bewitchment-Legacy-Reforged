package com.bewitchment.registry;

import com.bewitchment.combat.LegacyDamage;
import com.bewitchment.enchantment.MagicProtectionEnchantment;

import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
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
        if (event.isCanceled() || event.getEntity().level().isClientSide) return;
        int total = 0;
        for (ItemStack stack : event.getEntity().getArmorSlots())
            total += stack.getEnchantmentLevel(MAGIC_PROTECTION.get());
        event.setAmount(
                MagicProtectionEnchantment.reduce(
                        event.getAmount(),
                        total,
                        LegacyDamage.isMagic(event.getSource()),
                        event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)));
    }

    private ModEnchantments() {}
}
