package com.bewitchment.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/** Legacy demoness variant; combat, merchant state and skin persistence are shared with demons. */
public final class DemonessEntity extends DemonEntity {
    public DemonessEntity(EntityType<? extends DemonessEntity> type, Level world) {
        super(type, world);
    }
}
