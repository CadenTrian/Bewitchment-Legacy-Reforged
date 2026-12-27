package com.bewitchment.registry;
import com.bewitchment.item.LegacyAccessoryItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;
public final class ModAccessories {
    public static final java.util.Map<LegacyAccessoryItem.Kind,RegistryObject<Item>> ITEMS=new java.util.EnumMap<>(LegacyAccessoryItem.Kind.class);
    static {for(var kind:LegacyAccessoryItem.Kind.values())ITEMS.put(kind,ModItems.ITEMS.register(kind.id,()->kind==LegacyAccessoryItem.Kind.GIRDLE?new com.bewitchment.item.DryadGirdleItem():new LegacyAccessoryItem(kind)));}
    public static void init(){}
    private ModAccessories(){}
}

