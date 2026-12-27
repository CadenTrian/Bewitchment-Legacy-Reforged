package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.machine.CurseData;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.*;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Legacy operator command, for stored curses with bounded positive durations. */
@Mod.EventBusSubscriber(modid=Bewitchment.MOD_ID)
public final class CurseCommands {
    @SubscribeEvent public static void register(RegisterCommandsEvent event){
        com.mojang.brigadier.builder.RequiredArgumentBuilder<CommandSourceStack,net.minecraft.commands.arguments.selector.EntitySelector> player=Commands.argument("player",EntityArgument.player());
        player.then(Commands.literal("get").executes(ctx->{
            ServerPlayer target=EntityArgument.getPlayer(ctx,"player");CurseData data=PlayerCurses.read(target);
            StringBuilder text=new StringBuilder();for(CurseData.Kind kind:data.active()){if(text.length()>0)text.append(", ");text.append(kind.id).append(" (").append(data.remaining(kind)).append(" ticks)");}
            ctx.getSource().sendSuccess(new TranslatableComponent("commands.bewitchment.curse.list",target.getDisplayName(),text.length()==0?"[]":text.toString()),false);return data.active().size();
        }));
        player.then(Commands.literal("clear").executes(ctx->{ServerPlayer target=EntityArgument.getPlayer(ctx,"player");CurseData data=PlayerCurses.read(target);int count=data.clear();PlayerCurses.write(target,data);feedback(ctx.getSource(),target,count);return count;}));
        com.mojang.brigadier.builder.LiteralArgumentBuilder<CommandSourceStack> add=Commands.literal("add"),remove=Commands.literal("remove"),cast=Commands.literal("cast");
        for(CurseData.Kind kind:CurseData.Kind.values()){
            add.then(Commands.literal(kind.id).then(Commands.argument("days",IntegerArgumentType.integer(1,CurseData.MAX_DAYS)).executes(ctx->{
                ServerPlayer target=EntityArgument.getPlayer(ctx,"player");CurseData data=PlayerCurses.read(target);int count=data.add(kind,IntegerArgumentType.getInteger(ctx,"days"))?1:0;PlayerCurses.write(target,data);feedback(ctx.getSource(),target,count);return count;
            })));
            cast.then(Commands.literal(kind.id).then(Commands.argument("days",IntegerArgumentType.integer(1,CurseData.MAX_DAYS)).executes(ctx->{
                ServerPlayer caster=ctx.getSource().getPlayerOrException(),target=EntityArgument.getPlayer(ctx,"player");
                CurseCasting.Outcome result=CurseCasting.cast(caster,target,kind,IntegerArgumentType.getInteger(ctx,"days"));
                String status=result==null?"rejected":result.reflected?(result.added?"reflected":"reflected_duplicate"):(result.added?"applied":"duplicate");
                ctx.getSource().sendSuccess(new TranslatableComponent("commands.bewitchment.curse.cast."+status),true);
                return result!=null && (result.added || result.reflected)?1:0;
            })));
            remove.then(Commands.literal(kind.id).executes(ctx->{ServerPlayer target=EntityArgument.getPlayer(ctx,"player");CurseData data=PlayerCurses.read(target);int count=data.remove(kind)?1:0;PlayerCurses.write(target,data);feedback(ctx.getSource(),target,count);return count;}));
        }
        player.then(add).then(remove).then(cast);event.getDispatcher().register(Commands.literal("curse").requires(source->source.hasPermission(2)).then(player));
    }
    private static void feedback(CommandSourceStack source,ServerPlayer target,int count){source.sendSuccess(new TranslatableComponent("commands.bewitchment.curse.changed",count,target.getDisplayName()),true);}
    private CurseCommands(){}
}

