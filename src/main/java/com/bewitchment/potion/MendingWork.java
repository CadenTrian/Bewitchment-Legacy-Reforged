package com.bewitchment.potion;

import net.minecraft.world.level.LevelHeightAccessor;

/** Mending owns a separate dimension-local queue and budget. */
public final class MendingWork extends SampledTerrainWork {
    public static final String ID = "bewitchment_mending_work";

    public MendingWork(LevelHeightAccessor height) {
        super(height);
    }
}
