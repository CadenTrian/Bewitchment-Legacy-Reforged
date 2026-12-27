package com.bewitchment.registry;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;
import com.bewitchment.item.ChalkItem;
public final class ModRituals {
    public static final RegistryObject<Block> GLYPH=ModBlocks.BLOCKS.register("glyph",com.bewitchment.block.GlyphBlock::new);
    public static final RegistryObject<Item> RITUAL_CHALK=ModItems.ITEMS.register("ritual_chalk",()->new ChalkItem(1));
    public static final RegistryObject<Item> FIERY_CHALK=ModItems.ITEMS.register("fiery_chalk",()->new ChalkItem(2));
    public static final RegistryObject<Item> PHASING_CHALK=ModItems.ITEMS.register("phasing_chalk",()->new ChalkItem(3));
    public static final RegistryObject<Item> FOCAL_CHALK=ModItems.ITEMS.register("focal_chalk",()->new ChalkItem(0));
    public static void init() {}
    private ModRituals() {}
}

