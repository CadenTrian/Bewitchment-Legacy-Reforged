package com.bewitchment.world;

import net.minecraft.nbt.*;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.gen.feature.template.PlacementSettings;
import net.minecraft.world.gen.feature.template.Template;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/** Read-only inspection of saved 1.16 region files. Not part of the normal check/build tasks. */
public final class GeneratedStructureAudit {
    public static void main(String[] args) throws Exception {
        if (args.length < 1 || args.length > 3) throw new IllegalArgumentException("Supply world directory, optional template and optional minX,minZ,maxX,maxZ area");
        String templateName = args.length >= 2 ? args[1] : "burnedwickerman";
        if (!Arrays.asList("burnedwickerman", "cambion1", "cambionmedium1", "stonecircle1", "menhir1", "menhir3", "menhir4", "menhir5").contains(templateName))
            throw new IllegalArgumentException("Unsupported audit template: " + templateName);
        int[] area = null;
        if (args.length == 3) {
            String[] values = args[2].split(",");
            if (values.length != 4) throw new IllegalArgumentException("Area must be minX,minZ,maxX,maxZ");
            area = Arrays.stream(values).mapToInt(Integer::parseInt).toArray();
            if (area[0] > area[2] || area[1] > area[3]) throw new IllegalArgumentException("Inverted inspection area");
        }
        String markerId = templateName.equals("burnedwickerman") ? "minecraft:wither_skeleton_skull" : "bewitchment:witches_cauldron";
        Path region = Paths.get(args[0]).resolve("region");
        if (!Files.isDirectory(region)) throw new IOException("No region directory: " + region);
        int chunks = 0;
        Map<Long, CompoundNBT> saved = new HashMap<>();
        List<BlockPos> skulls = new ArrayList<>();
        Map<String, Integer> entities = new TreeMap<>();
        Map<String, Integer> blocks = new TreeMap<>();
        try (java.util.stream.Stream<Path> paths = Files.list(region)) {
            for (Path path : (Iterable<Path>)paths.filter(p -> p.toString().endsWith(".mca")).sorted()::iterator) {
                try (RandomAccessFile file = new RandomAccessFile(path.toFile(), "r")) {
                    if (file.length() < 8192) continue; // Empty region awaiting its first save.
                    int[] locations = new int[1024];
                    for (int i = 0; i < locations.length; i++) locations[i] = file.readInt();
                    for (int location : locations) {
                        if (location == 0) continue;
                        long offset = (long)(location >>> 8) * 4096;
                        file.seek(offset);
                        int length = file.readInt(), compression = file.readUnsignedByte();
                        if (length <= 1 || length > (location & 255) * 4096 - 4
                                || offset + length + 4 > file.length())
                            throw new IOException("Incomplete region record; retry after save: " + path);
                        byte[] bytes = new byte[length - 1]; file.readFully(bytes);
                        InputStream raw = new ByteArrayInputStream(bytes);
                        InputStream decoded;
                        if (compression == 1) decoded = new GZIPInputStream(raw);
                        else if (compression == 2) decoded = new InflaterInputStream(raw);
                        else if (compression == 3) decoded = raw;
                        else throw new IOException("Unsupported region compression: " + compression);
                        CompoundNBT level;
                        try (DataInputStream in = new DataInputStream(decoded)) {
                            level = CompressedStreamTools.read(in).getCompound("Level");
                        }
                        chunks++;
                        saved.put(ChunkPos.asLong(level.getInt("xPos"), level.getInt("zPos")), level);
                        for (INBT entry : level.getList("Entities", 10)) {
                            CompoundNBT entity = (CompoundNBT)entry;
                            String id = entity.getString("id");
                            entities.merge(id, 1, Integer::sum);
                            if (id.equals("minecraft:villager") || id.equals("bewitchment:cambion"))
                                System.out.println("Occupant " + id + " at " + entity.getList("Pos", 6));
                        }
                        for (INBT entry : level.getList("Sections", 10)) {
                            CompoundNBT section = (CompoundNBT)entry;
                            ListNBT palette = section.getList("Palette", 10);
                            if (palette.isEmpty()) continue;
                            long[] states = section.getLongArray("BlockStates");
                            int bits = Math.max(4, 32 - Integer.numberOfLeadingZeros(palette.size() - 1));
                            int perLong = 64 / bits;
                            long mask = (1L << bits) - 1;
                            for (int i = 0; i < 4096; i++) {
                                int index = states.length == 0 && palette.size() == 1 ? 0
                                        : (int)((states[i / perLong] >>> ((i % perLong) * bits)) & mask);
                                if (index >= palette.size()) throw new IOException("Invalid palette index in " + path);
                                String id = palette.getCompound(index).getString("Name");
                                if (id.equals(markerId)) {
                                    BlockPos skull = new BlockPos(level.getInt("xPos") * 16 + (i & 15),
                                            section.getByte("Y") * 16 + (i >>> 8),
                                            level.getInt("zPos") * 16 + ((i >>> 4) & 15));
                                    skulls.add(skull);
                                    System.out.println(templateName + " marker candidate at " + skull);
                                }
                                if (id.startsWith("bewitchment:") || id.equals("minecraft:hay_block")
                                        || id.equals(markerId))
                                    blocks.merge(id, 1, Integer::sum);
                            }
                        }
                    }
                }
            }
        }
        if (chunks == 0) throw new IOException("No saved chunks yet; wait for a save and retry");
        System.out.println("Saved chunks inspected: " + chunks);
        System.out.println("Selected block counts: " + blocks);
        System.out.println("Saved entity counts: " + entities);
        Path protectionFile = Paths.get(args[0]).resolve("data").resolve(StructurePlacementData.ID + ".dat");
        ListNBT protection = null;
        if (Files.isRegularFile(protectionFile)) {
            CompoundNBT data;
            try (InputStream in = Files.newInputStream(protectionFile)) {
                data = CompressedStreamTools.readCompressed(in).getCompound("data");
            }
            StructurePlacementData restored = new StructurePlacementData();
            restored.load(data);
            protection = restored.save(new CompoundNBT()).getList("bounds", 11);
            if (protection.size() != data.getList("bounds", 11).size())
                throw new IOException("Saved protection records failed validation: " + protectionFile);
            System.out.println("Valid protection bounds restored from disk: " + protection.size());
        } else System.out.println("No saved protection data available (old world or not yet saved).");
        if (templateName.startsWith("menhir") || templateName.equals("stonecircle1")) {
            if (protection == null) throw new IOException("Stone-template inspection requires saved structure bounds");
            skulls.clear();
            for (INBT record : protection) {
                int[] b = ((IntArrayNBT)record).getAsIntArray();
                skulls.add(new BlockPos(b[0],b[1],b[2]));
            }
            markerId = null; // These unrotated templates use persisted bounding-box minima as anchors.
        }
        if (area != null) {
            final int[] selected = area;
            skulls.removeIf(pos -> pos.getX() < selected[0] || pos.getX() > selected[2]
                    || pos.getZ() < selected[1] || pos.getZ() > selected[3]);
            System.out.println("Inspection area: " + Arrays.toString(area) + "; candidates=" + skulls.size());
        }
        if (skulls.isEmpty()) throw new IOException("No candidate structures in the selected saved area");
        compareTemplate(saved, skulls, protection, templateName, markerId);
        System.out.println("Comparison checks non-air block IDs only; states, occupant behaviour and visual placement still need inspection.");
    }

