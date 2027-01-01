package com.bewitchment.combat;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;

/** Vanilla 1.19.2 sources that carried the old magic flag, independent of armor bypass. */
public final class LegacyDamage {
    private LegacyDamage() {}

    public static boolean isMagic(DamageSource source) {
        return source.is(DamageTypes.MAGIC) || source.is(DamageTypes.INDIRECT_MAGIC)
                || source.is(DamageTypes.THORNS) || source.is(DamageTypes.SONIC_BOOM);
    }
}
