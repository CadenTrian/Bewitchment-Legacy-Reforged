package com.bewitchment.item;

import com.bewitchment.registry.ModItems;
import net.minecraft.block.Block;
import net.minecraft.item.Items;

public final class BottledHellfireItem extends BottledFireItem {
    public BottledHellfireItem(Block block) { super(block, new Properties().tab(ModItems.TAB).craftRemainder(Items.GLASS_BOTTLE)); }
    @Override public String getDescriptionId() { return "item.bewitchment.bottled_hellfire"; }
}
