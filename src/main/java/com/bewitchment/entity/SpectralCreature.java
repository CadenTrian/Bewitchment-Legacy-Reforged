package com.bewitchment.entity;

/** Temporary summons cannot yield bonus drops even when Forge fires LivingDropsEvent. */
public interface SpectralCreature {
    boolean spectral();
}
