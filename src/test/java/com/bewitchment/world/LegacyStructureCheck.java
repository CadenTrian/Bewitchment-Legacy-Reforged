package com.bewitchment.world;

import com.bewitchment.config.StructureGenerationConfig;
import com.bewitchment.world.LegacyStructureRules.Kind;
import com.electronwill.nightconfig.core.CommentedConfig;
import net.minecraft.block.*;
import net.minecraft.entity.EntityType;
import net.minecraft.nbt.*;
import net.minecraft.util.*;
import net.minecraft.util.math.*;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.registry.Bootstrap;
import net.minecraft.world.gen.feature.template.*;
import java.io.*;
import java.util.*;

public final class LegacyStructureCheck {
    private static int checks;
    private static void check(boolean ok, String message) { checks++; if (!ok) throw new AssertionError(message); }
    public static void main(String[] args) throws Exception {
        Bootstrap.bootStrap();
        CommentedConfig config = CommentedConfig.inMemory();
        StructureGenerationConfig.SPEC.correct(config); StructureGenerationConfig.SPEC.setConfig(config);
        check(StructureGenerationConfig.ENABLED.get(), "Natural structures enabled by default");
        check(StructureGenerationConfig.CHANCES.size() == 5, "Five independent family chances");
        for (Kind kind : Kind.values()) {
            check(StructureGenerationConfig.CHANCES.get(kind).get() == .001, "Legacy one-in-thousand default");
            StructureGenerationConfig.CHANCES.get(kind).set(0.0);
            check(StructureGenerationConfig.CHANCES.get(kind).get() == 0, "Family can be disabled independently");
        }
        for (int mask = 0; mask < 8; mask++) for (String biome : new String[]{"minecraft:plains", "minecraft:taiga",
                "minecraft:giant_tree_taiga", "minecraft:snowy_taiga", "example:taiga"}) {
            boolean plains = (mask & 1) != 0, forest = (mask & 2) != 0, beach = (mask & 4) != 0;
            check(LegacyStructureRules.eligible(Kind.WICKERMAN, plains, forest, beach, biome) == (plains || forest || beach), "Wickerman biomes");
            check(LegacyStructureRules.eligible(Kind.STONE_CIRCLE, plains, forest, beach, biome) == (plains || forest), "Stone-circle biomes");
            check(LegacyStructureRules.eligible(Kind.MENHIR, plains, forest, beach, biome)
                    == (plains || forest || biome.startsWith("minecraft:") && !biome.equals("minecraft:plains")), "Menhir biome exceptions");
            check(LegacyStructureRules.eligible(Kind.CAMBION_HOME, plains, forest, beach, biome) == plains, "Small Cambion home biomes");
            check(LegacyStructureRules.eligible(Kind.CAMBION_HOME_MEDIUM, plains, forest, beach, biome) == plains, "Medium Cambion home biomes");
        }
        String[] biomes = {"minecraft:plains", "minecraft:taiga", "minecraft:giant_tree_taiga", "minecraft:snowy_taiga", "example:taiga"};
        String[] variants = {"menhir1", "menhir3", "menhir4", "menhir5", "menhir1"};
        for (int i = 0; i < biomes.length; i++) check(LegacyStructureRules.template(Kind.MENHIR, biomes[i], false).equals(variants[i]), "Exact biome variant");
        check(LegacyStructureRules.template(Kind.STONE_CIRCLE, "minecraft:plains", false).equals("stonecircle1"), "Legacy second circle remains unselected");
        check(LegacyStructureRules.template(Kind.WICKERMAN, "minecraft:plains", true).equals("burnedwickerman"), "Burned template");
        check(LegacyStructureRules.offset(Kind.WICKERMAN, false) == 1 && LegacyStructureRules.offset(Kind.WICKERMAN, true) == 0, "Wickerman ground offsets");
        check(LegacyStructureRules.offset(Kind.STONE_CIRCLE, false) == -1 && LegacyStructureRules.offset(Kind.MENHIR, false) == -1, "Stone foundations buried one block");
        check(LegacyStructureRules.offset(Kind.CAMBION_HOME, false) == 0 && LegacyStructureRules.offset(Kind.CAMBION_HOME_MEDIUM, false) == 0, "House offsets");
        Set<EntityType<?>> animals = new HashSet<>();
        for (int i = 0; i < 8; i++) animals.add(LegacyStructureGeneration.animal(i));
        check(animals.equals(new HashSet<>(Arrays.asList(EntityType.COW, EntityType.PIG, EntityType.SHEEP, EntityType.CHICKEN,
                EntityType.HORSE, EntityType.MULE, EntityType.DONKEY, EntityType.RABBIT))), "Original eight Wickerman animals");
        terrain(); templates(); lakeProtection();
        System.out.println("Legacy structure checks passed: " + checks);
    }
    private static void terrain() {
        for (Block block : new Block[]{Blocks.GRASS_BLOCK, Blocks.SAND, Blocks.SNOW_BLOCK, Blocks.SNOW, Blocks.GLASS, Blocks.MYCELIUM})
            check(LegacyStructureRules.groundY(70, y -> (y == 64 ? block : Blocks.AIR).defaultBlockState()) == 64, "Legacy ground substrate");
        check(LegacyStructureRules.groundY(70, y -> (y == 65 ? Blocks.WATER : y == 64 ? Blocks.GRASS_BLOCK : Blocks.AIR).defaultBlockState()) == -1, "Water above ground rejects site");
        BlockState[] fluids = {
            Blocks.LAVA.defaultBlockState(),
            Blocks.LAVA.defaultBlockState().setValue(FlowingFluidBlock.LEVEL, 3),
            Blocks.WATER.defaultBlockState().setValue(FlowingFluidBlock.LEVEL, 3),
            Blocks.OAK_SLAB.defaultBlockState().setValue(net.minecraft.state.properties.BlockStateProperties.WATERLOGGED, true)
        };
        for (BlockState fluid : fluids) {
            check(LegacyStructureRules.groundY(70, y -> {
                if (y < 65) throw new AssertionError("Scan continued below fluid");
                return y == 65 ? fluid : Blocks.AIR.defaultBlockState();
            }) == -1, "Fluid obstruction rejects site without reading below it");
        }
        check(LegacyStructureRules.groundY(70, y -> y == 65 ? Blocks.OAK_SLAB.defaultBlockState()
                : (y == 64 ? Blocks.GRASS_BLOCK : Blocks.AIR).defaultBlockState()) == 64,
                "Dry non-ground blocks preserve legacy downward scan");
        check(LegacyStructureRules.groundY(70, y -> Blocks.STONE.defaultBlockState()) == -1, "No permitted ground");
        check(LegacyStructureRules.groundY(400, y -> { check(y <= 255, "Height bounded"); return Blocks.SAND.defaultBlockState(); }) == 255, "Top height clamp");
        for (int y : new int[]{30,31,32,64,250}) for (int delta = -3; delta <= 4; delta++)
            check(LegacyStructureRules.levelCorner(y, y + delta) == (y > 31 && delta >= 0 && delta <= 2), "Terrain height boundaries");
        MutableBoundingBox box = new MutableBoundingBox(-17, 32, -1, 16, 80, 16);
        Set<ChunkPos> visited = new HashSet<>();
        check(LegacyStructureRules.available(box, (x,z) -> { visited.add(new ChunkPos(x,z)); return true; }), "Loaded negative-coordinate footprint");
        check(visited.size() == 12 && visited.contains(new ChunkPos(-2,-1)) && visited.contains(new ChunkPos(1,1)), "Every intersected chunk checked");
        for (ChunkPos missing : visited)
            check(!LegacyStructureRules.available(box, (x,z) -> x != missing.x || z != missing.z), "Any missing chunk rejects entire footprint");
        check(!LegacyStructureRules.available(new MutableBoundingBox(0,-1,0,10,20,10), (x,z) -> {throw new AssertionError("Chunk access");}), "Below-world rejected before access");
        check(!LegacyStructureRules.available(new MutableBoundingBox(0,250,0,10,256,10), (x,z) -> {throw new AssertionError("Chunk access");}), "Above-world rejected before access");
    }
    private static void templates() throws Exception {
        for (String name : com.bewitchment.machine.BundledBroomAudit.STRUCTURES) {
            CompoundNBT nbt;
            try (InputStream in = new FileInputStream("src/main/resources/data/bewitchment/structures/" + name + ".nbt")) {
                nbt = CompressedStreamTools.readCompressed(in);
            }
            Template template = new Template(); template.load(nbt);
            check(template.getSize().getX() > 0 && template.getSize().getY() > 0 && template.getSize().getZ() > 0, "Nonempty template");
            System.out.println(name + " size=" + template.getSize() + " entities=" + nbt.getList("entities", 10).size());
            for (Rotation rotation : Rotation.values()) {
                PlacementSettings settings = new PlacementSettings().setRotation(rotation);
                BlockPos base = new BlockPos(-16,64,-16);
                MutableBoundingBox box = template.getBoundingBox(settings, base);
                for (int x : new int[]{0,template.getSize().getX()-1}) for (int z : new int[]{0,template.getSize().getZ()-1})
                    check(box.isInside(Template.calculateRelativePosition(settings, new BlockPos(x,0,z)).offset(base)), "Rotated corners stay inside native bounds");
                // Exercise real template dimensions at both world-height limits.
                int height = template.getSize().getY();
                for (int baseY : new int[]{-1, 0, 256 - height, 257 - height}) {
                    MutableBoundingBox edge = template.getBoundingBox(settings, new BlockPos(-16, baseY, -16));
                    boolean fits = baseY >= 0 && baseY + height <= 256;
                    check(LegacyStructureRules.available(edge, (x,z) -> {
                        if (!fits) throw new AssertionError("Out-of-height template queried chunks: " + name);
                        return true;
                    }) == fits, name + " rotated height boundary at " + baseY);
                }
                // A loaded footprint is insufficient when neighbor updates touch another chunk.
                MutableBoundingBox halo = new MutableBoundingBox(box.x0 - 1, box.y0, box.z0 - 1,
                        box.x1 + 1, box.y1, box.z1 + 1);
                Set<ChunkPos> footprint = new HashSet<>();
                LegacyStructureRules.available(box, (x,z) -> { footprint.add(new ChunkPos(x,z)); return true; });
                Set<ChunkPos> neighbors = new HashSet<>();
                check(LegacyStructureRules.available(halo, (x,z) -> {
                    neighbors.add(new ChunkPos(x,z)); return true;
                }), name + " loaded neighbor halo accepted");
                neighbors.removeAll(footprint);
                for (ChunkPos missing : neighbors)
                    check(!LegacyStructureRules.available(halo, (x,z) -> x != missing.x || z != missing.z),
                            name + " rejects missing neighbor-only chunk " + missing);
                if (name.equals("wickerman")) for (int y : new int[]{6,10}) {
                    Vector3d point = Template.transformedVec3d(settings, new Vector3d(6,y,3)).add(base.getX(),base.getY(),base.getZ());
                    check(box.isInside(new BlockPos(point)), "Rotated occupants remain within Wickerman");
                }
            }
            ListNBT inhabitants = nbt.getList("entities", 10);
            int expected = name.equals("cambion1") ? 1 : name.equals("cambionmedium1") ? 2 : 0;
            check(inhabitants.size() == expected, name + " saved occupant count");
            int cambions = 0, frames = 0;
            for (INBT raw : inhabitants) {
                CompoundNBT record = (CompoundNBT)raw, entity = record.getCompound("nbt");
                ListNBT position = record.getList("pos", 6);
                check(position.size() == 3, name + " valid occupant coordinates");
                for (Rotation rotation : Rotation.values()) {
                    PlacementSettings settings = new PlacementSettings().setRotation(rotation);
                    BlockPos base = new BlockPos(-16, 64, -16);
                    Vector3d point = Template.transformedVec3d(settings,
                            new Vector3d(position.getDouble(0), position.getDouble(1), position.getDouble(2)))
                            .add(base.getX(), base.getY(), base.getZ());
                    check(template.getBoundingBox(settings, base).isInside(new BlockPos(point)),
                            name + " saved occupant inside rotated template");
                }
                if (entity.getString("id").equals("bewitchment:cambion")) {
                    cambions++;
                    check(!entity.contains("Attributes"), name + " uses registered attributes");
                    check(entity.getInt("CambionType") >= 0 && entity.getInt("CambionType") < 4,
                            name + " supported Cambion skin");
                    check(!entity.getBoolean("spectral"), name + " permanent home occupant");
                    ListNBT hands = entity.getList("HandItems", 10), armor = entity.getList("ArmorItems", 10);
                    check(hands.size() == 2 && armor.size() == 4, name + " equipment slots preserved");
                    check(hands.getCompound(0).getString("id").equals("minecraft:iron_sword")
                            && hands.getCompound(0).getByte("Count") == 1, name + " sword preserved");
                    String chest = name.equals("cambion1") ? "minecraft:leather_chestplate" : "minecraft:chainmail_chestplate";
                    check(armor.getCompound(2).getString("id").equals(chest)
                            && armor.getCompound(2).getByte("Count") == 1, name + " chest armor preserved");
                } else if (entity.getString("id").equals("minecraft:item_frame")) {
                    frames++;
                    check(entity.getCompound("Item").getString("id").equals("bewitchment:pentacle")
                            && entity.getCompound("Item").getByte("Count") == 1, name + " displayed pentacle preserved");
                } else throw new AssertionError("Unexpected saved occupant: " + entity.getString("id"));
            }
            check(cambions == (name.startsWith("cambion") ? 1 : 0), name + " Cambion count");
            check(frames == (name.equals("cambionmedium1") ? 1 : 0), name + " item frame count");
            for (net.minecraft.nbt.INBT raw : nbt.getList("entities", 10)) {
                CompoundNBT entity = ((CompoundNBT)raw).getCompound("nbt");
                check(!entity.contains("UUID") && !entity.contains("UUIDMost") && !entity.contains("UUIDLeast"), "Fresh identity for each generated inhabitant");
            }
        }
    }

