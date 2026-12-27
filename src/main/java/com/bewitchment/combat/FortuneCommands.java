package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.machine.FortuneData;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.selector.EntitySelector;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class FortuneCommands {
    @SubscribeEvent
    public static void register(RegisterCommandsEvent event) {
        register(event.getDispatcher());
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        RequiredArgumentBuilder<CommandSourceStack, EntitySelector> player =
                Commands.argument("player", EntityArgument.player());
        player.then(
                Commands.literal("get")
                        .executes(
                                ctx -> {
                                    ServerPlayer target = EntityArgument.getPlayer(ctx, "player");
                                    FortuneData data = PlayerFortunes.read(target);
                                    ctx.getSource()
                                            .sendSuccess(
                                                    new TranslatableComponent(
                                                            "commands.bewitchment.fortune.get",
                                                            target.getDisplayName(),
                                                            data.kind() == null
                                                                    ? "[]"
                                                                    : data.kind().key(),
                                                            data.remaining()),
                                                    false);
                                    return data.kind() == null ? 0 : 1;
                                }));
        player.then(
                Commands.literal("remove")
                        .executes(
                                ctx -> {
                                    ServerPlayer target = EntityArgument.getPlayer(ctx, "player");
                                    FortuneData data = PlayerFortunes.read(target);
                                    boolean changed = data.take() != null;
                                    PlayerFortunes.write(target, data);
                                    feedback(ctx.getSource(), target, changed ? "removed" : "none");
                                    return changed ? 1 : 0;
                                }));
        player.then(
                Commands.literal("execute")
                        .executes(
                                ctx -> {
                                    ServerPlayer target = EntityArgument.getPlayer(ctx, "player");
                                    boolean changed = PlayerFortunes.execute(target);
                                    feedback(
                                            ctx.getSource(),
                                            target,
                                            changed ? "executed" : "unavailable");
                                    return changed ? 1 : 0;
                                }));
        LiteralArgumentBuilder<CommandSourceStack> set = Commands.literal("set");
        for (FortuneData.Kind kind : FortuneData.Kind.values())
            for (String id : new String[] {kind.id, kind.key()})
                set.then(
                        Commands.literal(id)
                                .executes(
                                        ctx -> {
                                            ServerPlayer target =
                                                    EntityArgument.getPlayer(ctx, "player");
                                            PlayerFortunes.assign(target, kind);
                                            ctx.getSource()
                                                    .sendSuccess(
                                                            new TranslatableComponent(
                                                                    "commands.bewitchment.fortune.set",
                                                                    target.getDisplayName(),
                                                                    kind.key(),
                                                                    PlayerFortunes.read(target)
                                                                            .remaining()),
                                                            true);
                                            return 1;
                                        }));
        dispatcher.register(
                Commands.literal("fortune")
                        .requires(source -> source.hasPermission(2))
                        .then(player.then(set)));
    }

    private static void feedback(CommandSourceStack source, ServerPlayer target, String outcome) {
        source.sendSuccess(
                new TranslatableComponent(
                        "commands.bewitchment.fortune." + outcome, target.getDisplayName()),
                true);
    }

    private FortuneCommands() {}
}
