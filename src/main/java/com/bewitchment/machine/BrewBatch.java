package com.bewitchment.machine;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;

/** First extraction freezes output and allowance; no changes can refill a partly bottled batch. */
public final class BrewBatch {
    private ItemStack potion = ItemStack.EMPTY;
    private int remaining;

    public boolean started() {
        return !potion.isEmpty();
    }

    public int remaining() {
        return remaining;
    }

    public void start(BrewPlan plan) {
        start(plan.potion(), plan.bottles);
    }

    public void start(ItemStack output, int bottles) {
        if (started()) throw new IllegalStateException("Already bottled");
        if (!BrewHooks.valid(output, bottles))
            throw new IllegalArgumentException("Invalid brew output");
        potion = output.copy();
        potion.getOrCreateTag().putBoolean("bewitchment_brew", true);
        remaining = bottles;
    }

    ItemStack peek() {
        return remaining > 0 ? potion.copy() : ItemStack.EMPTY;
    }

    public ItemStack take() {
        ItemStack result = peek();
        if (!result.isEmpty()) --remaining;
        return result;
    }

    public void clear() {
        potion = ItemStack.EMPTY;
        remaining = 0;
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("remaining", remaining);
        if (started()) tag.put("potion", potion.save(new CompoundTag()));
        return tag;
    }

    public boolean load(CompoundTag tag) {
        clear();
        if (tag.contains("remaining") && !tag.contains("remaining", Tag.TAG_INT)) return false;
        if (!tag.contains("potion")) return tag.getInt("remaining") == 0;
        if (!tag.contains("potion", Tag.TAG_COMPOUND)) return false;
        ItemStack stored = ItemStack.of(tag.getCompound("potion"));
        int count = tag.getInt("remaining");
        if (!BrewHooks.valid(stored, count)
                || !stored.hasTag()
                || !stored.getTag().getBoolean("bewitchment_brew")) return false;
        potion = stored.copy();
        remaining = count;
        return true;
    }
}
