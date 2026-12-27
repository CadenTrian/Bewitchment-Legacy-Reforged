package com.bewitchment.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TranslatableComponent;
import javax.annotation.Nullable;
import java.util.List;

/** Creative altar power source with the legacy bedrock properties. */
public final class BlessedStoneBlock extends Block {
    public BlessedStoneBlock() { super(Properties.copy(Blocks.BEDROCK).noDrops()); }
    @Override public void appendHoverText(ItemStack stack, @Nullable BlockGetter world, List<Component> lines, TooltipFlag flag) {
        super.appendHoverText(stack, world, lines, flag);
        lines.add(new TranslatableComponent("tooltip.bewitchment.blessed_stone"));
    }
}
