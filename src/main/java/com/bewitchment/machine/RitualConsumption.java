package com.bewitchment.machine;

import net.minecraft.nbt.CompoundTag;

/** Records the effect that already consumed its offerings, including Hungry Flames. */
public final class RitualConsumption {
    private String effect = "";

    public boolean consumed() {
        return !effect.isEmpty();
    }

    public void reset() {
        effect = "";
    }

    public void start(RitualRecipe recipe, RitualInventory inventory) {
        effect = recipe.effect.consumesOnStart() ? recipe.effect.id() : "";
        if (consumed()) inventory.takeAll();
    }

    public boolean accepts(RitualRecipe recipe) {
        return recipe.acceptsRun(effect);
    }

    public void save(CompoundTag tag, boolean active) {
        if (active && consumed()) tag.putString("ConsumedEffect", effect);
        else tag.remove("ConsumedEffect");
    }

    public void load(CompoundTag tag, boolean active) {
        effect = active ? tag.getString("ConsumedEffect") : "";
    }
}