    private static void lakeProtection() {
        StructurePlacementData data = new StructurePlacementData();
        MutableBoundingBox structure = new MutableBoundingBox(-333,63,-176,-320,74,-163);
        data.record(structure);
        check(data.isDirty(), "New placement marks world data dirty");
        check(data.intersects(new MutableBoundingBox(-326,59,-182,-311,67,-167)),
                "Reproduced neighboring lake footprint is blocked");
        check(!data.intersects(new MutableBoundingBox(-326,10,-182,-311,17,-167)),
                "Underground lake outside vertical bounds remains allowed");
        check(!data.intersects(new MutableBoundingBox(0,63,0,15,70,15)),
                "Unrelated lake remains allowed");
        check(data.intersects(new MutableBoundingBox(-320,74,-163,-305,81,-148)),
                "Inclusive boundary overlap is blocked");
        check(!data.intersects(new MutableBoundingBox(-319,63,-176,-304,70,-163)),
                "Adjacent nonoverlapping lake remains allowed");
        structure.x0 = 100;
        check(data.intersects(new MutableBoundingBox(-333,63,-176,-333,63,-176)),
                "Recorded bounds do not alias caller's mutable box");
        StructurePlacementData restored = new StructurePlacementData();
        restored.load(data.save(new CompoundNBT()));
        check(restored.intersects(new MutableBoundingBox(-326,59,-182,-311,67,-167)),
                "Protection survives saved-world reload");
        restored.load(new CompoundNBT());
        check(!restored.intersects(new MutableBoundingBox(-326,59,-182,-311,67,-167)),
                "Reload clears previous index");
        ListNBT invalid = new ListNBT();
        invalid.add(new IntArrayNBT(new int[]{0,0,0,Integer.MAX_VALUE,255,Integer.MAX_VALUE}));
        invalid.add(new IntArrayNBT(new int[]{1,2}));
        CompoundNBT corrupt = new CompoundNBT(); corrupt.put("bounds", invalid);
        restored.load(corrupt);
        check(!restored.intersects(new MutableBoundingBox(0,0,0,15,255,15)),
                "Malformed or unbounded saved footprints ignored");

        net.minecraft.world.gen.feature.Feature<net.minecraft.world.gen.feature.BlockStateFeatureConfig> safe =
                new StructureSafeLakes();
        net.minecraft.world.gen.feature.ConfiguredFeature<?, ?> original =
                net.minecraft.world.gen.feature.Feature.LAKE.configured(
                        new net.minecraft.world.gen.feature.BlockStateFeatureConfig(Blocks.WATER.defaultBlockState())).count(2);
        net.minecraft.world.gen.feature.ConfiguredFeature<?, ?> protectedFeature = StructureSafeLakes.protect(original, safe);
        check(protectedFeature != original, "Decorated vanilla lake replaced");
        net.minecraft.world.gen.feature.DecoratedFeatureConfig before =
                (net.minecraft.world.gen.feature.DecoratedFeatureConfig)original.config;
        net.minecraft.world.gen.feature.DecoratedFeatureConfig after =
                (net.minecraft.world.gen.feature.DecoratedFeatureConfig)protectedFeature.config;
        check(before.decorator == after.decorator, "Original chance/count decorator preserved");
        check(after.feature.get().feature == safe, "Only lake leaf replaced");
        check(before.feature.get().config == after.feature.get().config, "Original lake fluid preserved");
        check(StructureSafeLakes.protect(protectedFeature, safe) == protectedFeature,
                "Repeated biome processing does not wrap protected lake again");
    }
}
