package com.bewitchment.block;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.IBlockReader;
import javax.annotation.Nullable;
import java.util.List;

/** Creative altar power source, retaining the legacy bedrock properties. */
public final class BlessedStoneBlock extends Block {
    public BlessedStoneBlock() { super(Properties.copy(Blocks.BEDROCK).noDrops()); }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable IBlockReader world, List<ITextComponent> lines, ITooltipFlag flag) {
        super.appendHoverText(stack, world, lines, flag);
        lines.add(new TranslationTextComponent("tooltip.bewitchment.blessed_stone"));
    }
}
