package com.bewitchment.item;

import net.minecraft.world.level.block.Block;

public final class BottledFrostfireItem extends BottledFireItem {
    public BottledFrostfireItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public String getDescriptionId() {
        return "item.bewitchment.bottled_frostfire";
    }
}
