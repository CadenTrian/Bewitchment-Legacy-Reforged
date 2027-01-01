package com.bewitchment.item;

import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.item.ItemEntity;

/** The pickup target and throwing player are independent in 1.20.1. */
public final class DroppedItemOwnership {
    @Nullable
    public static UUID pickupTarget(ItemEntity item) {
        return readId(item, "Owner");
    }

    @Nullable
    public static UUID thrower(ItemEntity item) {
        return readId(item, "Thrower");
    }

    @Nullable
    private static UUID readId(ItemEntity item, String key) {
        // getOwner() resolves only the thrower in this level. Neither raw UUID has a getter.
        CompoundTag data = new CompoundTag();
        item.addAdditionalSaveData(data);
        return data.hasUUID(key) ? data.getUUID(key) : null;
    }

    private DroppedItemOwnership() {}
}
