package com.bewitchment.item;

import net.minecraft.world.item.*;

/** Original creative-only testing reserve; finite power, not free accessory activation. */
public final class BastardsGrimoireItem extends GrimoireMagiaItem {
    public static final int RESERVE = 2147483646;
    @Override public int storageCapacity() { return RESERVE; }
    @Override public void addCreativeStacks(CreativeModeTab.Output output) {
        ItemStack stack = new ItemStack(this);
        setPower(stack, RESERVE);
        output.accept(stack); // Legacy added the same full stack twice; expose one unambiguous entry.
    }
}
