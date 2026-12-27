package com.bewitchment.potion;

import net.minecraft.world.level.LevelHeightAccessor;

/** Keeps the existing Ruin save identity while sharing the sampled scan implementation. */
public final class RuinWork extends SampledTerrainWork {
    public static final String ID = "bewitchment_ruin_work";

    public RuinWork(LevelHeightAccessor height) {
        super(height);
    }
}
