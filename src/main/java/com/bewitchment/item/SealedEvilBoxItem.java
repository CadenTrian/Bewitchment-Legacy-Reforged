package com.bewitchment.item;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.machine.*;
import com.bewitchment.entity.FeuerwurmEntity;
import com.bewitchment.registry.*;

import net.minecraftforge.common.Tags;
import net.minecraftforge.registries.ForgeRegistries;
import java.util.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.storage.loot.*;
import net.minecraft.world.level.storage.loot.parameters.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.*;
import net.minecraft.world.level.Level;
import net.minecraft.core.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.*;
import net.minecraft.server.level.ServerLevel;
import java.util.stream.Collectors;

public final class SealedEvilBoxItem extends Item {
    public SealedEvilBoxItem(){super(new Properties());}
    public static boolean usable(boolean alive,boolean spectator,boolean sneaking){return alive && !spectator && !sneaking;}
    @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
        ItemStack held=player.getItemInHand(hand);
        if(!usable(player.isAlive(),player.isSpectator(),player.isShiftKeyDown()))return InteractionResultHolder.pass(held);
        if(level.isClientSide)return InteractionResultHolder.success(held);
        SealedBoxPlan plan=SealedBoxPlan.random(player.getRandom());
        if(!available(plan))return InteractionResultHolder.fail(held);
        held.shrink(1); // Consume the used hand, including creative, as a single server operation.
        player.getInventory().setChanged();
        apply((ServerLevel)level,player,plan);
        level.playSound(null,player.blockPosition(),SoundEvents.EVOKER_CAST_SPELL,SoundSource.PLAYERS,5,1);
        return InteractionResultHolder.consume(held);
    }
    private static boolean accessory(Item item) {
        ResourceLocation id = ForgeRegistries.ITEMS.getKey(item);
        return id != null && "bewitchment".equals(id.getNamespace())
                && java.util.Set.of("fortunes_favor","triskelion","gluttons_sash","nazar","token_of_remedies","horseshoe","girdle_of_the_dryads","hellish_bauble","vampiric_amulet","hecates_visage").contains(id.getPath());
    }
    public static boolean available(SealedBoxPlan plan){
        for(var gift:plan.gifts){var item=ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(gift.id));if(item==null||item==Items.AIR)return false;}
        for(var spawn:plan.spawns)if(!ForgeRegistries.ENTITY_TYPES.containsKey(ResourceLocation.parse(spawn.id)))return false;
        for(var effect:plan.potions)if(ForgeRegistries.MOB_EFFECTS.getValue(ResourceLocation.parse(effect.id))==null)return false;
        return plan.outcome!=1||ForgeRegistries.ITEMS.getValues().stream().anyMatch(SealedEvilBoxItem::accessory);
    }
    private static void give(Player player,ItemStack stack){if(!stack.isEmpty() && !player.getInventory().add(stack))player.drop(stack,false);}
    private static ItemStack gift(String id,int count){Item item=ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(id));return item==null?ItemStack.EMPTY:new ItemStack(item,count);}
    private static void potion(Player player,MobEffect effect,int ticks,int amplifier){player.addEffect(new MobEffectInstance(effect,ticks,amplifier));}
    private static void apply(ServerLevel world,Player player,SealedBoxPlan plan){
        for(SealedBoxPlan.Gift gift:plan.gifts)give(player,gift(gift.id,gift.count));
        for(SealedBoxPlan.Potion effect:plan.potions){MobEffect type=ForgeRegistries.MOB_EFFECTS.getValue(ResourceLocation.parse(effect.id));if(type!=null)potion(player,type,effect.ticks,effect.amplifier);}
        switch(plan.outcome){
            case 0:
                LootParams params = new LootParams.Builder(world)
                        .withLuck(player.getLuck())
                        .withParameter(LootContextParams.ORIGIN, player.position())
                        .withParameter(LootContextParams.THIS_ENTITY, player)
                        .create(LootContextParamSets.CHEST);
                var table = world.getServer().getLootData().getLootTable(BuiltInLootTables.DESERT_PYRAMID);
                for (ItemStack stack : table.getRandomItems(params, player.getRandom().nextLong())) give(player, stack);
                break;
            case 1:
                List<Item> accessories=ForgeRegistries.ITEMS.getValues().stream().filter(i->accessory(i))
                    .sorted(Comparator.comparing(i -> ForgeRegistries.ITEMS.getKey(i).toString())).collect(Collectors.toList());
                if(!accessories.isEmpty())give(player,new ItemStack(accessories.get(player.getRandom().nextInt(accessories.size()))));break;

            case 4:
                for(Block block:ForgeRegistries.BLOCKS.getValues())if(block.defaultBlockState().is(Tags.Blocks.ORES) && block.asItem()!=Items.AIR)player.drop(new ItemStack(block),false);break;
            case 7:give(player,ContractTasks.random(ModItems.CONTRACT.get(),player.getRandom()));break;
            case 14:world.setWeatherParameters(0,plan.weatherTicks,true,true);break;
            case 15:world.setDayTime(SealedBoxPlan.midnight(world.getDayTime()));break;

            case 22:
                LightningBolt bolt=EntityType.LIGHTNING_BOLT.create(world);
                if(bolt!=null){bolt.moveTo(player.getX(),player.getY(),player.getZ());bolt.setVisualOnly(true);world.addFreshEntity(bolt);}break;
            case 25:
                for(BlockPos pos:BlockPos.betweenClosed(player.blockPosition().offset(-1,0,-1),player.blockPosition().offset(1,2,1)))
                    if(pos.getY()>=world.getMinBuildHeight() && pos.getY()<world.getMaxBuildHeight() && LoadedChunks.at(world, pos) && world.getBlockState(pos).canBeReplaced()
                        && player.getAbilities().mayBuild && world.mayInteract(player,pos) && player.mayUseItemAt(pos,Direction.DOWN,ItemStack.EMPTY))world.setBlockAndUpdate(pos,Blocks.COBWEB.defaultBlockState());
                break;
            default:break;
        }
        for(SealedBoxPlan.Gift spawn:plan.spawns)spawn(world,player,spawn,plan.outcome==12);
    }
    private static void spawn(ServerLevel world,Player player,SealedBoxPlan.Gift request,boolean spectral){
        if(!ForgeRegistries.ENTITY_TYPES.containsKey(ResourceLocation.parse(request.id)))return;
        EntityType<?> type=ForgeRegistries.ENTITY_TYPES.getValue(ResourceLocation.parse(request.id));
        if(type==null || world.getDifficulty()==Difficulty.PEACEFUL && type.getCategory()==MobCategory.MONSTER)return;
        for(int i=0;i<request.count;i++){
            Entity entity=type.create(world);if(entity==null)continue;
            SealedBoxPlan.place(()->{
                double spread=request.id.equals("minecraft:bat") || request.id.equals("bewitchment:raven")?1:2;
                entity.moveTo(player.getX()+player.getRandom().nextGaussian()*spread,player.getY()+(spread==1?1:.5),player.getZ()+player.getRandom().nextGaussian()*spread,0,0);
                BlockPos pos=entity.blockPosition();
                if(pos.getY()<world.getMinBuildHeight() || entity.getBoundingBox().maxY>world.getMaxBuildHeight() || !LoadedChunks.cover(world, BlockPos.containing(entity.getBoundingBox().minX,pos.getY(),entity.getBoundingBox().minZ),BlockPos.containing(entity.getBoundingBox().maxX,pos.getY(),entity.getBoundingBox().maxZ))
                    || !world.getWorldBorder().isWithinBounds(entity.getBoundingBox()) || !world.noCollision(entity))return false;
                if(entity instanceof Mob){Mob mob=(Mob)entity;mob.finalizeSpawn(world,world.getCurrentDifficultyAt(pos),MobSpawnType.MOB_SUMMONED,null,null);
                    if(spectral && mob instanceof FeuerwurmEntity)((FeuerwurmEntity)mob).summon(null,1200,((FeuerwurmEntity)mob).skin());
                    if(type.getCategory()==MobCategory.MONSTER && !request.id.equals("minecraft:cave_spider") && !request.id.equals("minecraft:silverfish"))mob.setTarget(player);
                }
                return world.addFreshEntity(entity);
            });
        }
    }
}

