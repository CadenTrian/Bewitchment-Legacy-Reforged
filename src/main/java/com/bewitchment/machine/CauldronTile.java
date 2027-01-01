package com.bewitchment.machine;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.block.WitchesCauldronBlock;
import com.bewitchment.registry.ModItems;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;

import java.util.*;

/** Water-based crafting and brewing, frozen bottle batches, and lava storage. */
public final class CauldronTile extends BlockEntity {
    private static final net.minecraft.tags.TagKey<Block> HEAT_SOURCES =
            BlockTags.create(
                    ResourceLocation.fromNamespaceAndPath("bewitchment", "cauldron_heat_sources"));
    private final List<ItemStack> ingredients = new ArrayList<>();
    private int heat, elapsed;
    private boolean failed, brewing;
    private final BrewBatch batch = new BrewBatch();
    private BlockPos altarPos;
    private long nextSearch;

    public CauldronTile(BlockPos pos, BlockState state) {
        super(ModMachines.CAULDRON.get(), pos, state);
    }

    public static void init() {
        BrewIngredients.init();
    }

    public int getHeat() {
        return heat;
    }

    public int getIngredientCount() {
        return ingredients.size();
    }

    public boolean isBrewing() {
        return brewing;
    }

    public int bottlesRemaining() {
        return batch.remaining();
    }

    public boolean isFailed() {
        return failed;
    }

    private boolean filled() {
        return getBlockState().getValue(WitchesCauldronBlock.FILLED);
    }

    public boolean isLava() {
        return filled() && getBlockState().getValue(WitchesCauldronBlock.LAVA);
    }

    public boolean fill() {
        return fill(false);
    }

    private boolean active() {
        return level instanceof ServerLevel
                && !isRemoved()
                && LoadedChunks.at(level, worldPosition)
                && level.getBlockEntity(worldPosition) == this;
    }

    public boolean fill(boolean lava) {
        return !filled() && ingredients.isEmpty() && setFluid(true, lava);
    }

    public boolean drainClean() {
        return filled() && ingredients.isEmpty() && !failed && empty();
    }

    private boolean empty() {
        return setFluid(false, false);
    }

    private boolean setFluid(boolean filled, boolean lava) {
        if (!active()) return false;
        BlockState next =
                getBlockState()
                        .setValue(WitchesCauldronBlock.FILLED, filled)
                        .setValue(WitchesCauldronBlock.LAVA, lava);
        if (!level.setBlock(worldPosition, next, 3) || !active() || !getBlockState().equals(next))
            return false;
        resetContents();
        setChanged();
        return true;
    }

    private void resetContents() {
        ingredients.clear();
        batch.clear();
        brewing = false;
        heat = 0;
        elapsed = 0;
        failed = false;
        altarPos = null;
        nextSearch = 0;
    }

    private boolean heated() {
        BlockState below = level.getBlockState(worldPosition.below());
        return below.is(HEAT_SOURCES)
                && (!below.hasProperty(BlockStateProperties.LIT)
                        || below.getValue(BlockStateProperties.LIT));
    }

    private boolean drawPower(int amount) {
        BlockEntity source =
                altarPos != null
                                && LoadedChunks.at(level, altarPos)
                                && AltarTile.inRange(altarPos, worldPosition)
                        ? level.getBlockEntity(altarPos)
                        : null;
        if (!(source instanceof AltarTile) || !((AltarTile) source).intact()) {
            altarPos = null;
            if (level.getGameTime() < nextSearch) return false;
            nextSearch = level.getGameTime() + 100;
            source = AltarTile.nearest((ServerLevel) level, worldPosition);
            if (source != null) altarPos = source.getBlockPos().immutable();
        }
        return source instanceof AltarTile && ((AltarTile) source).tryDrainMagic(amount);
    }

