package com.bewitchment.machine;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.util.GsonHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistryEntry;

public final class OvenRecipe implements Recipe<SimpleContainer> {
    public static final RecipeType<OvenRecipe> TYPE = ModMachines.OVEN_TYPE.get();
    private final ResourceLocation id;
    private final Ingredient ingredient;
    private final ItemStack output, byproduct;
    public final float chance;
    public final boolean requiresJar;

    public OvenRecipe(ResourceLocation id, Ingredient ingredient, ItemStack output, ItemStack byproduct, float chance, boolean requiresJar) {
        if (!Float.isFinite(chance) || chance < 0 || chance > 1) throw new JsonSyntaxException("Oven chance must be between 0 and 1");
        if (output.isEmpty() || output.getCount() > output.getMaxStackSize()
                || byproduct.getCount() > byproduct.getMaxStackSize()) throw new JsonSyntaxException("Invalid oven output size");
        this.id = id; this.ingredient = ingredient; this.output = output.copy(); this.byproduct = byproduct.copy();
        this.chance = chance; this.requiresJar = requiresJar;
    }
    @Override public boolean matches(SimpleContainer inventory, Level world) { return ingredient.test(inventory.getItem(0)); }
    @Override public ItemStack assemble(SimpleContainer inventory) { return output.copy(); }
    public ItemStack getByproduct() { return byproduct.copy(); }
    @Override public boolean canCraftInDimensions(int width, int height) { return true; }
    @Override public ItemStack getResultItem() { return output; }
    @Override public ResourceLocation getId() { return id; }
    @Override public RecipeSerializer<?> getSerializer() { return ModMachines.OVEN_RECIPE.get(); }
    @Override public RecipeType<?> getType() { return TYPE; }
    @Override public boolean isSpecial() { return true; }

    public static final class Serializer extends ForgeRegistryEntry<RecipeSerializer<?>> implements RecipeSerializer<OvenRecipe> {
        @Override public OvenRecipe fromJson(ResourceLocation id, JsonObject json) {
            return new OvenRecipe(id, Ingredient.fromJson(json.get("ingredient")), ShapedRecipe.itemStackFromJson(GsonHelper.getAsJsonObject(json, "result")),
                    json.has("byproduct") ? ShapedRecipe.itemStackFromJson(GsonHelper.getAsJsonObject(json, "byproduct")) : ItemStack.EMPTY,
                    GsonHelper.getAsFloat(json, "chance", 0), GsonHelper.getAsBoolean(json, "requires_jar", true));
        }
        @Override public OvenRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buffer) {
            return new OvenRecipe(id, Ingredient.fromNetwork(buffer), buffer.readItem(), buffer.readItem(), buffer.readFloat(), buffer.readBoolean());
        }
        @Override public void toNetwork(FriendlyByteBuf buffer, OvenRecipe recipe) {
            recipe.ingredient.toNetwork(buffer); buffer.writeItem(recipe.output); buffer.writeItem(recipe.byproduct);
            buffer.writeFloat(recipe.chance); buffer.writeBoolean(recipe.requiresJar);
        }
    }
}