    private static void compareTemplate(Map<Long, CompoundNBT> saved, List<BlockPos> skulls, ListNBT protection, String name, String markerId) throws IOException {
        CompoundNBT template;
        try (InputStream in = GeneratedStructureAudit.class.getClassLoader()
                .getResourceAsStream("data/bewitchment/structures/" + name + ".nbt")) {
            if (in == null) throw new IOException("Missing template: " + name);
            template = CompressedStreamTools.readCompressed(in);
        }
        ListNBT palette = template.getList("palette", 10), entries = template.getList("blocks", 10);
        List<BlockPos> markers = new ArrayList<>();
        for (INBT raw : entries) {
            CompoundNBT entry = (CompoundNBT)raw;
            if (palette.getCompound(entry.getInt("state")).getString("Name").equals(markerId))
                markers.add(position(entry));
        }
        if (markerId == null) markers.add(BlockPos.ZERO);
        if (markers.isEmpty()) throw new IOException("No anchor in template: " + name);
        for (BlockPos skull : skulls) {
            int best = -1, total = 0, missing = 0;
            BlockPos bestBase = null;
            Rotation bestRotation = null;
            for (BlockPos marker : markers) for (Rotation rotation : (name.equals("burnedwickerman") ? Rotation.values() : new Rotation[]{Rotation.NONE})) {
                PlacementSettings settings = new PlacementSettings().setRotation(rotation);
                BlockPos base = skull.subtract(Template.calculateRelativePosition(settings, marker));
                int matches = 0, compared = 0, unavailable = 0;
                for (INBT raw : entries) {
                    CompoundNBT entry = (CompoundNBT)raw;
                    String expected = palette.getCompound(entry.getInt("state")).getString("Name");
                    if (expected.equals("minecraft:air") || expected.equals("minecraft:structure_void")) continue;
                    compared++;
                    BlockPos worldPos = Template.calculateRelativePosition(settings, position(entry)).offset(base);
                    String actual = blockAt(saved, worldPos);
                    if (actual == null) unavailable++;
                    if (expected.equals(actual)) matches++;
                }
                if (matches > best) {
                    best = matches; total = compared; missing = unavailable;
                    bestBase = base; bestRotation = rotation;
                }
            }
            System.out.println(name + " comparison: base=" + bestBase + " rotation=" + bestRotation
                    + " matched=" + best + "/" + total + " unavailable=" + missing);
            Map<String, Integer> differences = new TreeMap<>();
            Map<String, Integer> byChunk = new TreeMap<>();
            PlacementSettings settings = new PlacementSettings().setRotation(bestRotation);
            for (INBT raw : entries) {
                CompoundNBT entry = (CompoundNBT)raw;
                String expected = palette.getCompound(entry.getInt("state")).getString("Name");
                if (expected.equals("minecraft:air") || expected.equals("minecraft:structure_void")) continue;
                BlockPos worldPos = Template.calculateRelativePosition(settings, position(entry)).offset(bestBase);
                String actual = blockAt(saved, worldPos);
                if (!expected.equals(actual)) {
                    differences.merge(expected + " -> " + (actual == null ? "UNSAVED_CHUNK" : actual), 1, Integer::sum);
                    int cx = worldPos.getX() >> 4, cz = worldPos.getZ() >> 4;
                    CompoundNBT chunk = saved.get(ChunkPos.asLong(cx, cz));
                    byChunk.merge(cx + "," + cz + " status=" + (chunk == null ? "UNSAVED" : chunk.getString("Status")),
                            1, Integer::sum);
                }
            }
            if (!differences.isEmpty()) System.out.println("  Differences: " + differences);
            if (!byChunk.isEmpty()) System.out.println("  Affected chunks: " + byChunk);
            if (protection != null) {
                ListNBT size = template.getList("size", 3);
                BlockPos first = Template.calculateRelativePosition(settings, BlockPos.ZERO).offset(bestBase);
                BlockPos last = Template.calculateRelativePosition(settings,
                        new BlockPos(size.getInt(0)-1, size.getInt(1)-1, size.getInt(2)-1)).offset(bestBase);
                int[] expected = {Math.min(first.getX(),last.getX()),Math.min(first.getY(),last.getY()),
                        Math.min(first.getZ(),last.getZ()),Math.max(first.getX(),last.getX()),
                        Math.max(first.getY(),last.getY()),Math.max(first.getZ(),last.getZ())};
                boolean covered = false;
                for (INBT record : protection)
                    if (Arrays.equals(expected, ((IntArrayNBT)record).getAsIntArray())) { covered = true; break; }
                System.out.println("  Exact structure bounds persisted: " + covered);
                Map<String, Integer> occupants = new TreeMap<>(), fixtures = new TreeMap<>();
                for (CompoundNBT chunk : saved.values()) {
                    for (INBT rawEntity : chunk.getList("Entities", 10)) {
                        CompoundNBT entity = (CompoundNBT)rawEntity;
                        ListNBT pos = entity.getList("Pos", 6);
                        if (pos.size() != 3 || !inside(expected, pos.getDouble(0), pos.getDouble(1), pos.getDouble(2))) continue;
                        String id = entity.getString("id");
                        occupants.merge(id, 1, Integer::sum);
                        if (id.equals("minecraft:item_frame"))
                            System.out.println("  Item frame contents: " + entity.getCompound("Item").getString("id"));
                    }
                    for (INBT rawTile : chunk.getList("TileEntities", 10)) {
                        CompoundNBT tile = (CompoundNBT)rawTile;
                        if (inside(expected, tile.getInt("x"), tile.getInt("y"), tile.getInt("z")))
                            fixtures.merge(tile.getString("id"), 1, Integer::sum);
                    }
                }
                System.out.println("  Saved occupants inside bounds: " + occupants);
                System.out.println("  Saved block entities inside bounds: " + fixtures);
            }
        }
    }

