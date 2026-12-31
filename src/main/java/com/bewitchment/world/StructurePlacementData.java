package com.bewitchment.world;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.BooleanSupplier;

/** Index of completed surface templates. The NBT layout also accepts legacy six-integer bounds. */
@Mod.EventBusSubscriber(modid = "bewitchment")
public final class StructurePlacementData extends SavedData {
    public static final String ID = "bewitchment_structure_bounds";
    private static final Map<ServerLevel, StructurePlacementData> CACHE = new WeakHashMap<>();
    private final List<BoundingBox> bounds = new ArrayList<>();
    private final Map<Long, List<BoundingBox>> chunks = new HashMap<>();
    private final List<BoundingBox> placingStructures = new ArrayList<>();
    private final List<BoundingBox> placingLakes = new ArrayList<>();

    public static synchronized StructurePlacementData get(ServerLevel level) {
        return CACHE.computeIfAbsent(
                level,
                world ->
                        world.getDataStorage()
                                .computeIfAbsent(
                                        tag -> load(world, tag), StructurePlacementData::new, ID));
    }

    @SubscribeEvent
    public static void onLoad(LevelEvent.Load event) {
        // Resolve SavedData on the server thread before decoration starts on worker threads.
        if (event.getLevel() instanceof ServerLevel level && level.dimension() == Level.OVERWORLD)
            get(level);
    }

    @SubscribeEvent
    public static synchronized void onUnload(LevelEvent.Unload event) {
        CACHE.remove(event.getLevel());
    }

    /**
     * Neighbours may decorate concurrently. Reserve overlapping space before the first write, keep
     * only successful templates in the index, and never hold a data lock while generating.
     */
    boolean place(BoundingBox box, boolean template, BooleanSupplier action) {
        List<BoundingBox> active = template ? placingStructures : placingLakes;
        synchronized (this) {
            if (intersects(box)
                    || placingStructures.stream().anyMatch(box::intersects)
                    || template && placingLakes.stream().anyMatch(box::intersects)) return false;
            active.add(box);
        }
        boolean success = false;
        try {
            success = action.getAsBoolean();
            return success;
        } finally {
            synchronized (this) {
                active.remove(box);
                if (success && template) {
                    index(
                            new BoundingBox(
                                    box.minX(),
                                    box.minY(),
                                    box.minZ(),
                                    box.maxX(),
                                    box.maxY(),
                                    box.maxZ()));
                    setDirty();
                }
            }
        }
    }

    private void index(BoundingBox box) {
        bounds.add(box);
        for (int x = box.minX() >> 4; x <= box.maxX() >> 4; ++x)
            for (int z = box.minZ() >> 4; z <= box.maxZ() >> 4; ++z)
                chunks.computeIfAbsent(ChunkPos.asLong(x, z), key -> new ArrayList<>()).add(box);
    }

    public synchronized boolean intersects(BoundingBox area) {
        for (int x = area.minX() >> 4; x <= area.maxX() >> 4; ++x)
            for (int z = area.minZ() >> 4; z <= area.maxZ() >> 4; ++z)
                for (BoundingBox box : chunks.getOrDefault(ChunkPos.asLong(x, z), List.of()))
                    if (box.intersects(area)) return true;
        return false;
    }

    @Override
    public synchronized void save(File file) {
        // SavedData clears its dirty bit after writing the file. Serialize that step with record
        // updates.
        super.save(file);
    }

    @Override
    public synchronized CompoundTag save(CompoundTag tag) {
        ListTag entries = new ListTag();
        for (BoundingBox box : bounds)
            entries.add(
                    new IntArrayTag(
                            new int[] {
                                box.minX(),
                                box.minY(),
                                box.minZ(),
                                box.maxX(),
                                box.maxY(),
                                box.maxZ()
                            }));
        tag.put("bounds", entries);
        return tag;
    }

    public static StructurePlacementData load(LevelHeightAccessor world, CompoundTag tag) {
        var data = new StructurePlacementData();
        for (Tag raw : tag.getList("bounds", Tag.TAG_INT_ARRAY)) {
            int[] b = ((IntArrayTag) raw).getAsIntArray();
            if (b.length != 6
                    || b[0] > b[3]
                    || b[1] > b[4]
                    || b[2] > b[5]
                    || (long) b[3] - b[0] > 256
                    || (long) b[5] - b[2] > 256
                    || world.isOutsideBuildHeight(b[1])
                    || world.isOutsideBuildHeight(b[4])) continue;
            data.index(new BoundingBox(b[0], b[1], b[2], b[3], b[4], b[5]));
        }
        return data;
    }
}
