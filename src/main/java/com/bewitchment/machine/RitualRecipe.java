package com.bewitchment.machine;

import com.google.gson.*;

import net.minecraft.core.*;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.RecipeMatcher;
import net.minecraftforge.registries.ForgeRegistryEntry;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;

/** Item/world rituals with one to three typed legacy circles. */
public final class RitualRecipe implements Recipe<SimpleContainer> {
    public static final RecipeType<RitualRecipe> TYPE = new RecipeType<>() {};
    private final ResourceLocation id;
    private final NonNullList<Ingredient> ingredients;
    private final ItemStack output;
    private final String signature;
    public final int seconds, startingPower, runningPower;
    private final int[] circles;
    public final RitualEffect effect;

    public RitualRecipe(
            ResourceLocation id,
            NonNullList<Ingredient> ingredients,
            ItemStack output,
            int seconds,
            int start,
            int running,
            int[] circles,
            RitualEffect effect) {
        if (effect == null
                || ingredients.isEmpty()
                || ingredients.size() > 10
                || ingredients.stream().anyMatch(i -> i == Ingredient.EMPTY)
                || (output.isEmpty() && effect == RitualEffect.ITEM)
                || (!output.isEmpty() && output.getCount() > output.getMaxStackSize())
                || (effect.consumesOnStart() && !output.isEmpty())
                || (effect == RitualEffect.TELEPORT
                        && (ingredients.size() != 1 || !output.isEmpty()))
                || (effect == RitualEffect.NATURES_BLESSING && !output.isEmpty())
                || ((effect == RitualEffect.CALL_OF_THE_WILD
                                || effect == RitualEffect.SPIRITUAL_RIFT
                                || effect == RitualEffect.WEDNESDAY)
                        && !output.isEmpty())
                || (effect.landscape() && !output.isEmpty())
                || (effect.continuous()
                        ? seconds != -1 || !output.isEmpty()
                        : effect.instant()
                                ? seconds != 0 || !output.isEmpty() || running != 0
                                : seconds < 1 || seconds > 3600)
                || start < 0
                || running < 0)
            throw new JsonSyntaxException("Invalid ritual duration, output or power");
        this.effect = effect;
        this.id = id;
        this.ingredients = NonNullList.create();
        this.ingredients.addAll(ingredients);
        this.output = output.copy();
        this.seconds = seconds;
        this.startingPower = start;
        this.runningPower = running;
        if (circles.length != 3 || circles[0] < 1 || circles[0] > 4)
            throw new JsonSyntaxException("A non-focal small circle is required");
        for (int i = 1; i < 3; i++)
            if (circles[i] != -1 && (circles[i] < 1 || circles[i] > 4))
                throw new JsonSyntaxException("Invalid outer circle type");
        if (circles[2] != -1 && circles[1] == -1)
            throw new JsonSyntaxException("Large circle requires medium circle");
        this.circles = circles.clone();
        if (effect.instant())
            for (int ring = 0; ring <= effect.drawingRing(); ring++)
                if (circles[ring] == -1)
                    throw new JsonSyntaxException(
                            "Drawing requires existing circles through the target ring");
        // Immutable recipe identity prevents a paid or already-consumed cast resuming as another
        // recipe after reload.
        signature =
                effect.id()
                        + ":"
                        + seconds
                        + ":"
                        + startingPower
                        + ":"
                        + runningPower
                        + ":"
                        + Arrays.toString(circles)
                        + ":"
                        + ingredients.stream().map(i -> i.toJson().toString()).toList()
                        + ":"
                        + output.save(new net.minecraft.nbt.CompoundTag());
    }

    public String signature() {
        return signature;
    }

    /**
     * 1.16 saved an ID and timer without a recipe signature. Bind it to our packaged definition
     * before checking the live datapack, so a replacement cannot inherit paid progress.
     */
    static String legacySignature(ResourceLocation id) {
        if (!id.getNamespace().equals("bewitchment") || !id.getPath().matches("ritual/[a-z_]+"))
            return "";
        try (var stream =
                RitualRecipe.class.getResourceAsStream(
                        "/data/bewitchment/recipes/" + id.getPath() + ".json")) {
            if (stream == null) return "";
            var json = GsonHelper.parse(new InputStreamReader(stream, StandardCharsets.UTF_8));
            return new Serializer().fromJson(id, json).signature();
        } catch (IOException | JsonParseException | IllegalArgumentException e) {
            return "";
        }
    }

    public int circleType(int ring) {
        return circles[ring];
    }

