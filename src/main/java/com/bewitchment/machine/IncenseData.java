package com.bewitchment.machine;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

import java.util.*;

/** Loaded-world seconds, including the legacy final second (expiry was time > 600). */
public final class IncenseData {
    public static final int BURN_SECONDS = 601;

    public enum Kind {
        VITALITY,
        DEFTNESS,
        INVIGORATING,
        CATS_EYE,
        FULLNESS,
        INTENSITY,
        CONCENTRATION;
        public final String id = "bewitchment:" + name().toLowerCase(Locale.ROOT);

        public static Kind fromId(String id) {
            for (Kind kind : values()) if (kind.id.equals(id)) return kind;
            return null;
        }

        public List<MobEffect> effects() {
            switch (this) {
                case VITALITY:
                    return Arrays.asList(MobEffects.DAMAGE_RESISTANCE, MobEffects.DAMAGE_BOOST);
                case DEFTNESS:
                    return Arrays.asList(MobEffects.JUMP, MobEffects.MOVEMENT_SPEED);
                case INVIGORATING:
                    return Arrays.asList(MobEffects.DIG_SPEED, MobEffects.ABSORPTION);
                case CATS_EYE:
                    return Collections.singletonList(MobEffects.NIGHT_VISION);
                case FULLNESS:
                    return Arrays.asList(MobEffects.ABSORPTION, MobEffects.SATURATION);
                default:
                    return Collections.emptyList();
            }
        }
    }

    private Kind kind;
    private int remaining;

    public Kind kind() {
        return kind;
    }

    public int remaining() {
        return remaining;
    }

    public void start(Kind value) {
        kind = value;
        remaining = value == null ? 0 : BURN_SECONDS;
    }

    public void clear() {
        kind = null;
        remaining = 0;
    }

    public boolean second() {
        if (kind == null) return false;
        if (--remaining <= 0) {
            clear();
            return false;
        }
        return true;
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        if (kind != null) {
            tag.putString("kind", kind.id);
            tag.putInt("remaining", remaining);
        }
        return tag;
    }

    public void load(CompoundTag tag) {
        clear();
        Kind value = Kind.fromId(tag.getString("kind"));
        int seconds = tag.getInt("remaining");
        if (value != null
                && tag.contains("remaining", 3)
                && seconds > 0
                && seconds <= BURN_SECONDS) {
            kind = value;
            remaining = seconds;
        }
    }

    /** Booster precedence is deterministic; duplicate effect sources cannot stack amplifiers. */
    public static List<MobEffectInstance> wakingEffects(Collection<Kind> sources) {
        int intensity = 0;
        boolean concentration = false;
        Set<MobEffect> effects = new LinkedHashSet<>();
        for (Kind source : sources) {
            if (source == null) continue;
            if (source == Kind.INTENSITY) intensity = Math.min(2, intensity + 1);
            else if (source == Kind.CONCENTRATION) concentration = true;
            effects.addAll(source.effects());
        }
        int duration = intensity == 0 && concentration ? 24000 : 12000;
        List<MobEffectInstance> result = new ArrayList<>();
        for (MobEffect effect : effects)
            result.add(
                    effect == MobEffects.SATURATION
                            ? new MobEffectInstance(effect, 60, 1)
                            : new MobEffectInstance(effect, duration, intensity));
        return result;
    }
}
