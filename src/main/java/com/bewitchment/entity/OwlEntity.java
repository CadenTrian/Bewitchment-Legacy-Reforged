package com.bewitchment.entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
public final class OwlEntity extends LegacyBirdEntity {
    public OwlEntity(EntityType<? extends OwlEntity> type,Level world){super(type,world);}
    @Override protected boolean owl(){return true;}
}
