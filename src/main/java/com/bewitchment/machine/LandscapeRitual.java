package com.bewitchment.machine;

import com.bewitchment.item.BolineItem;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.chunk.LevelChunk;

import java.util.UUID;

/** One loaded chunk per tick, followed by bounded soil work for Sowing Salt. */
public final class LandscapeRitual {
    private static final int CHUNKS = 25;
    private final BlockPos center;
    private final UUID owner;
    private final ResourceLocation biome;
    private final boolean salt;
    private int chunkCursor;
    private NatureBlessing soil;
    private boolean stopped;

    LandscapeRitual(BlockPos center, UUID owner, ResourceLocation biome, boolean salt) {
        this.center = center.immutable();
        this.owner = owner;
        this.biome = biome;
        this.salt = salt;
    }

    static ResourceLocation target(RitualEffect effect, SimpleContainer inputs) {
        if (effect == RitualEffect.SOWING_SALT) return Biomes.DESERT.location();
        ResourceLocation found = null;
        for (int i = 0; i < inputs.getContainerSize(); i++) {
            ItemStack stack = inputs.getItem(i);
            if (!(stack.getItem() instanceof BolineItem)) continue;
            if (found != null) return null;
            found = BolineItem.recordedBiome(stack);
            if (found == null) return null;
        }
        return found;
    }

    static Holder<Biome> resolve(ServerLevel world, ResourceLocation id) {
        if (id == null) return null;
        Registry<Biome> registry = world.registryAccess().registryOrThrow(Registry.BIOME_REGISTRY);
        return registry.getHolder(ResourceKey.create(Registry.BIOME_REGISTRY, id)).orElse(null);
    }

    UUID owner() {
        return owner;
    }

    boolean finished() {
        return stopped || chunkCursor >= CHUNKS && (!salt || soil != null && soil.finished());
    }

    void stop() {
        stopped = true;
        if (soil != null) soil.stop();
    }

    /** A 4x4 biome column must be wholly inside the circular ritual area. */
    private boolean columnInside(int x, int z) {
        for (int dx = 0; dx < 4; dx++)
            for (int dz = 0; dz < 4; dz++)
                if (!NatureBlessing.inCircle(x + dx - center.getX(), z + dz - center.getZ()))
                    return false;
        return true;
    }

    private boolean permitted(ServerLevel world, Player caster, int x, int y, int z) {
        // Biome cells cover a 4x4x4 cube. Do not modify any part of a claim straddling its
        // boundary.
        var pos = new BlockPos.MutableBlockPos();
        for (int dx = 0; dx < 4; dx++)
            for (int dz = 0; dz < 4; dz++)
                for (int dy = 0; dy < 4; dy++) {
                    pos.set(x + dx, y + dy, z + dz);
                    if (stopped
                            || !world.mayInteract(caster, pos)
                            || !caster.mayUseItemAt(pos, Direction.UP, ItemStack.EMPTY))
                        return false;
                }
        return true;
    }

    private static long cellMask(int x, int y, int z) {
        return 1L << (((y & 3) << 4) | ((z & 3) << 2) | (x & 3));
    }

    private boolean transform(
            ServerLevel world, LevelChunk chunk, Player caster, Holder<Biome> target) {
        // Each section has 64 quart cells. Keep the 1.18 permission check order,
        // then rebuild only the sections with at least one permitted change.
        var sections = chunk.getSections();
        long[] changes = new long[sections.length];
        for (int x = 0; x < 4; x++)
            for (int z = 0; z < 4; z++) {
                int wx = chunk.getPos().getMinBlockX() + x * 4;
                int wz = chunk.getPos().getMinBlockZ() + z * 4;
                if (!columnInside(wx, wz)) continue;
                for (int i = 0; i < sections.length; i++) {
                    var section = sections[i];
                    for (int y = 0; y < 4; y++) {
                        if (section.getBiomes().get(x, y, z).value() == target.value()) continue;
                        if (permitted(world, caster, wx, section.bottomBlockY() + y * 4, wz))
                            changes[i] |= cellMask(x, y, z);
                    }
                }
            }
        boolean changed = false;
        for (int i = 0; i < sections.length; i++) {
            long mask = changes[i];
            if (mask == 0) continue;
            var before = sections[i].getBiomes();
            sections[i].fillBiomesFromNoise(
                    (x, y, z, sampler) -> (mask & cellMask(x, y, z)) != 0
                            ? target
                            : before.get(x & 3, y & 3, z & 3),
                    world.getChunkSource().randomState().sampler(),
                    chunk.getPos().x << 2,
                    chunk.getPos().z << 2);
            changed = true;
        }
        return changed;
    }

    void tick(ServerLevel world, Player player) {
        if (finished()
                || !player.isAlive()
                || player.isSpectator()
                || !player.getAbilities().mayBuild
                || !owner.equals(player.getUUID())) return;
        if (chunkCursor < CHUNKS) {
            Holder<Biome> target = resolve(world, biome);
            if (target == null) return; // A removed datapack biome pauses work until it returns.
            int index = chunkCursor++;
            ChunkPos pos =
                    new ChunkPos(
                            ((center.getX() - 32) >> 4) + index % 5,
                            ((center.getZ() - 32) >> 4) + index / 5);
            var source = world.getChunkSource();
            LevelChunk chunk = source.getChunkNow(pos.x, pos.z);
            if (chunk == null || !transform(world, chunk, player, target)) return;
            chunk.setUnsaved(true);
            var watchers = source.chunkMap.getPlayers(pos, false);
            if (!watchers.isEmpty()) {
                var packet =
                        new ClientboundLevelChunkWithLightPacket(
                                chunk, source.getLightEngine(), null, null, true);
                for (var watcher : watchers) watcher.connection.send(packet);
            }
        } else if (salt) {
            if (soil == null) soil = new NatureBlessing(center, owner, world, true);
            soil.tick(world, player);
        }
    }

    CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("Version", 1);
        tag.putUUID("Owner", owner);
        tag.putString("Biome", biome.toString());
        tag.putBoolean("Salt", salt);
        tag.putInt("ChunkCursor", chunkCursor);
        if (soil != null) tag.put("Soil", soil.save());
        return tag;
    }

    static LandscapeRitual read(BlockPos center, CompoundTag tag) {
        if (tag.getInt("Version") != 1
                || !tag.hasUUID("Owner")
                || !tag.contains("Biome", Tag.TAG_STRING)
                || !tag.contains("Salt", Tag.TAG_BYTE)
                || !tag.contains("ChunkCursor", Tag.TAG_INT)) return null;
        String name = tag.getString("Biome");
        ResourceLocation id = name.isEmpty() ? null : ResourceLocation.tryParse(name);
        int cursor = tag.getInt("ChunkCursor");
        boolean salt = tag.getBoolean("Salt");
        if (id == null
                || cursor < 0
                || cursor > CHUNKS
                || salt && !id.equals(Biomes.DESERT.location())) return null;
        var job = new LandscapeRitual(center, tag.getUUID("Owner"), id, salt);
        job.chunkCursor = cursor;
        if (tag.contains("Soil")) {
            if (!salt || cursor != CHUNKS || !tag.contains("Soil", Tag.TAG_COMPOUND)) return null;
            job.soil = NatureBlessing.read(center, tag.getCompound("Soil"));
            if (job.soil == null || !job.soil.salted() || !job.owner.equals(job.soil.owner()))
                return null;
        }
        return job.finished() ? null : job;
    }
}
