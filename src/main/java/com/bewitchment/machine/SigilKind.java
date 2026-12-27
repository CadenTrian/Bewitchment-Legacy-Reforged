package com.bewitchment.machine;

import java.util.Locale;

/** Persistent legacy identities shared by chest, door and placed sigils. */
public enum SigilKind {
    MENDING(true, 600), BINDING(false, 600), CLEANSING(true, 1200),
    LUCK(true, 6000), DISORIENTATION(false, 600), SHRIEKING(false, 0),
    RUIN(false, 600), BATTLE(true, 3000), SENTINEL(false, 600),
    FAILURE(false, 600), PURITY(true, 6000);

    public final boolean positive;
    public final int cooldown;

    SigilKind(boolean positive, int cooldown) {
        this.positive = positive;
        this.cooldown = cooldown;
    }

    public String id() { return "bewitchment:sigil_" + name().toLowerCase(Locale.ROOT); }

    public static SigilKind fromId(String id) {
        for (SigilKind kind : values()) if (kind.id().equals(id)) return kind;
        return null;
    }
}
