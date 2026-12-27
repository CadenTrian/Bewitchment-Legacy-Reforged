package com.bewitchment.entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
public final class RavenEntity extends LegacyBirdEntity {
    public RavenEntity(EntityType<? extends RavenEntity> type,Level world){super(type,world);}
    @Override protected boolean owl(){return false;}
}
