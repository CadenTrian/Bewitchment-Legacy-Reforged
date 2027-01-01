package com.bewitchment.machine;

import com.bewitchment.world.LoadedChunks;
import net.minecraft.network.chat.Component;
import com.bewitchment.block.GlyphBlock;
import com.bewitchment.combat.AccessoryEffects;
import com.bewitchment.combat.PlayerCurses;
import com.bewitchment.item.LegacyAccessoryItem;
import com.bewitchment.registry.ModRituals;
import com.bewitchment.registry.ModSounds;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Comparator;
import java.util.UUID;

/** The focal glyph owns a paid cast or one saved terrain job, never both. */
public final class GlyphTile extends BlockEntity {
    public final RitualInventory inventory = new RitualInventory(this::offeringsChanged);
    private final RitualClock clock = new RitualClock();
    private final RitualConsumption consumption = new RitualConsumption();
    private ResourceLocation active;
    private UUID caster;
    private String signature = "";
    private LandscapeRitual landscape;
    private NatureBlessing blessing;
    private boolean busy;

    public GlyphTile(BlockPos pos, BlockState state) {
        super(ModMachines.GLYPH.get(), pos, state);
    }

    public boolean running() {
        return active != null || landscape != null || blessing != null;
    }

    private UUID owner() {
        return landscape != null ? landscape.owner() : blessing != null ? blessing.owner() : caster;
    }

    private static void message(Player player, String key) {
        player.displayClientMessage(Component.translatable("ritual.bewitchment." + key), true);
    }

    private boolean permitted(Player player) {
        return !isRemoved()
                && player != null
                && player.level() == level
                && player.isAlive()
                && !player.isSpectator()
                && player.getAbilities().mayBuild
                && level.mayInteract(player, worldPosition);
    }

    public void interact(Player player) {
        if (!(level instanceof ServerLevel server)
                || busy
                || !permitted(player)
                || player.distanceToSqr(
                                worldPosition.getX() + .5,
                                worldPosition.getY() + .5,
                                worldPosition.getZ() + .5)
                        > 64) return;
        busy = true;
        try {
            if (running()) {
                if (player.isShiftKeyDown() && player.getUUID().equals(owner())) {
                    String key =
                            landscape != null
                                    ? "landscape_stopped"
                                    : blessing != null
                                            ? "blessing_stopped"
                                            : consumption.consumed()
                                                    ? "consumed_cancelled"
                                                    : "cancelled";
                    cancel();
                    message(player, key);
                } else message(player, "running");
                return;
            }
            if (player.isShiftKeyDown()) {
                for (int slot = inventory.getSlots() - 1; slot >= 0; slot--) {
                    if (inventory.getStackInSlot(slot).isEmpty()) continue;
                    Block.popResource(level, worldPosition, inventory.extractItem(slot, 1, false));
                    break;
                }
                return;
            }
            ItemStack held = player.getMainHandItem();
            if (!held.isEmpty()) {
                for (int slot = 0; slot < inventory.getSlots(); slot++) {
                    if (!inventory.getStackInSlot(slot).isEmpty()) continue;
                    ItemStack offered = held.copy();
                    offered.setCount(1);
                    if (inventory.insertItem(slot, offered, false).isEmpty()) held.shrink(1);
                    return;
                }
                message(player, "full");
                return;
            }
            activate(server, player, null);
        } finally {
            busy = false;
        }
    }

    public void onSacrifice(Player player) {
        onSacrifice(player, RitualEffect.CONJURE_BAPHOMET);
    }

    /**
     * A nearby death can start its matching conjuration but cannot withdraw, insert or cancel
     * anything.
     */
    public void onSacrifice(Player player, RitualEffect effect) {
        if (effect != RitualEffect.CONJURE_IMP
                && effect != RitualEffect.CONJURE_DEMON
                && effect != RitualEffect.CONJURE_LEONARD
                && effect != RitualEffect.CONJURE_BAPHOMET) return;
        if (!(level instanceof ServerLevel server) || busy || running() || !permitted(player))
            return;
        busy = true;
        try {
            activate(server, player, effect);
        } finally {
            busy = false;
        }
    }

