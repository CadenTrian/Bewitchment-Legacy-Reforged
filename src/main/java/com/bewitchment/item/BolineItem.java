package com.bewitchment.item;

import com.bewitchment.registry.ModItems;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.*;
import net.minecraft.network.chat.*;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.IForgeShearable;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.ChatFormatting;

public final class BolineItem extends ShearsItem {
    private final Multimap<Attribute, AttributeModifier> attributes = ImmutableMultimap.of(
            Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Weapon modifier", 1.5, AttributeModifier.Operation.ADDITION),
            Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Weapon modifier", -2.4, AttributeModifier.Operation.ADDITION));
    public BolineItem() { super(new Item.Properties().tab(ModItems.TAB).durability(131)); }
    @Override public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        return slot == EquipmentSlot.MAINHAND ? attributes : super.getDefaultAttributeModifiers(slot);
    }
    @Override public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!world.isClientSide) {
            ResourceLocation id = world.getBiome(player.blockPosition()).unwrapKey().map(net.minecraft.resources.ResourceKey::location).orElse(null);
            if (id != null) stack.getOrCreateTag().putString("Biome", id.toString());
        }
        return InteractionResultHolder.sidedSuccess(stack, world.isClientSide);
    }
    public static ResourceLocation recordedBiome(ItemStack stack) {
        if (!(stack.getItem() instanceof BolineItem) || !stack.hasTag() || !stack.getTag().contains("Biome", 8)) return null;
        String id = stack.getTag().getString("Biome");
        return id.isEmpty() ? null : ResourceLocation.tryParse(id);
    }
    @Override public void appendHoverText(ItemStack stack, Level world, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, world, tooltip, flag);
        if (stack.hasTag() && stack.getTag().contains("Biome", 8) && !stack.getTag().getString("Biome").isEmpty()) {
            ResourceLocation id = ResourceLocation.tryParse(stack.getTag().getString("Biome"));
            if (id != null) tooltip.add(new TranslatableComponent("tooltip.bewitchment.boline_biome", id.toString()).withStyle(ChatFormatting.GRAY));
        }
    }
    @Override public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!target.level.isClientSide) stack.hurtAndBreak(1, attacker, entity -> entity.broadcastBreakEvent(EquipmentSlot.MAINHAND));
        return true;
    }
    @Override public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity entity, InteractionHand hand) {
        if (!(entity instanceof IForgeShearable)) return InteractionResult.PASS;
        IForgeShearable shearable = (IForgeShearable) entity;
        if (!shearable.isShearable(stack, entity.level, entity.blockPosition())) return InteractionResult.PASS;
        if (!entity.level.isClientSide) {
            for (ItemStack drop : shearable.onSheared(player, stack, entity.level, entity.blockPosition(),
                    EnchantmentHelper.getItemEnchantmentLevel(Enchantments.BLOCK_FORTUNE, stack))) {
                ItemStack result = entity instanceof Sheep && drop.is(ItemTags.WOOL) ? new ItemStack(Items.STRING, 4) : drop;
                ItemEntity spawned = entity.spawnAtLocation(result, 1);
                if (spawned != null) spawned.setDeltaMovement(spawned.getDeltaMovement().add(
                        (entity.getRandom().nextFloat() - entity.getRandom().nextFloat()) * 0.1,
                        entity.getRandom().nextFloat() * 0.05, (entity.getRandom().nextFloat() - entity.getRandom().nextFloat()) * 0.1));
            }
            stack.hurtAndBreak(1, player, wearer -> wearer.broadcastBreakEvent(hand));
        }
        return InteractionResult.sidedSuccess(entity.level.isClientSide);
    }
}
