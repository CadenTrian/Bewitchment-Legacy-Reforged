package com.bewitchment.machine;

import com.google.gson.*;

import net.minecraft.core.NonNullList;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.RecipeMatcher;
import net.minecraftforge.registries.ForgeRegistryEntry;

import java.util.*;

public final class CauldronRecipe implements Recipe<SimpleContainer> {
    public static final RecipeType<CauldronRecipe> TYPE = new RecipeType<>() {};
    private final ResourceLocation id;
    private final NonNullList<Ingredient> ingredients;
    private final List<ItemStack> outputs;

    public CauldronRecipe(
            ResourceLocation id, NonNullList<Ingredient> ingredients, List<ItemStack> outputs) {
        if (ingredients.isEmpty()
                || ingredients.size() > 10
                || ingredients.contains(Ingredient.EMPTY)
                || outputs.isEmpty()
                || outputs.size() > 3)
            throw new JsonSyntaxException("Cauldron needs 1-10 ingredients and 1-3 outputs");
        for (ItemStack output : outputs)
            if (output.isEmpty() || output.getCount() > output.getMaxStackSize())
                throw new JsonSyntaxException("Invalid cauldron output size");
        this.id = id;
        this.ingredients = NonNullList.create();
        this.ingredients.addAll(ingredients);
        this.outputs = outputs.stream().map(ItemStack::copy).toList();
    }

    @Override
    public boolean matches(SimpleContainer inventory, Level world) {
        List<ItemStack> inputs = new ArrayList<>();
        for (int i = 0; i < inventory.getContainerSize(); i++)
            if (!inventory.getItem(i).isEmpty()) inputs.add(inventory.getItem(i));
        return inputs.size() == ingredients.size()
                && RecipeMatcher.findMatches(inputs, ingredients) != null;
    }

    public List<ItemStack> getOutputs() {
        List<ItemStack> copy = new ArrayList<>();
        for (ItemStack stack : outputs) copy.add(stack.copy());
        return copy;
    }

    @Override
    public ItemStack assemble(SimpleContainer inventory) {
        return outputs.get(0).copy();
    }

    @Override
    public ItemStack getResultItem() {
        return outputs.get(0).copy();
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return ingredients;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= ingredients.size();
    }

    @Override
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModMachines.CAULDRON_RECIPE.get();
    }

    @Override
    public RecipeType<?> getType() {
        return TYPE;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    public static final class Serializer extends ForgeRegistryEntry<RecipeSerializer<?>>
            implements RecipeSerializer<CauldronRecipe> {
        @Override
        public CauldronRecipe fromJson(ResourceLocation id, JsonObject json) {
            NonNullList<Ingredient> inputs = NonNullList.create();
            for (JsonElement input : GsonHelper.getAsJsonArray(json, "ingredients"))
                inputs.add(Ingredient.fromJson(input));
            List<ItemStack> outputs = new ArrayList<>();
            for (JsonElement output : GsonHelper.getAsJsonArray(json, "results"))
                outputs.add(ShapedRecipe.itemStackFromJson(output.getAsJsonObject()));
            return new CauldronRecipe(id, inputs, outputs);
        }

        @Override
        public CauldronRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buffer) {
            int count = buffer.readVarInt();
            if (count < 1 || count > 10)
                throw new IllegalArgumentException("Invalid ingredient count");
            NonNullList<Ingredient> inputs = NonNullList.create();
            for (int i = 0; i < count; i++) inputs.add(Ingredient.fromNetwork(buffer));
            count = buffer.readVarInt();
            if (count < 1 || count > 3) throw new IllegalArgumentException("Invalid output count");
            List<ItemStack> outputs = new ArrayList<>();
            for (int i = 0; i < count; i++) outputs.add(buffer.readItem());
            return new CauldronRecipe(id, inputs, outputs);
        }

        @Override
        public void toNetwork(FriendlyByteBuf buffer, CauldronRecipe recipe) {
            buffer.writeVarInt(recipe.ingredients.size());
            for (Ingredient input : recipe.ingredients) input.toNetwork(buffer);
            buffer.writeVarInt(recipe.outputs.size());
            for (ItemStack output : recipe.outputs) buffer.writeItem(output);
        }
    }
}
