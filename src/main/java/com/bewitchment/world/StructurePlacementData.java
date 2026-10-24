package com.bewitchment.world;

import net.minecraft.nbt.*;
import net.minecraft.util.math.*;
import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.storage.WorldSavedData;
import java.util.*;

/** Bounds of newly generated legacy structures, retained across world reloads. */
@net.minecraftforge.fml.common.Mod.EventBusSubscriber(modid = "bewitchment")
public final class StructurePlacementData extends WorldSavedData {
    public static final String ID = "bewitchment_structure_bounds";
    private static final Map<ServerWorld, StructurePlacementData> CACHE = new WeakHashMap<>();
    private final List<MutableBoundingBox> bounds = new ArrayList<>();
    private final Map<Long, List<MutableBoundingBox>> chunks = new HashMap<>();
    public StructurePlacementData() { super(ID); }
    public static synchronized StructurePlacementData get(ServerWorld world) {
        return CACHE.computeIfAbsent(world, w -> w.getDataStorage().computeIfAbsent(StructurePlacementData::new, ID));
    }
    @net.minecraftforge.eventbus.api.SubscribeEvent
    public static void loadWorld(net.minecraftforge.event.world.WorldEvent.Load event) {
        if (event.getWorld() instanceof ServerWorld) get((ServerWorld)event.getWorld());
    }
    @net.minecraftforge.eventbus.api.SubscribeEvent
    public static synchronized void unloadWorld(net.minecraftforge.event.world.WorldEvent.Unload event) {
        CACHE.remove(event.getWorld());
    }
    public synchronized void record(MutableBoundingBox box) {
        index(new MutableBoundingBox(box.x0, box.y0, box.z0, box.x1, box.y1, box.z1));
        setDirty();
    }
    private void index(MutableBoundingBox box) {
        bounds.add(box);
        for (int x = box.x0 >> 4; x <= box.x1 >> 4; x++)
            for (int z = box.z0 >> 4; z <= box.z1 >> 4; z++)
                chunks.computeIfAbsent(ChunkPos.asLong(x,z), key -> new ArrayList<>()).add(box);
    }
    public synchronized boolean intersects(MutableBoundingBox area) {
        for (int x = area.x0 >> 4; x <= area.x1 >> 4; x++)
            for (int z = area.z0 >> 4; z <= area.z1 >> 4; z++)
                for (MutableBoundingBox box : chunks.getOrDefault(ChunkPos.asLong(x,z), Collections.emptyList()))
                    if (box.intersects(area)) return true;
        return false;
    }
    @Override public synchronized CompoundNBT save(CompoundNBT tag) {
        ListNBT entries = new ListNBT();
        for (MutableBoundingBox box : bounds)
            entries.add(new IntArrayNBT(new int[]{box.x0,box.y0,box.z0,box.x1,box.y1,box.z1}));
        tag.put("bounds", entries);
        return tag;
    }
    @Override public synchronized void load(CompoundNBT tag) {
        bounds.clear(); chunks.clear();
        for (INBT raw : tag.getList("bounds", 11)) {
            int[] b = ((IntArrayNBT)raw).getAsIntArray();
            if (b.length != 6 || b[0] > b[3] || b[1] > b[4] || b[2] > b[5]
                    || (long)b[3]-b[0] > 256 || (long)b[5]-b[2] > 256 || b[1] < 0 || b[4] > 255) continue;
            index(new MutableBoundingBox(b[0],b[1],b[2],b[3],b[4],b[5]));
        }
    }
}