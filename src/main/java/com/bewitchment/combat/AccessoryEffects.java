package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.item.BarkArmor;
import com.bewitchment.item.GrimoireMagiaItem;
import com.bewitchment.item.LegacyAccessoryItem.Kind;
import com.bewitchment.item.WornCurios;
import com.bewitchment.registry.ModAccessories;
import com.bewitchment.registry.ModEntityTags;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import top.theillusivec4.curios.api.SlotResult;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class AccessoryEffects {
    public static boolean wearing(LivingEntity wearer, Kind kind) {
        return WornCurios.first(wearer, ModAccessories.ITEMS.get(kind).get())
                .isPresent();
    }

    private static boolean validDamage(float amount) {
        return Float.isFinite(amount) && amount > 0;
    }

    // Process bark and Hellish before Nazar and Horseshoe can spend a limited supply of power.
    @SubscribeEvent
    public static void hurt(LivingHurtEvent event) {
        if (event.isCanceled()
                || !(event.getEntity() instanceof Player player)
                || player.level().isClientSide
                || !validDamage(event.getAmount())) return;
        var source = event.getSource();
        var girdle =
                WornCurios.first(player, ModAccessories.ITEMS.get(Kind.GIRDLE).get())
                        .map(SlotResult::stack)
                        .orElse(ItemStack.EMPTY);
        var bark =
                BarkArmor.hit(
                        girdle,
                        event.getAmount(),
                        source.is(DamageTypeTags.IS_FIRE),
                        LegacyDamage.isMagic(source),
                        source.getEntity() != null);
        event.setAmount(bark.damage);
        if (bark.blocked) {
            event.setCanceled(true);
            player.level().playSound(
                    null,
                    player.blockPosition(),
                    SoundEvents.WOOD_STEP,
                    SoundSource.PLAYERS,
                    .75F,
                    1.9F);
            return;
        }
        boolean demon =
                source.getEntity() instanceof LivingEntity attacker
                        && attacker.getType().is(ModEntityTags.DEMONS);
        if ((source.is(DamageTypeTags.IS_FIRE) || source.is(DamageTypeTags.IS_EXPLOSION) || demon)
                && wearing(player, Kind.HELLISH)
                && GrimoireMagiaItem.drain(player, 20)) event.setAmount(event.getAmount() * .85F);
    }

    public static boolean vampiric(float damage, double roll) {
        return validDamage(damage) && roll >= 0 && roll < .175;
    }

    @SubscribeEvent
    public static void damage(LivingDamageEvent event) {
        if (event.isCanceled()
                || !(event.getEntity() instanceof Player player)
                || player.level().isClientSide
                || !validDamage(event.getAmount())) return;
        if (wearing(player, Kind.VAMPIRIC)
                && vampiric(event.getAmount(), player.getRandom().nextDouble())
                && GrimoireMagiaItem.drain(player, 50)) {
            event.setAmount(0);
            event.setCanceled(true);
            player.heal(2);
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 160));
        }
    }

    private AccessoryEffects() {}
}