    public void tick() {
        if (!filled() || !active()) return;
        // Legacy contact uses the whole block, before this tick's heat update.
        for (net.minecraft.world.entity.LivingEntity living :
                level.getEntitiesOfClass(
                        net.minecraft.world.entity.LivingEntity.class, new AABB(worldPosition)))
            CauldronContact.apply(isLava(), heat, living);
        if (isLava()) {
            if (level.random.nextInt(100) == 0) {
                level.playSound(
                        null,
                        worldPosition,
                        SoundEvents.LAVA_POP,
                        SoundSource.BLOCKS,
                        .2F + level.random.nextFloat() * .2F,
                        .9F + level.random.nextFloat() * .15F);
                ((ServerLevel) level)
                        .sendParticles(
                                ParticleTypes.LAVA,
                                worldPosition.getX() + .5,
                                worldPosition.getY() + .6,
                                worldPosition.getZ() + .5,
                                1,
                                0,
                                0,
                                0,
                                0);
            }
            if (level.random.nextInt(200) == 0)
                level.playSound(
                        null,
                        worldPosition,
                        SoundEvents.LAVA_AMBIENT,
                        SoundSource.BLOCKS,
                        .2F + level.random.nextFloat() * .2F,
                        .9F + level.random.nextFloat() * .15F);
            return;
        }
        if (level.getGameTime() % 20 == 0) {
            int previousHeat = heat;
            boolean charging = !ingredients.isEmpty() && !failed;
            heat = heated() ? Math.min(5, heat + 1) : Math.max(0, heat - 1);
            if (charging && ((!brewing && ++elapsed >= 20) || !drawPower(16 * ingredients.size())))
                failed = true;
            if (heat >= 5)
                ((ServerLevel) level)
                        .sendParticles(
                                failed ? ParticleTypes.SMOKE : ParticleTypes.BUBBLE_POP,
                                worldPosition.getX() + 0.5,
                                worldPosition.getY() + 0.62,
                                worldPosition.getZ() + 0.5,
                                3,
                                0.2,
                                0.02,
                                0.2,
                                0);
            if (heat != previousHeat || charging) setChanged();
        }
        if (heat < 5 || level.getGameTime() % 5 != 0) return;
        AABB zone =
                new AABB(
                        worldPosition.getX() + 0.13,
                        worldPosition.getY(),
                        worldPosition.getZ() + 0.13,
                        worldPosition.getX() + 0.87,
                        worldPosition.getY() + 0.7,
                        worldPosition.getZ() + 0.87);
        for (ItemEntity entity : level.getEntitiesOfClass(ItemEntity.class, zone)) {
            if (!entity.isAlive() || entity.getItem().isEmpty()) continue;
            ItemStack stack = entity.getItem();
            if (stack.getItem() == ModItems.WOOD_ASH.get()) {
                if (empty()) consume(entity);
                return;
            }
            if (failed || batch.started() || ingredients.size() >= 10) continue;
            if (brewing && !BrewIngredients.supported(stack)) continue;
            if (ingredients.isEmpty()
                    && BrewIngredients.id(stack).equals("bewitchment:mandrake_root"))
                brewing = true;
            boolean powered = drawPower(16 * ingredients.size());
            ItemStack input = stack.copy();
            input.setCount(1);
            ingredients.add(input);
            consume(entity);
            setChanged();
            if (!powered) {
                failed = true;
                return;
            }
            if (brewing) {
                ItemStack returned = BrewIngredients.returned(input);
                if (!returned.isEmpty()) Block.popResource(level, worldPosition.above(), returned);
                return;
            }
            SimpleContainer inventory = new SimpleContainer(ingredients.toArray(new ItemStack[0]));
            CauldronRecipe recipe =
                    level.getRecipeManager()
                            .getRecipeFor(CauldronRecipe.TYPE, inventory, level)
                            .orElse(null);
            if (recipe != null) {
                List<ItemStack> outputs = recipe.getOutputs();
                // Clear state before publishing outputs so none can be reabsorbed.
                if (!empty()) return;
                for (ItemStack output : outputs) {
                    ItemEntity result =
                            new ItemEntity(
                                    level,
                                    worldPosition.getX() + 0.5,
                                    worldPosition.getY() + 1,
                                    worldPosition.getZ() + 0.5,
                                    output);
                    result.setDeltaMovement(0, 0.15, 0);
                    result.setDefaultPickUpDelay();
                    level.addFreshEntity(result);
                }
                level.playSound(
                        null,
                        worldPosition,
                        SoundEvents.BREWING_STAND_BREW,
                        SoundSource.BLOCKS,
                        1,
                        1);
            }
            return;
        }
    }

    private boolean bottling;