    /**
     * Consumed offerings may resume only as the same continuous effect, never as an item-producing
     * recipe.
     */
    public boolean acceptsRun(String consumedEffect) {
        return !effect.instant()
                && (effect.consumesOnStart()
                        ? effect.id().equals(consumedEffect)
                        : consumedEffect.isEmpty());
    }

    @Override
    public boolean matches(SimpleContainer inventory, Level world) {
        List<ItemStack> inputs = new ArrayList<>();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            if (stack.isEmpty()) continue;
            if (stack.getCount() != 1) return false;
            inputs.add(stack);
        }
        return inputs.size() == ingredients.size()
                && RecipeMatcher.findMatches(inputs, ingredients) != null;
    }

    @Override
    public ItemStack assemble(SimpleContainer inventory) {
        return output.copy();
    }

    @Override
    public ItemStack getResultItem() {
        return output.copy();
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> copy = NonNullList.create();
        copy.addAll(ingredients);
        return copy;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width > 0 && height > 0 && (long) width * height >= ingredients.size();
    }

    @Override
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModMachines.RITUAL_RECIPE.get();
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
            implements RecipeSerializer<RitualRecipe> {
        @Override
        public RitualRecipe fromJson(ResourceLocation id, JsonObject json) {
            int[] circles = {1, -1, -1};
            if (json.has("circles")) {
                if (json.has("circle"))
                    throw new JsonSyntaxException("Use circle or circles, not both");
                JsonArray array = GsonHelper.getAsJsonArray(json, "circles");
                if (array.size() < 1 || array.size() > 3)
                    throw new JsonSyntaxException("Expected one to three circle types");
                for (int i = 0; i < array.size(); i++) {
                    switch (array.get(i).getAsString()) {
                        case "normal":
                            circles[i] = 1;
                            break;
                        case "nether":
                            circles[i] = 2;
                            break;
                        case "ender":
                            circles[i] = 3;
                            break;
                        case "any":
                            circles[i] = 4;
                            break;
                        case "none":
                            circles[i] = -1;
                            break;
                        default:
                            throw new JsonSyntaxException("Unknown ritual circle type");
                    }
                }
            } else if (!GsonHelper.getAsString(json, "circle", "small_normal")
                    .equals("small_normal"))
                throw new JsonSyntaxException("Unknown circle shorthand");
            NonNullList<Ingredient> inputs = NonNullList.create();
            for (JsonElement input : GsonHelper.getAsJsonArray(json, "ingredients"))
                inputs.add(Ingredient.fromJson(input));
            RitualEffect effect =
                    RitualEffect.parse(GsonHelper.getAsString(json, "effect", "item"));
            ItemStack output =
                    json.has("result")
                            ? ShapedRecipe.itemStackFromJson(
                                    GsonHelper.getAsJsonObject(json, "result"))
                            : ItemStack.EMPTY;
            return new RitualRecipe(
                    id,
                    inputs,
                    output,
                    GsonHelper.getAsInt(json, "seconds"),
                    GsonHelper.getAsInt(json, "starting_power"),
                    GsonHelper.getAsInt(json, "running_power"),
                    circles,
                    effect);
        }

        @Override
        public RitualRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buffer) {
            int count = buffer.readVarInt();
            if (count < 1 || count > 10)
                throw new IllegalArgumentException("Invalid ritual ingredient count");
            NonNullList<Ingredient> inputs = NonNullList.create();
            for (int i = 0; i < count; i++) inputs.add(Ingredient.fromNetwork(buffer));
            ItemStack output = buffer.readItem();
            int seconds = buffer.readVarInt(),
                    start = buffer.readVarInt(),
                    running = buffer.readVarInt();
            int[] circles = {buffer.readInt(), buffer.readInt(), buffer.readInt()};
            return new RitualRecipe(
                    id,
                    inputs,
                    output,
                    seconds,
                    start,
                    running,
                    circles,
                    RitualEffect.parse(buffer.readUtf(32)));
        }

        @Override
        public void toNetwork(FriendlyByteBuf buffer, RitualRecipe recipe) {
            buffer.writeVarInt(recipe.ingredients.size());
            for (Ingredient ingredient : recipe.ingredients) ingredient.toNetwork(buffer);
            buffer.writeItem(recipe.output);
            buffer.writeVarInt(recipe.seconds);
            buffer.writeVarInt(recipe.startingPower);
            buffer.writeVarInt(recipe.runningPower);
            for (int circle : recipe.circles) buffer.writeInt(circle);
            buffer.writeUtf(recipe.effect.id());
        }
    }
}
