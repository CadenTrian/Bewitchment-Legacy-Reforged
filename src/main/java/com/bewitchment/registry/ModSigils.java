package com.bewitchment.registry;

import com.bewitchment.item.ChestSigilItem;
import com.bewitchment.machine.*;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;
import java.util.EnumMap;

public final class ModSigils {
    public static final EnumMap<SigilKind, RegistryObject<Item>> ITEMS = new EnumMap<>(SigilKind.class);
    static {
        for (SigilKind kind : SigilKind.values()) if (SigilEffects.supported(kind))
            ITEMS.put(kind, ModItems.ITEMS.register(kind.id().substring("bewitchment:".length()), () -> new ChestSigilItem(kind)));
    }
    public static void init() {}
    private ModSigils() {}
}