    private SimpleContainer inputs() {
        SimpleContainer inputs = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i < inventory.getSlots(); i++)
            inputs.setItem(i, inventory.getStackInSlot(i).copy());
        return inputs;
    }

    private boolean circle(RitualRecipe recipe) {
        for (int ring = 0; ring < 3; ring++) {
            int required = recipe.circleType(ring);
            if (required != -1
                    && !RitualCircle.matches(
                            ring,
                            worldPosition,
                            pos ->
                                    LoadedChunks.at(level, pos)
                                            && level.getBlockState(pos).is(ModRituals.GLYPH.get())
                                            && RitualCircle.accepts(
                                                    required,
                                                    level.getBlockState(pos)
                                                            .getValue(GlyphBlock.TYPE))))
                return false;
        }
        return true;
    }

    private void activate(ServerLevel world, Player player, RitualEffect sacrifice) {
        if (RitualInhibition.blocked(player)) {
            if (sacrifice == null) message(player, "inhibited");
            return;
        }
        SimpleContainer matrix = inputs();
        var candidates =
                world.getRecipeManager().getRecipesFor(RitualRecipe.TYPE, matrix, world).stream()
                        .filter(recipe -> sacrifice == null || recipe.effect == sacrifice)
                        .sorted(Comparator.comparing(recipe -> recipe.getId().toString()))
                        .toList();
        for (var recipe : candidates) {
            if (!circle(recipe)) continue;
            if (recipe.effect.instant()) draw(world, player, recipe);
            else start(world, player, recipe, matrix);
            return;
        }
        if (sacrifice == null) message(player, candidates.isEmpty() ? "ingredients" : "circle");
    }

    private void draw(ServerLevel world, Player player, RitualRecipe recipe) {
        var result =
                RitualDrawingExecution.execute(recipe, inventory, world, worldPosition, player);
        message(
                player,
                switch (result) {
                    case FINISHED -> "finished";
                    case POWER -> "power";
                    case CHALK -> "drawing";
                    case DRAWING_FAILED -> "drawing_failed";
                    case DENIED -> "inhibited";
                    case CIRCLE -> "circle";
                    case INGREDIENTS -> "ingredients";
                });
        if (result == RitualDrawingExecution.Result.FINISHED)
            world.playSound(
                    null, worldPosition, ModSounds.CHALK_SCRIBBLE.get(), SoundSource.BLOCKS, 1, 1);
    }

    private void start(
            ServerLevel world, Player player, RitualRecipe recipe, SimpleContainer matrix) {
        RitualEffect effect = recipe.effect;
        String failure = effect.failure(world);
        if (failure != null) {
            message(player, failure);
            return;
        }
        if (effect.landscape()
                && LandscapeRitual.resolve(world, LandscapeRitual.target(effect, matrix)) == null) {
            message(player, "landscape_target");
            return;
        }
        if (effect == RitualEffect.TELEPORT
                && RitualTeleport.prepare(world, worldPosition, matrix) == null) {
            message(player, "teleport_blocked");
            return;
        }
        if (effect.conjuration()) {
            var preview = RitualConjuration.prepare(effect, world, worldPosition);
            if (preview == null) {
                message(player, "conjuration_blocked");
                return;
            }
            preview.discard();
        }
        int cost =
                RitualPower.startingCost(
                        recipe.startingPower,
                        AccessoryEffects.wearing(player, LegacyAccessoryItem.Kind.HECATE));
        if (!RitualPower.pay(world, worldPosition, player, cost)) {
            message(player, "power");
            return;
        }
        active = recipe.getId();
        caster = player.getUUID();
        signature = recipe.signature();
        clock.reset();
        consumption.start(recipe, inventory);
        setChanged();
        world.playSound(null, worldPosition, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 1, 1);
        message(player, consumption.consumed() ? "consumed_started" : "started");
    }

    private void clearCast() {
        active = null;
        caster = null;
        signature = "";
        consumption.reset();
        clock.reset();
    }

    /**
     * Unspent offerings remain available for retrieval or retry. Consumed casts never recreate
     * them.
     */
    public void cancel() {
        if (landscape != null) landscape.stop();
        if (blessing != null) blessing.stop();
        landscape = null;
        blessing = null;
        clearCast();
        setChanged();
    }

    public void tick() {
        if (level instanceof ServerLevel && running()) advance(level.getPlayerByUUID(owner()));
    }

    /** Server ticker and verification entry point. Never accept a substitute caster. */
    public void advance(Player player) {
        if (!(level instanceof ServerLevel world) || busy || !running() || isRemoved()) return;
        busy = true;
        try {
            if (active == null) {
                // Long-running terrain work pauses while the owner is offline or cannot edit the
                // area.
                if (!permitted(player) || !player.getUUID().equals(owner())) return;
                advanceTerrain(world, player);
                return;
            }
            var raw = world.getRecipeManager().byKey(active).orElse(null);
            if (!permitted(player)
                    || !player.getUUID().equals(caster)
                    || RitualInhibition.blocked(player)
                    || !(raw instanceof RitualRecipe recipe)
                    || !signature.equals(recipe.signature())
                    || !consumption.accepts(recipe)
                    || !circle(recipe)
                    || (consumption.consumed()
                            ? !inputs().isEmpty()
                            : !recipe.matches(inputs(), world))
                    // Day/night and Wednesday are activation rules. A paid cast can finish across
                    // midnight.
                    || recipe.effect.continuous() && recipe.effect.failure(world) != null
                    || clock.ticks() >= (recipe.effect.continuous() ? 20 : recipe.seconds * 20)) {
                cancel();
                return;
            }
            var step =
                    recipe.effect.continuous()
                            ? clock.advanceContinuous(
                                    recipe.runningPower,
                                    cost -> RitualPower.pay(world, worldPosition, player, cost))
                            : clock.advance(
                                    recipe.seconds,
                                    recipe.runningPower,
                                    cost -> RitualPower.pay(world, worldPosition, player, cost));
            setChanged();
            if (step == RitualClock.Step.NO_POWER) {
                message(player, consumption.consumed() ? "consumed_power" : "power");
                cancel();
                return;
            }
            pulse(world, recipe.effect);
            if (step != RitualClock.Step.WAITING)
                world.sendParticles(
                        ParticleTypes.END_ROD,
                        worldPosition.getX() + .5,
                        worldPosition.getY() + .2,
                        worldPosition.getZ() + .5,
                        2,
                        .2,
                        .2,
                        .2,
                        .01);
            if (step == RitualClock.Step.FINISHED && active != null && !isRemoved())
                finish(world, player, recipe);
        } finally {
            busy = false;
        }
    }

    private void advanceTerrain(ServerLevel world, Player player) {
        if (landscape != null) {
            LandscapeRitual job = landscape;
            job.tick(world, player);
            if (landscape == job && job.finished()) landscape = null;
        } else {
            NatureBlessing job = blessing;
            job.tick(world, player);
            if (blessing == job && job.finished()) blessing = null;
        }
        setChanged();
        if (!running() && !isRemoved()) message(player, "finished");
    }

    private void pulse(ServerLevel world, RitualEffect effect) {
        switch (effect) {
            case PERCEPTION, SANDS_OF_TIME ->
                    ContinuousRitualEffects.tick(effect, world, worldPosition);
            case HUNGRY_FLAMES -> HungryFlames.tick(world, worldPosition);
            case LESSER_HELLMOUTH -> LesserHellmouth.particles(world, worldPosition);
            case HELLMOUTH -> Hellmouth.particles(world, worldPosition);
            case GREATER_HELLMOUTH -> GreaterHellmouth.particles(world, worldPosition);
            case SPIRITUAL_RIFT -> SpiritualRift.particles(world, worldPosition);
            case CALL_OF_THE_WILD -> CallOfTheWild.particles(world, worldPosition);
            case WEDNESDAY -> WednesdayRitual.tick(world, worldPosition);
            case BIOME_SHIFT, NATURES_BLESSING ->
                    world.sendParticles(
                            effect == RitualEffect.BIOME_SHIFT
                                    ? ParticleTypes.ENCHANT
                                    : ParticleTypes.BUBBLE,
                            worldPosition.getX() + .5,
                            worldPosition.getY() + .5,
                            worldPosition.getZ() + .5,
                            15,
                            .5,
                            .5,
                            .5,
                            .1);
            default -> {
                if (effect.conjuration()) RitualConjuration.particles(effect, world, worldPosition);
            }
        }
    }

    private void finish(ServerLevel world, Player player, RitualRecipe recipe) {
        RitualEffect effect = recipe.effect;
        SimpleContainer matrix = inputs();
        ResourceLocation biome = effect.landscape() ? LandscapeRitual.target(effect, matrix) : null;
        if (effect.landscape() && LandscapeRitual.resolve(world, biome) == null) {
            message(player, "landscape_target");
            cancel();
            return;
        }
        var teleport =
                effect == RitualEffect.TELEPORT
                        ? RitualTeleport.prepare(world, worldPosition, matrix)
                        : null;
        if (effect == RitualEffect.TELEPORT && teleport == null) {
            message(player, "teleport_failed");
            cancel();
            return;
        }
        var summons = RitualSummons.plan(effect, world, worldPosition);
        if (summons != null && summons.bodies().isEmpty()) {
            message(player, summons.failure());
            cancel();
            return;
        }
        if (active == null || isRemoved()) return;
        ItemStack output = recipe.assemble(matrix, world.registryAccess());
        // Commit before any spawn callback. On rejection restore exactly the reserved offerings
        // once.
        clearCast();
        var reserved = inventory.takeAll();
        setChanged();
        if (summons != null && !summons.spawn(world, worldPosition)) {
            for (var stack : reserved) Block.popResource(world, worldPosition, stack);
            message(player, summons.failure());
            return;
        }
        if (effect.cleansing())
            PlayerCurses.cleanse(player, effect == RitualEffect.LESSER_CURSE_CLEANSING);
        effect.complete(world);
        if (effect.landscape()) {
            landscape =
                    new LandscapeRitual(
                            worldPosition,
                            player.getUUID(),
                            biome,
                            effect == RitualEffect.SOWING_SALT);
            message(player, "landscape_started");
            setChanged();
            return;
        }
        if (effect == RitualEffect.NATURES_BLESSING) {
            blessing = new NatureBlessing(worldPosition, player.getUUID(), world, false);
            message(player, "blessing_started");
            setChanged();
            return;
        }
        if (teleport != null) {
            inventory.setStackInSlot(
                    0, RitualTeleport.returnedOffering(matrix, player.isCreative()));
            teleport.move();
        }
        if (effect == RitualEffect.FRENZIED_GROWTH)
            FrenziedGrowth.complete(world, worldPosition, player);
        if (!output.isEmpty()) Block.popResource(world, worldPosition, output);
        world.playSound(
                null,
                worldPosition,
                SoundEvents.EXPERIENCE_ORB_PICKUP,
                SoundSource.BLOCKS,
                .7F,
                .7F);
        message(player, "finished");
    }

    public void dropOfferings() {
        if (!(level instanceof ServerLevel)) return;
        cancel();
        for (var stack : inventory.takeAll()) Block.popResource(level, worldPosition, stack);
    }

    private void offeringsChanged() {
        setChanged();
        if (level instanceof ServerLevel && !isRemoved())
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
    }

    /**
     * The renderer only needs offerings. Caster identity, timers and terrain cursors stay on the
     * server.
     */
    @Override
    public CompoundTag getUpdateTag() {
        CompoundTag tag = new CompoundTag();
        tag.put("Inventory", inventory.serializeNBT());
        return tag;
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.put("Inventory", inventory.serializeNBT());
        if (active != null) {
            tag.putString("Active", active.toString());
            tag.putUUID("Caster", caster);
            tag.putString("Signature", signature);
            tag.putInt("RitualTicks", clock.ticks());
            consumption.save(tag, true);
        }
        if (landscape != null) tag.put("Landscape", landscape.save());
        if (blessing != null) tag.put("NatureBlessing", blessing.save());
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        clearCast();
        inventory.deserializeNBT(tag.getCompound("Inventory"));
        landscape =
                tag.contains("Landscape", Tag.TAG_COMPOUND)
                        ? LandscapeRitual.read(worldPosition, tag.getCompound("Landscape"))
                        : null;
        blessing =
                tag.contains("NatureBlessing", Tag.TAG_COMPOUND)
                        ? NatureBlessing.read(worldPosition, tag.getCompound("NatureBlessing"))
                        : null;
        if (blessing != null && (blessing.salted() || landscape != null)) blessing = null;
        if (running() || !tag.hasUUID("Caster")) return;
        boolean legacy =
                !tag.contains("Active")
                        && !tag.contains("Signature")
                        && tag.contains("Ritual", Tag.TAG_STRING);
        String timer = legacy ? "Ticks" : "RitualTicks";
        if (!tag.contains(timer, Tag.TAG_INT)
                || tag.getInt(timer) < 0
                || tag.getInt(timer) >= 72000) return;
        // The first 1.18 builds temporarily put two recipes at the namespace root.
        String name = tag.getString(legacy ? "Ritual" : "Active");
        String id =
                switch (name) {
                    case "bewitchment:conjure_baphomet" -> "bewitchment:ritual/conjure_baphomet";
                    case "bewitchment:conjure_demon" -> "bewitchment:ritual/conjure_demon";
                    default -> name;
                };
        ResourceLocation key = id.isEmpty() ? null : ResourceLocation.tryParse(id);
        if (key == null) return;
        String stamp = legacy ? RitualRecipe.legacySignature(key) : tag.getString("Signature");
        if (stamp.isEmpty()) return;
        active = key;
        caster = tag.getUUID("Caster");
        signature = stamp;
        consumption.load(tag, true);
        clock.load(tag.getInt(timer));
    }
}
