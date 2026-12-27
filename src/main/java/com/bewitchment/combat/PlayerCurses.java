package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.machine.CurseData;
import com.bewitchment.registry.ModEffects;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.Comparator;

/** Persistent curse timers, effects, cleansing and cloning. */
@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class PlayerCurses {
    public static final String KEY = "bewitchment:curses";

    public static CurseData read(Player player) {
        var data = new CurseData();
        data.load(player.getPersistentData().getCompound(KEY));
        return data;
    }

    public static void write(Player player, CurseData data) {
        if (player.level.isClientSide) return;
        if (data.active().isEmpty()) player.getPersistentData().remove(KEY);
        else player.getPersistentData().put(KEY, data.save());
    }

    public static void cleanse(Player player, boolean lesser) {
        if (player.level.isClientSide || !player.isAlive() || player.isSpectator()) return;
        var data = read(player);
        if (data.cleanse(lesser, () -> player.getRandom().nextDouble()) > 0) write(player, data);
    }

    public static void purify(LivingEntity target) {
        if (!(target instanceof Player player)
                || player.level.isClientSide
                || !player.isAlive()
                || player.isSpectator()) return;
        var data = read(player);
        if (data.purify(() -> player.getRandom().nextDouble()) > 0) write(player, data);
    }

    public static boolean misfortuneEligible(MobEffect effect) {
        var id = effect.getRegistryName();
        return effect.getCategory() == MobEffectCategory.HARMFUL
                && !effect.isInstantenous()
                && effect != MobEffects.POISON
                && effect != MobEffects.WITHER
                && !ResourceLocation.fromNamespaceAndPath("bewitchment", "mortal_coil").equals(id)
                && !ResourceLocation.fromNamespaceAndPath("bewitchment", "wednesday").equals(id);
    }

    private static void apply(Player player, CurseData.Kind kind, CurseData data) {
        if (kind == CurseData.Kind.EVERFLAME) {
            EverflameCurse.apply(player);
        } else if (kind == CurseData.Kind.DARKNESS) {
            player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 100));
            var area =
                    new AABB(
                            player.getX() - 4,
                            player.getY() - 4,
                            player.getZ() - 4,
                            player.getX() + 4,
                            player.getY() + 4,
                            player.getZ() + 4);
            for (var mob :
                    player.level.getEntitiesOfClass(Mob.class, area, entity -> entity.isAlive()))
                mob.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 200));
        } else if (kind == CurseData.Kind.OVERHEATING) {
            var biome = player.level.getBiome(player.blockPosition()).unwrapKey();
            if (biome.isPresent()
                    && BiomeDictionary.hasType(biome.get(), BiomeDictionary.Type.HOT)) {
                player.setSecondsOnFire(5);
                player.addEffect(new MobEffectInstance(ModEffects.HELLFIRE.get(), 200));
            }
        } else if (kind == CurseData.Kind.CONFLAGRATION) {
            if (EnvironmentalCurseRules.conflagration(player.tickCount))
                player.addEffect(
                        new MobEffectInstance(ModEffects.HELLFIRE.get(), 200, 0, false, false));
        } else if (kind == CurseData.Kind.HYDROPHOBIA) {
            if (player.isInWaterOrRain())
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 120, 1));
        } else if (kind == CurseData.Kind.SOLAR_HATRED) {
            if (EnvironmentalCurseRules.sunlight(
                    player.level.dimensionType().hasSkyLight(),
                    player.level.getBrightness(LightLayer.SKY, player.blockPosition()),
                    player.level.getSkyDarken())) {
                player.setSecondsOnFire(2);
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 1));
                player.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 100, 1));
                player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 1));
            }
        } else if (kind == CurseData.Kind.PARANOIA) {
            ParanoiaCurse.apply(player, data);
        } else if (kind == CurseData.Kind.LIGHTNING_ROD) {
            LightningRodCurse.strike(player);
        } else if (kind == CurseData.Kind.PALOR_PESTILENCE) {
            player.addEffect(new MobEffectInstance(MobEffects.WITHER, 600));
            player.addEffect(new MobEffectInstance(MobEffects.POISON, 600));
        } else if (kind == CurseData.Kind.MISFORTUNE) {
            var effects = new ArrayList<MobEffect>();
            for (var effect : ForgeRegistries.MOB_EFFECTS.getValues())
                if (misfortuneEligible(effect)) effects.add(effect);
            effects.sort(Comparator.comparing(effect -> effect.getRegistryName().toString()));
            if (!effects.isEmpty())
                player.addEffect(
                        new MobEffectInstance(
                                effects.get(player.getRandom().nextInt(effects.size())),
                                (player.getRandom().nextInt(20) + 10) * 20));
        }
    }

    @SubscribeEvent
    public static void tick(TickEvent.PlayerTickEvent event) {
        var player = event.player;
        if (event.phase != TickEvent.Phase.END
                || player.level.isClientSide
                || !player.getPersistentData().contains(KEY, 10)) return;
        var data = read(player);
        if (MahapadmaCurse.consume(data, player.isAlive(), player.isSpectator())) {
            write(player, data); // Persist removal before damage can cause death or cloning.
            MahapadmaCurse.apply(player);
            data = read(player);
        }
        // Legacy rolls once per active curse in enum order, even at 100% chance.
        for (var kind : data.active()) {
            if (!player.isAlive() || player.isSpectator()) break;
            if (kind.chance > 0
                    && EnvironmentalCurseRules.proc(kind, player.getRandom().nextDouble()))
                apply(player, kind, data);
        }
        if (player.tickCount % 20 == 0) data.second();
        write(player, data);
    }

    @SubscribeEvent
    public static void clone(PlayerEvent.Clone event) {
        if (event.getPlayer().level.isClientSide) return;
        var old = event.getOriginal().getPersistentData();
        var next = event.getPlayer().getPersistentData();
        next.remove(KEY);
        if (old.contains(KEY, 10)) next.put(KEY, old.getCompound(KEY).copy());
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void wetDamage(LivingDamageEvent event) {
        if (event.isCanceled()
                || !(event.getEntityLiving() instanceof Player player)
                || player.level.isClientSide
                || !Float.isFinite(event.getAmount())
                || event.getAmount() <= 0) return;
        if (player.isInWaterOrRain())
            event.setAmount(
                    EnvironmentalCurseRules.wetDamage(
                            event.getAmount(),
                            true,
                            read(player).remaining(CurseData.Kind.HYDROPHOBIA) > 0));
    }

    private PlayerCurses() {}
}