    public ItemStack bottle(ServerPlayer player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (player.level() != level
                || !player.isAlive()
                || player.isSpectator()
                || !held.is(Items.GLASS_BOTTLE)) return ItemStack.EMPTY;
        if (bottling || !active() || !filled() || isLava() || !brewing || failed || heat < 5)
            return ItemStack.EMPTY;
        bottling = true;
        try {
            if (!batch.started()) {
                // A data-pack reload may remove a tag-based ingredient while the batch is waiting.
                if (ingredients.stream().anyMatch(item -> !BrewIngredients.supported(item))) {
                    failed = true;
                    setChanged();
                    return ItemStack.EMPTY;
                }
                CompoundTag before = saveWithoutMetadata();
                BlockState state = getBlockState();
                ItemStack bottle = held.copy();
                List<ItemStack> snapshot = ingredients.stream().map(ItemStack::copy).toList();
                BrewBonuses bonus = BrewBonuses.forPlayer(player);
                BrewHooks.Prepared prepared =
                        BrewHooks.prepare(this, player, snapshot, bonus.alchemist, bonus.leonards);
                // Listeners may replace the tile or change its contents. Preserve their changes,
                // never overwrite them.
                if (prepared == null
                        || !active()
                        || !state.equals(getBlockState())
                        || player.level() != level
                        || !player.isAlive()
                        || player.isSpectator()
                        || player.getItemInHand(hand) != held
                        || !ItemStack.matches(held, bottle)
                        || !before.equals(saveWithoutMetadata())) return ItemStack.EMPTY;
                batch.start(prepared.potion, prepared.bottles);
            }
            if (batch.remaining() == 1) {
                ItemStack last = batch.peek();
                return empty() ? last : ItemStack.EMPTY;
            }
            ItemStack result = batch.take();
            setChanged();
            return result;
        } finally {
            bottling = false;
        }
    }

    private static void consume(ItemEntity entity) {
        ItemStack rest = entity.getItem().copy();
        rest.shrink(1);
        if (rest.isEmpty()) entity.discard();
        else entity.setItem(rest);
    }

    public void dropContents() {
        if (level == null || level.isClientSide) return;
        List<ItemStack> drops = brewing ? List.of() : List.copyOf(ingredients);
        resetContents();
        setChanged();
        for (ItemStack stack : drops) Block.popResource(level, worldPosition, stack);
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        ListTag list = new ListTag();
        for (ItemStack stack : ingredients) list.add(stack.save(new CompoundTag()));
        tag.put("Ingredients", list);
        tag.putInt("Heat", heat);
        tag.putInt("Elapsed", elapsed);
        tag.putBoolean("Failed", failed);
        tag.putBoolean("Brewing", brewing);
        tag.put("BrewBatch", batch.save());
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        resetContents();
        if (!filled() || isLava()) return;
        ListTag list = tag.getList("Ingredients", Tag.TAG_COMPOUND);
        boolean valid =
                !tag.contains("Ingredients")
                        || (tag.contains("Ingredients", Tag.TAG_LIST)
                                && tag.get("Ingredients").equals(list)
                                && list.size() <= 10);
        for (int i = 0; i < Math.min(10, list.size()); i++) {
            ItemStack stack = ItemStack.of(list.getCompound(i));
            if (stack.getCount() != 1) valid = false;
            if (!stack.isEmpty()) {
                stack.setCount(1);
                ingredients.add(stack);
            }
        }
        brewing = tag.getBoolean("Brewing");
        if (tag.contains("BrewBatch")) {
            if (!tag.contains("BrewBatch", Tag.TAG_COMPOUND)
                    || !batch.load(tag.getCompound("BrewBatch"))) valid = false;
        }
        if (brewing) {
            if (ingredients.isEmpty()
                    || !BrewIngredients.id(ingredients.get(0)).equals("bewitchment:mandrake_root"))
                valid = false;
            // Once bottled, the saved potion no longer depends on current data-pack tags.
            if (!batch.started()
                    && ingredients.stream().anyMatch(item -> !BrewIngredients.supported(item)))
                valid = false;
        } else if (batch.started()) {
            valid = false;
        }
        heat = Math.max(0, Math.min(5, tag.getInt("Heat")));
        elapsed = Math.max(0, Math.min(20, tag.getInt("Elapsed")));
        failed = tag.getBoolean("Failed") || !valid;
        if (failed) batch.clear();
    }
}
