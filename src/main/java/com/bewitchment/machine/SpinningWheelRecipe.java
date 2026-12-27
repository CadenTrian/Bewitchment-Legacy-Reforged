package com.bewitchment.machine;

import com.google.gson.*;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.util.GsonHelper;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.RecipeMatcher;
import net.minecraftforge.registries.ForgeRegistryEntry;
import java.util.*;

public final class SpinningWheelRecipe implements Recipe<SimpleContainer> {
    public static final RecipeType<SpinningWheelRecipe> TYPE = ModMachines.SPINNING_WHEEL_TYPE.get();
    private final ResourceLocation id;
    private final NonNullList<Ingredient> ingredients;
    private final List<ItemStack> outputs;
    public SpinningWheelRecipe(ResourceLocation id, NonNullList<Ingredient> ingredients, List<ItemStack> outputs) {
        if (ingredients.isEmpty() || ingredients.size() > 4 || outputs.isEmpty() || outputs.size() > 2)
            throw new JsonSyntaxException("Spinning wheel needs 1-4 ingredients and 1-2 outputs");
        for (ItemStack output : outputs) if (output.isEmpty() || output.getCount() > output.getMaxStackSize())
            throw new JsonSyntaxException("Invalid spinning_wheel output size");
        this.id = id; this.ingredients = ingredients; this.outputs = outputs;
    }
    @Override public boolean matches(SimpleContainer inventory, Level world) {
        List<ItemStack> inputs = new ArrayList<>();
        for (int i = 0; i < inventory.getContainerSize(); i++) if (!inventory.getItem(i).isEmpty()) inputs.add(inventory.getItem(i));
        return inputs.size() == ingredients.size() && RecipeMatcher.findMatches(inputs, ingredients) != null;
    }
    public List<ItemStack> getOutputs() {
        List<ItemStack> copy = new ArrayList<>(); for (ItemStack stack : outputs) copy.add(stack.copy()); return copy;
    }
    @Override public ItemStack assemble(SimpleContainer inventory) { return outputs.get(0).copy(); }
    @Override public ItemStack getResultItem() { return outputs.get(0); }
    @Override public NonNullList<Ingredient> getIngredients() { return ingredients; }
    @Override public boolean canCraftInDimensions(int width, int height) { return width * height >= ingredients.size(); }
    @Override public ResourceLocation getId() { return id; }
    @Override public RecipeSerializer<?> getSerializer() { return ModMachines.SPINNING_WHEEL_RECIPE.get(); }
    @Override public RecipeType<?> getType() { return TYPE; }
    @Override public boolean isSpecial() { return true; }
    public static final class Serializer extends ForgeRegistryEntry<RecipeSerializer<?>> implements RecipeSerializer<SpinningWheelRecipe> {
        @Override public SpinningWheelRecipe fromJson(ResourceLocation id, JsonObject json) {
            NonNullList<Ingredient> inputs = NonNullList.create();
            for (JsonElement input : GsonHelper.getAsJsonArray(json, "ingredients")) inputs.add(Ingredient.fromJson(input));
            List<ItemStack> outputs = new ArrayList<>();
            for (JsonElement output : GsonHelper.getAsJsonArray(json, "results")) outputs.add(ShapedRecipe.itemStackFromJson(output.getAsJsonObject()));
            return new SpinningWheelRecipe(id, inputs, outputs);
        }
        @Override public SpinningWheelRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buffer) {
            int count = buffer.readVarInt(); if (count < 1 || count > 4) throw new IllegalArgumentException("Invalid ingredient count");
            NonNullList<Ingredient> inputs = NonNullList.create();
            for (int i = 0; i < count; i++) inputs.add(Ingredient.fromNetwork(buffer));
            count = buffer.readVarInt(); if (count < 1 || count > 2) throw new IllegalArgumentException("Invalid output count");
            List<ItemStack> outputs = new ArrayList<>(); for (int i = 0; i < count; i++) outputs.add(buffer.readItem());
            return new SpinningWheelRecipe(id, inputs, outputs);
        }
        @Override public void toNetwork(FriendlyByteBuf buffer, SpinningWheelRecipe recipe) {
            buffer.writeVarInt(recipe.ingredients.size()); for (Ingredient input : recipe.ingredients) input.toNetwork(buffer);
            buffer.writeVarInt(recipe.outputs.size()); for (ItemStack output : recipe.outputs) buffer.writeItem(output);
        }
    }
}
