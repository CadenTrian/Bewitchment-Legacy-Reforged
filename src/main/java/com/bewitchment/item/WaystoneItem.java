package com.bewitchment.item;

import com.bewitchment.registry.ModItems;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.*;
import net.minecraft.world.level.Level;
import java.util.List;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.context.UseOnContext;

/** Three-use, one-time-bound location item. Dimension IDs use registry names; stored positions fit packed BlockPos. */
public final class WaystoneItem extends Item {
    public WaystoneItem() { super(new Properties().durability(3).tab(ModItems.TAB)); }
    public static boolean validPosition(BlockPos pos) {
        return pos.getY() >= -2048 && pos.getY() < 2048 && pos.getX() >= -30000000 && pos.getX() < 30000000
                && pos.getZ() >= -30000000 && pos.getZ() < 30000000;
    }
    public static ResourceLocation dimension(ItemStack stack) {
        if (!(stack.getItem() instanceof WaystoneItem) || !stack.hasTag() || !stack.getTag().contains("dimension",8)) return null;
        String id = stack.getTag().getString("dimension");
        return id.isEmpty() ? null : ResourceLocation.tryParse(id);
    }
    public static BlockPos location(ItemStack stack) {
        if (dimension(stack) == null || !stack.getTag().contains("location",4)) return null;
        BlockPos pos = BlockPos.of(stack.getTag().getLong("location"));
        return validPosition(pos) ? pos : null;
    }
    public static boolean bind(ItemStack stack, BlockPos pos, ResourceLocation dimension) {
        if (!(stack.getItem() instanceof WaystoneItem) || !validPosition(pos) || dimension == null
                || stack.hasTag() && stack.getTag().contains("location")) return false;
        stack.getOrCreateTag().putLong("location",pos.asLong());
        stack.getTag().putString("dimension",dimension.toString());
        return true;
    }
    public static ItemStack afterUse(ItemStack stack, boolean creative) {
        ItemStack result = stack.copy();
        if (location(result) == null || result.getDamageValue() >= 3) return ItemStack.EMPTY;
        if (!creative) { int damage=result.getDamageValue()+1; if(damage>=3) return ItemStack.EMPTY; result.setDamageValue(damage); }
        return result;
    }
    @Override public InteractionResult useOn(UseOnContext context) {
        Player player=context.getPlayer(); Level world=context.getLevel();
        BlockPos pos=context.getClickedPos().relative(context.getClickedFace()); ItemStack stack=context.getItemInHand();
        if(player==null || !player.getAbilities().mayBuild || !world.mayInteract(player,context.getClickedPos())
                || !player.mayUseItemAt(pos,context.getClickedFace(),stack) || !validPosition(pos)
                || world.isOutsideBuildHeight(pos) || !world.getWorldBorder().isWithinBounds(pos)
                || stack.hasTag() && stack.getTag().contains("location")) return InteractionResult.PASS;
        if(!world.isClientSide) bind(stack,pos,world.dimension().location());
        return InteractionResult.sidedSuccess(world.isClientSide);
    }
    @Override public boolean isFoil(ItemStack stack) { return location(stack)!=null || super.isFoil(stack); }
    @Override public void appendHoverText(ItemStack stack, Level world, List<Component> tooltip, TooltipFlag flag) {
        BlockPos pos=location(stack);
        tooltip.add(pos==null ? new TranslatableComponent("tooltip.bewitchment.waystone.unbound")
                : new TranslatableComponent("tooltip.bewitchment.waystone",pos.getX(),pos.getY(),pos.getZ(),dimension(stack).toString()));
    }
}
