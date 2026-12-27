package com.bewitchment.block;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.ItemLike;
import java.util.function.Supplier;

public final class HerbCropBlock extends CropBlock {
    private final Supplier<? extends ItemLike> seeds;
    public HerbCropBlock(Supplier<? extends ItemLike> seeds) {
        super(Properties.copy(Blocks.WHEAT));
        this.seeds = seeds;
    }
    @Override protected ItemLike getBaseSeedId() { return seeds.get(); }
}