    private static boolean inside(int[] b, double x, double y, double z) {
        return x >= b[0] && x < b[3]+1 && y >= b[1] && y < b[4]+1 && z >= b[2] && z < b[5]+1;
    }
    private static BlockPos position(CompoundNBT entry) {
        ListNBT pos = entry.getList("pos", 3);
        return new BlockPos(pos.getInt(0), pos.getInt(1), pos.getInt(2));
    }

    private static String blockAt(Map<Long, CompoundNBT> saved, BlockPos pos) throws IOException {
        CompoundNBT chunk = saved.get(ChunkPos.asLong(pos.getX() >> 4, pos.getZ() >> 4));
        if (chunk == null) return null;
        for (INBT raw : chunk.getList("Sections", 10)) {
            CompoundNBT section = (CompoundNBT)raw;
            if (section.getByte("Y") != (pos.getY() >> 4)) continue;
            ListNBT palette = section.getList("Palette", 10);
            if (palette.isEmpty()) return "minecraft:air";
            long[] states = section.getLongArray("BlockStates");
            int bits = Math.max(4, 32 - Integer.numberOfLeadingZeros(palette.size() - 1));
            int perLong = 64 / bits;
            int cell = ((pos.getY() & 15) << 8) | ((pos.getZ() & 15) << 4) | (pos.getX() & 15);
            int index = states.length == 0 && palette.size() == 1 ? 0
                    : (int)((states[cell / perLong] >>> ((cell % perLong) * bits)) & ((1L << bits) - 1));
            if (index >= palette.size()) throw new IOException("Invalid saved block palette index");
            return palette.getCompound(index).getString("Name");
        }
        return "minecraft:air";
    }
}
