package com.bewitchment.combat;

import com.bewitchment.entity.MetalArrowEntity;
import com.bewitchment.registry.ModEntityTags;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

/** Legacy material effects; data-pack tags replace class-name checks and integration lists. */
public final class MaterialEffects {
    public static final TagKey<EntityType<?>> SILVER_WEAK = ModEntityTags.SILVER_WEAK;
    public static final TagKey<EntityType<?>> COLD_IRON_WEAK = ModEntityTags.COLD_IRON_WEAK;
    public static final TagKey<Item> SILVER_TOOLS = ItemTags.create(id("silver_tools"));
    public static final TagKey<Item> COLD_IRON_TOOLS = ItemTags.create(id("cold_iron_tools"));
    public static final TagKey<Item> SILVER_ARMOR = ItemTags.create(id("silver_armor"));
    public static final TagKey<Item> COLD_IRON_ARMOR = ItemTags.create(id("cold_iron_armor"));

    public static void register() {
        MinecraftForge.EVENT_BUS.addListener(MaterialEffects::onHurt);
        MinecraftForge.EVENT_BUS.addListener(MaterialEffects::onLivingTick);
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath("bewitchment", path);
    }

    private static void onHurt(LivingHurtEvent event) {
        LivingEntity target = event.getEntity();
        if (target.level().isClientSide || event.isCanceled()) return;
        var direct = event.getSource().getDirectEntity();
        if (direct instanceof MetalArrowEntity arrow && event.getSource().is(DamageTypeTags.IS_PROJECTILE)) {
            // A separate post-hit damage call is swallowed by the target's hurt cooldown.
            // Keep one cancellable projectile hit with its original owner and armor handling.
            float damage = event.getAmount();
            if (damage > 0 && Float.isFinite(damage)) {
                boolean weak =
                        target.getType().is(arrow.isColdIron() ? COLD_IRON_WEAK : SILVER_WEAK);
                event.setAmount(damage + MaterialDamageRules.arrow(weak, target instanceof Player));
            }
            return;
        }
        // Retaliation must not trigger another retaliation between two armored entities.
        if (event.getSource().is(DamageTypes.THORNS)
                || !(direct instanceof LivingEntity attacker)) return;
        float damage =
                apply(event.getAmount(), target, attacker, SILVER_WEAK, SILVER_TOOLS, SILVER_ARMOR);
        event.setAmount(
                apply(damage, target, attacker, COLD_IRON_WEAK, COLD_IRON_TOOLS, COLD_IRON_ARMOR));
    }

    private static float apply(
            float damage,
            LivingEntity target,
            LivingEntity attacker,
            TagKey<EntityType<?>> weakness,
            TagKey<Item> tools,
            TagKey<Item> armor) {
        return MaterialDamageRules.melee(
                damage,
                target.getType().is(weakness),
                target instanceof Player,
                attacker.getMainHandItem().is(tools),
                attacker.getType().is(weakness),
                armorPieces(target, armor),
                pieces -> attacker.hurt(target.damageSources().thorns(target), pieces));
    }

    private static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide || entity.tickCount % 20 != 0) return;
        harmWearer(entity, SILVER_WEAK, SILVER_ARMOR);
        harmWearer(entity, COLD_IRON_WEAK, COLD_IRON_ARMOR);
    }

    private static void harmWearer(
            LivingEntity entity, TagKey<EntityType<?>> weakness, TagKey<Item> armor) {
        if (entity.getType().is(weakness)) {
            int pieces = armorPieces(entity, armor);
            if (pieces > 0) entity.hurt(entity.damageSources().magic(), pieces);
        }
    }

    private static int armorPieces(LivingEntity entity, TagKey<Item> armor) {
        int count = 0;
        for (ItemStack stack : entity.getArmorSlots()) {
            if (!stack.isEmpty() && stack.is(armor)) count++;
        }
        return count;
    }

    private MaterialEffects() {}
}
