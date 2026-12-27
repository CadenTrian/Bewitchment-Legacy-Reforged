package com.bewitchment.item;

import com.bewitchment.block.JuniperLocks;
import com.bewitchment.registry.ModItems;
import net.minecraft.world.item.*;
import net.minecraft.nbt.*;
import net.minecraft.resources.*;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.TooltipFlag;
import java.util.*;
import javax.annotation.Nullable;

public final class JuniperKeyItem extends Item {
    private final boolean ring;
    public JuniperKeyItem(boolean ring){super(new Item.Properties().tab(ModItems.TAB));this.ring=ring;}
    public boolean ring(){return ring;}
    public static CompoundTag binding(ResourceLocation dimension,BlockPos pos){CompoundTag tag=new CompoundTag();tag.putString("dimension",dimension.toString());tag.putLong("location",pos.asLong());return tag;}
    public static boolean valid(CompoundTag tag){return tag.contains("location",4) && tag.contains("dimension",8) && ResourceLocation.tryParse(tag.getString("dimension"))!=null;}
    public static boolean matches(CompoundTag tag,ResourceLocation dimension,BlockPos pos){return valid(tag) && tag.getString("dimension").equals(dimension.toString()) && tag.getLong("location")==pos.asLong();}
    public static List<CompoundTag> bindings(ItemStack stack){
        List<CompoundTag> result=new ArrayList<>();if(!(stack.getItem() instanceof JuniperKeyItem) || !stack.hasTag())return result;
        if(((JuniperKeyItem)stack.getItem()).ring){for(Tag entry:stack.getTag().getList("Keys",10)){CompoundTag tag=(CompoundTag)entry;if(valid(tag))result.add(tag.copy());}}
        else if(valid(stack.getTag()))result.add(stack.getTag().copy());
        return result;
    }
    public static boolean opens(ItemStack stack,ResourceLocation dimension,BlockPos pos){for(CompoundTag tag:bindings(stack))if(matches(tag,dimension,pos))return true;return false;}
    public static ItemStack combine(Item ringItem,List<ItemStack> keys){
        Set<CompoundTag> unique=new LinkedHashSet<>();for(ItemStack key:keys)for(CompoundTag tag:bindings(key))unique.add(binding(ResourceLocation.parse(tag.getString("dimension")),BlockPos.of(tag.getLong("location"))));
        ItemStack result=new ItemStack(ringItem);ListTag list=new ListTag();for(CompoundTag tag:unique)list.add(tag.copy());result.getOrCreateTag().put("Keys",list);return result;
    }
    @Override public net.minecraft.world.InteractionResult useOn(net.minecraft.world.item.context.UseOnContext context){
        if(ring || context.getPlayer()==null || !context.getPlayer().isCreative() || !JuniperLocks.lock(context.getLevel().getBlockState(context.getClickedPos())))return net.minecraft.world.InteractionResult.PASS;
        if(context.getItemInHand().hasTag() && valid(context.getItemInHand().getTag()))return net.minecraft.world.InteractionResult.PASS;
        if(!context.getLevel().isClientSide){
            CompoundTag tag=binding(context.getLevel().dimension().location(),JuniperLocks.base(context.getLevel(),context.getClickedPos()));
            context.getItemInHand().getOrCreateTag().merge(tag);
        }
        return net.minecraft.world.InteractionResult.sidedSuccess(context.getLevel().isClientSide);
    }
    @Override public void appendHoverText(ItemStack stack,@Nullable Level world,List<Component> lines,TooltipFlag flag){
        List<CompoundTag> keys=bindings(stack);if(keys.isEmpty())lines.add(new TranslatableComponent("tooltip.bewitchment.juniper_key.unbound"));
        for(CompoundTag tag:keys){BlockPos pos=BlockPos.of(tag.getLong("location"));lines.add(new TranslatableComponent("tooltip.bewitchment.juniper_key",pos.getX(),pos.getY(),pos.getZ(),tag.getString("dimension")));}
    }
}
