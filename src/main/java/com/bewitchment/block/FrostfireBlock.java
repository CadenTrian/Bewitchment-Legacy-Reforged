package com.bewitchment.block;

import net.minecraft.world.level.material.MapColor;
import com.bewitchment.combat.MaterialEffects;
import com.bewitchment.registry.ModItems;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.common.Tags;

import net.minecraft.util.RandomSource;

public final class FrostfireBlock extends Block {
    private static final TagKey<Item> IRON_DUSTS =
            ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", "dusts/iron"));
    private static final TagKey<Item> IRON_GRITS =
            ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", "grits/iron"));
    private static final TagKey<Item> IRON_CLUSTERS =
            ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", "clusters/iron"));
    private static final TagKey<Item> TINY_IRON_DUSTS =
            ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", "dusts/tiny/iron"));

    private static ItemStack conversionOutput(ItemStack input) {
        if (input.isEmpty()) return ItemStack.EMPTY;
        // Ordinary iron ore drops raw iron in 1.18. Keep that survival route alongside Silk Touch.
        if (input.is(Tags.Items.ORES_IRON) || input.is(Tags.Items.RAW_MATERIALS_IRON))
            return new ItemStack(ModItems.COLD_IRON_INGOT.get());
        if (input.is(IRON_CLUSTERS)) return new ItemStack(ModItems.COLD_IRON_NUGGET.get(), 18);
        if (input.is(IRON_DUSTS) || input.is(IRON_GRITS))
            return new ItemStack(ModItems.COLD_IRON_INGOT.get());
        if (input.is(TINY_IRON_DUSTS)) return new ItemStack(ModItems.COLD_IRON_NUGGET.get());
        return ItemStack.EMPTY;
    }

    public FrostfireBlock() {
        super(
                Properties.of().mapColor(MapColor.FIRE).forceSolidOff().pushReaction(PushReaction.DESTROY).replaceable()
                        .noCollission()
                        .noOcclusion()
                        .strength(0)
                        .sound(SoundType.SNOW)
                        .lightLevel(state -> 7)
                        .noLootTable());
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        return world.getBlockState(pos.below()).isFaceSturdy(world, pos.below(), Direction.UP);
    }

    @Override
    public BlockState updateShape(
            BlockState state,
            Direction face,
            BlockState neighbor,
            LevelAccessor world,
            BlockPos pos,
            BlockPos other) {
        return canSurvive(state, world, pos) ? state : Blocks.AIR.defaultBlockState();
    }

    @Override
    public void onPlace(
            BlockState state, Level world, BlockPos pos, BlockState old, boolean moving) {
        if (!world.isClientSide && !old.is(this)) world.scheduleTick(pos, this, 20);
    }

    @Override
    public void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (!canSurvive(state, world, pos)) {
            world.removeBlock(pos, false);
            return;
        }
        for (ItemEntity entity : world.getEntitiesOfClass(ItemEntity.class, new AABB(pos))) {
            ItemStack input = entity.getItem();
            ItemStack result = conversionOutput(input);
            if (entity.isAlive() && !result.isEmpty()) {
                boolean converted =
                        FrostfireConversion.convert(
                                input,
                                result,
                                stack -> {
                                    ItemEntity output =
                                            new ItemEntity(
                                                    world,
                                                    pos.getX() + 0.5,
                                                    pos.getY() + 0.1,
                                                    pos.getZ() + 0.5,
                                                    stack);
                                    output.setDefaultPickUpDelay();
                                    return world.addFreshEntity(output);
                                });
                if (converted) {
                    if (input.isEmpty()) entity.discard();
                    else entity.setItem(input.copy());
                    world.playSound(
                            null,
                            pos,
                            SoundEvents.FIRE_EXTINGUISH,
                            SoundSource.BLOCKS,
                            0.25F,
                            0.5F);
                }
            }
        }
        world.scheduleTick(pos, this, 20);
    }

    @Override
    public void entityInside(BlockState state, Level world, BlockPos pos, Entity entity) {
        if (!world.isClientSide
                && entity instanceof LivingEntity
                && entity.getType().is(MaterialEffects.COLD_IRON_WEAK))
            entity.hurt(entity.damageSources().magic(), 2);
    }

    @Override
    public InteractionResult use(
            BlockState state,
            Level world,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hit) {
        return BottledFireCollection.collect(
                world, pos, player, hand, hit, ModItems.BOTTLED_FROSTFIRE);
    }

    @Override
    public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
        if (random.nextBoolean())
            world.addParticle(
                    ParticleTypes.SMOKE,
                    pos.getX() + random.nextDouble(),
                    pos.getY() + random.nextDouble(),
                    pos.getZ() + random.nextDouble(),
                    0,
                    0,
                    0);
    }

    @Override
    public PushReaction getPistonPushReaction(BlockState state) {
        return PushReaction.DESTROY;
    }
}
