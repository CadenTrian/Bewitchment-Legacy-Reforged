package com.bewitchment.potion;

import com.bewitchment.world.LoadedChunks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.BlockEvent;

import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.function.BooleanSupplier;
import java.util.function.Function;

import javax.annotation.Nullable;

/** Bounded loaded-area traversal, shared by terrain brew delivery paths. */
public final class BrewTerrain {
    public interface Terrain {
        boolean loaded(BlockPos pos);

        boolean insideBorder(BlockPos pos);

        boolean eligible(BlockPos pos);

        boolean mayEdit(BlockPos pos);

        boolean clear(BlockPos pos);
    }

    public static int radius(int amplifier) {
        return Math.max(0, Math.min(2, amplifier)) + 1;
    }

    public static boolean actorAllowed(
            boolean sameWorld, boolean alive, boolean spectator, boolean mayBuild) {
        return sameWorld && alive && !spectator && mayBuild;
    }

    // Forge 1.18 caches the Minecraft actor globally. Preserve its protection identity
    // in other dimensions without retaining a level or moving Forge's shared player.
    private static final Map<ServerLevel, WeakReference<FakePlayer>> actors = new WeakHashMap<>();

    static Player actor(ServerLevel world, @Nullable Entity owner) {
        if (owner instanceof Player player) return player;
        FakePlayer minecraft = FakePlayerFactory.getMinecraft(world);
        if (minecraft.level() == world) return minecraft;
        var ref = actors.get(world);
        var local = ref == null ? null : ref.get();
        if (local == null || local.isRemoved()) {
            local = new FakePlayer(world, minecraft.getGameProfile());
            actors.put(world, new WeakReference<>(local));
        }
        return local;
    }

    @Nullable
    static Player resolve(ServerLevel world, @Nullable UUID owner) {
        return owner == null
                ? actor(world, null)
                : world.getServer().getPlayerList().getPlayer(owner);
    }

    static boolean allowed(ServerLevel world, @Nullable Player player) {
        return player != null
                && actorAllowed(
                        player.level() == world,
                        player.isAlive(),
                        player.isSpectator(),
                        player.getAbilities().mayBuild);
    }

    static boolean editable(ServerLevel world, Player player, BlockPos pos) {
        return allowed(world, player)
                && !world.isOutsideBuildHeight(pos)
                && LoadedChunks.at(world, pos)
                && world.getWorldBorder().isWithinBounds(pos)
                && world.mayInteract(player, pos)
                && player.mayUseItemAt(pos, Direction.UP, ItemStack.EMPTY);
    }

    static boolean replace(
            ServerLevel world,
            Player player,
            BlockPos pos,
            BlockState before,
            @Nullable BlockState after) {
        return replace(world, player, pos, before, after, () -> true);
    }

    static boolean replace(
            ServerLevel world,
            Player player,
            BlockPos pos,
            BlockState before,
            @Nullable BlockState after,
            BooleanSupplier supported) {
        if (after == null || before.equals(after)) return false;
        return TerrainBrewChange.apply(
                new TerrainBrewChange.Target() {
                    public boolean allowed() {
                        return editable(world, player, pos);
                    }

                    public boolean unchanged() {
                        return world.getBlockState(pos).equals(before);
                    }

                    public boolean survives() {
                        return supported.getAsBoolean() && after.canSurvive(world, pos);
                    }

                    public boolean canceled() {
                        return MinecraftForge.EVENT_BUS.post(
                                new BlockEvent.BreakEvent(world, pos, before, player));
                    }

                    public boolean write() {
                        return world.setBlock(pos, after, 3);
                    }
                });
    }

    static int enqueue(
            ServerLevel world,
            BlockPos center,
            @Nullable Entity owner,
            int amplifier,
            Function<ServerLevel, SampledTerrainWork> jobs) {
        if (!allowed(world, actor(world, owner))) return 0;
        return jobs.apply(world)
                        .enqueue(
                                center,
                                amplifier,
                                world.random.nextLong(),
                                owner instanceof Player ? owner.getUUID() : null)
                ? 1
                : 0;
    }

    @FunctionalInterface
    interface Change {
        void visit(ServerLevel world, Player player, BlockPos pos, boolean selected);
    }

    // Some brews also process unselected positions (water, fire, snow) in the sampled cube.
    static void tick(
            TickEvent.LevelTickEvent event,
            Function<ServerLevel, SampledTerrainWork> jobs,
            Change change) {
        if (event.phase != TickEvent.Phase.END || !(event.level instanceof ServerLevel world))
            return;
        var pending = jobs.apply(world);
        if (pending.pending() == 0) return;
        pending.tick(
                new SampledTerrainWork.Visitor() {
                    private Player player;

                    public boolean allowed(UUID owner) {
                        player = resolve(world, owner);
                        return BrewTerrain.allowed(world, player);
                    }

                    public void visit(BlockPos pos) {
                        visit(pos, true);
                    }

                    public void visit(BlockPos pos, boolean selected) {
                        change.visit(world, player, pos, selected);
                    }
                });
    }

    public static int clear(
            net.minecraft.world.level.LevelHeightAccessor world,
            BlockPos center,
            int amplifier,
            Terrain terrain) {
        int changed = 0, r = radius(amplifier);
        for (BlockPos cursor :
                BlockPos.betweenClosed(center.offset(-r, -r, -r), center.offset(r, r, r))) {
            BlockPos pos = cursor.immutable();
            if (!world.isOutsideBuildHeight(pos)
                    && terrain.loaded(pos)
                    && terrain.insideBorder(pos)
                    && terrain.eligible(pos)
                    && terrain.mayEdit(pos)
                    && terrain.clear(pos)) changed++;
        }
        return changed;
    }

    public static boolean cloudPulse(CompoundTag data, String key, long tick) {
        if (data.contains(key, 4) && data.getLong(key) == tick) return false;
        data.putLong(key, tick);
        return true;
    }

    private BrewTerrain() {}
}
