package com.bewitchment.registry;

import com.bewitchment.Bewitchment;
import com.bewitchment.combat.LegacyDamage;

import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.registries.*;

@net.minecraftforge.fml.common.Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, Bewitchment.MOD_ID);
    public static final RegistryObject<MobEffect> HELLWORLD =
            EFFECTS.register("hellworld", com.bewitchment.potion.HellworldEffect::new);
    public static final RegistryObject<MobEffect> ICEWORLD =
            EFFECTS.register("iceworld", com.bewitchment.potion.IceworldEffect::new);
    public static final RegistryObject<MobEffect> CITRINITAS =
            EFFECTS.register("citrinitas", com.bewitchment.potion.CitrinitasEffect::new);
    public static final RegistryObject<MobEffect> RUBEDO =
            EFFECTS.register("rubedo", com.bewitchment.potion.RubedoEffect::new);
    public static final RegistryObject<MobEffect> ARACHNOPHOBIA =
            EFFECTS.register("arachnophobia", com.bewitchment.potion.ArachnophobiaEffect::new);
    public static final RegistryObject<MobEffect> DESERTIFICATION =
            EFFECTS.register("desertification", com.bewitchment.potion.DesertificationEffect::new);
    public static final RegistryObject<MobEffect> SPORE_CLOUD =
            EFFECTS.register("spore_cloud", com.bewitchment.potion.SporeCloudEffect::new);
    public static final RegistryObject<MobEffect> BLIGHT =
            EFFECTS.register("blight", com.bewitchment.potion.BlightEffect::new);
    public static final RegistryObject<MobEffect> MENDING =
            EFFECTS.register("mending", com.bewitchment.potion.MendingEffect::new);
    public static final RegistryObject<MobEffect> FERTILITY =
            EFFECTS.register("fertility", com.bewitchment.potion.FertilityEffect::new);
    public static final RegistryObject<MobEffect> HARVEST =
            EFFECTS.register("harvest", com.bewitchment.potion.HarvestEffect::new);
    public static final RegistryObject<MobEffect> RUIN =
            EFFECTS.register("ruin", com.bewitchment.potion.RuinEffect::new);
    public static final RegistryObject<MobEffect> PESTICIDE =
            EFFECTS.register("pesticide", com.bewitchment.potion.PesticideEffect::new);
    public static final RegistryObject<MobEffect> WOLFSBANE =
            EFFECTS.register(
                    "wolfsbane", () -> new com.bewitchment.potion.TargetedBrewEffect(true));
    public static final RegistryObject<MobEffect> DEVIANTS_DECOMPOSURE =
            EFFECTS.register(
                    "deviants_decomposure",
                    () -> new com.bewitchment.potion.TargetedBrewEffect(false));
    public static final RegistryObject<MobEffect> DEFLECTION =
            EFFECTS.register("deflection", com.bewitchment.potion.CombatBrewRules::deflection);
    public static final RegistryObject<MobEffect> VOLATILITY =
            EFFECTS.register("volatility", com.bewitchment.potion.CombatBrewRules::volatility);
    public static final RegistryObject<MobEffect> RAGE =
            EFFECTS.register("rage", () -> new com.bewitchment.potion.InfluenceBrewEffect(false));
    public static final RegistryObject<MobEffect> FRIENDSHIP =
            EFFECTS.register(
                    "friendship", () -> new com.bewitchment.potion.InfluenceBrewEffect(true));
    public static final RegistryObject<MobEffect> ABSENCE =
            EFFECTS.register(
                    "absence",
                    () ->
                            new com.bewitchment.potion.UtilityBrewEffect(
                                    com.bewitchment.potion.UtilityBrewEffect.Kind.ABSENCE));
    public static final RegistryObject<MobEffect> PURIFICATION =
            EFFECTS.register(
                    "purification",
                    () ->
                            new com.bewitchment.potion.UtilityBrewEffect(
                                    com.bewitchment.potion.UtilityBrewEffect.Kind.PURIFICATION));
    public static final RegistryObject<MobEffect> CORRUPTION =
            EFFECTS.register(
                    "corruption",
                    () ->
                            new com.bewitchment.potion.UtilityBrewEffect(
                                    com.bewitchment.potion.UtilityBrewEffect.Kind.CORRUPTION));
    public static final RegistryObject<MobEffect> SLEEPING =
            EFFECTS.register(
                    "sleeping",
                    () ->
                            new com.bewitchment.potion.UtilityBrewEffect(
                                    com.bewitchment.potion.UtilityBrewEffect.Kind.SLEEPING));
    public static final RegistryObject<MobEffect> CURSED_LEAPS =
            EFFECTS.register(
                    "cursed_leaps",
                    () ->
                            new com.bewitchment.potion.UtilityBrewEffect(
                                    com.bewitchment.potion.UtilityBrewEffect.Kind.CURSED_LEAPS));
    public static final RegistryObject<MobEffect> BUTTERFINGERS =
            EFFECTS.register(
                    "butterfingers",
                    () ->
                            new com.bewitchment.potion.UtilityBrewEffect(
                                    com.bewitchment.potion.UtilityBrewEffect.Kind.BUTTERFINGERS));
    public static final RegistryObject<MobEffect> DISROBING =
            EFFECTS.register(
                    "disrobing",
                    () ->
                            new com.bewitchment.potion.UtilityBrewEffect(
                                    com.bewitchment.potion.UtilityBrewEffect.Kind.DISROBING));
    public static final RegistryObject<MobEffect> MAGIC_RESISTANCE =
            EFFECTS.register(
                    "magic_resistance",
                    com.bewitchment.potion.DefensiveBrewEffects::magicResistance);
    public static final RegistryObject<MobEffect> GRACE =
            EFFECTS.register("grace", com.bewitchment.potion.DefensiveBrewEffects::grace);
    public static final RegistryObject<MobEffect> SHELL_ARMOR =
            EFFECTS.register(
                    "shell_armor", com.bewitchment.potion.DefensiveBrewEffects::shellArmor);
    public static final RegistryObject<MobEffect> SINKING =
            EFFECTS.register("sinking", com.bewitchment.potion.DefensiveBrewEffects::sinking);
    public static final RegistryObject<MobEffect> BULK =
            EFFECTS.register("bulk", com.bewitchment.potion.DefensiveBrewEffects::bulk);
    public static final RegistryObject<MobEffect> PAPER_SKIN =
            EFFECTS.register("paper_skin", com.bewitchment.potion.DefensiveBrewEffects::paperSkin);
    public static final RegistryObject<MobEffect> HOLY_WATER =
            EFFECTS.register(
                    "holy_water", () -> new com.bewitchment.potion.InstantBrewEffect(true));
    public static final RegistryObject<MobEffect> REVEALING =
            EFFECTS.register(
                    "revealing", () -> new com.bewitchment.potion.InstantBrewEffect(false));
    public static final RegistryObject<MobEffect> MORTAL_COIL =
            EFFECTS.register("mortal_coil", com.bewitchment.potion.MortalCoilEffect::new);
    public static final RegistryObject<MobEffect> WEDNESDAY =
            EFFECTS.register("wednesday", com.bewitchment.potion.WednesdayEffect::new);
    public static final RegistryObject<MobEffect> CORROSION =
            EFFECTS.register(
                    "corrosion",
                    () ->
                            new MobEffect(
                                    MobEffectCategory.HARMFUL, 0x0BDA51) {}.addAttributeModifier(
                                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                                    "e8506ffe-e2b4-4f19-8669-becb8e3eb666",
                                    -2,
                                    net.minecraft.world.entity.ai.attributes.AttributeModifier
                                            .Operation.ADDITION));
    public static final RegistryObject<MobEffect> FEAR =
            EFFECTS.register("fear", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x10c440) {});
    public static final RegistryObject<MobEffect> MAGIC_WEAKNESS =
            EFFECTS.register("magic_weakness", com.bewitchment.potion.MagicWeaknessEffect::new);
    public static final RegistryObject<MobEffect> RHINO_HIDE =
            EFFECTS.register("rhino_hide", com.bewitchment.potion.RhinoHideEffect::new);

    public static final RegistryObject<MobEffect> HELLFIRE =
            EFFECTS.register("hellfire", () -> new MobEffect(MobEffectCategory.HARMFUL, 0) {});

    @net.minecraftforge.eventbus.api.SubscribeEvent
    public static void fireDamage(net.minecraftforge.event.entity.living.LivingHurtEvent event) {
        if (event.isCanceled()
                || event.getEntity().level().isClientSide
                || !event.getSource().is(DamageTypeTags.IS_FIRE)) return;
        var effect = event.getEntity().getEffect(HELLFIRE.get());
        if (effect != null) {
            float amplifier = effect.getAmplifier();
            event.setAmount(event.getAmount() * (1.5F + amplifier * amplifier * 0.5F));
        }
    }

    // Legacy vulnerability is added after armor and other mitigation.
    @net.minecraftforge.eventbus.api.SubscribeEvent(
            priority = net.minecraftforge.eventbus.api.EventPriority.HIGH)
    public static void magicDamage(net.minecraftforge.event.entity.living.LivingDamageEvent event) {
        if (event.isCanceled()
                || event.getEntity().level().isClientSide
                || !LegacyDamage.isMagic(event.getSource())) return;
        var effect = event.getEntity().getEffect(MAGIC_WEAKNESS.get());
        if (effect != null)
            event.setAmount(
                    com.bewitchment.potion.MagicWeaknessEffect.damage(
                            event.getAmount(), effect.getAmplifier(), true));
    }

    private ModEffects() {}
}
