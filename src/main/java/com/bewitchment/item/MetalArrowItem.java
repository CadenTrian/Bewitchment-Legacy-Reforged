package com.bewitchment.item;

import com.bewitchment.entity.MetalArrowEntity;
import com.bewitchment.registry.ModItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;

public final class MetalArrowItem extends ArrowItem {
    private final boolean coldIron;
    public MetalArrowItem(boolean coldIron) { super(new Properties().tab(ModItems.TAB)); this.coldIron = coldIron; }
    @Override public AbstractArrow createArrow(Level world, ItemStack stack, LivingEntity shooter) { return new MetalArrowEntity(world, shooter, coldIron); }
}
