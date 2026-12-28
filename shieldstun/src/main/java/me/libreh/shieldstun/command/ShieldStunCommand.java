package me.libreh.shieldstun.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import me.libreh.shieldstun.api.ShieldStunHelper;
import me.libreh.shieldstun.config.ConfigManager;
import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.PermissionLevel;

import static net.minecraft.commands.Commands.literal;

public class ShieldStunCommand {
    private static final Component STUNS_ARE = Component.literal("Stuns are ");
    private static final Component STUNS_HAVE = Component.literal("Stuns have been ");
    private static final Component ENABLED = Component.literal("enabled").withStyle(ChatFormatting.GREEN);
    private static final Component DISABLED = Component.literal("disabled").withStyle(ChatFormatting.RED);

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(literal("shieldstun")
                .executes(ShieldStunCommand::about)
                .then(literal("reload")
                        .requires(PermissionPredicates.require(Identifier.fromNamespaceAndPath("shieldstun", "reload"), PermissionLevel.ADMINS))
                        .executes(context -> reloadConfig(context.getSource())))
                .then(literal("status")
                        .requires(PermissionPredicates.require(Identifier.fromNamespaceAndPath("shieldstun", "status"), true))
                        .executes(context -> stunStatus(context.getSource())))
                .then(literal("enable")
                        .requires(PermissionPredicates.require(Identifier.fromNamespaceAndPath("shieldstun", "enable"), PermissionLevel.ADMINS))
                        .executes(context -> enableStuns(context.getSource())))
                .then(literal("disable")
                        .requires(PermissionPredicates.require(Identifier.fromNamespaceAndPath("shieldstun", "disable"), PermissionLevel.ADMINS))
                        .executes(context -> disableStuns(context.getSource()))));
    }

    private static int about(CommandContext<CommandSourceStack> context) {
        var meta = FabricLoader.getInstance().getModContainer("shieldstun").orElseThrow().getMetadata();
        Component message = Component.literal(meta.getName() + " v" + meta.getVersion().getFriendlyString());
        context.getSource().sendSuccess(() -> message, false);
        return Command.SINGLE_SUCCESS;
    }

    private static int reloadConfig(CommandSourceStack source) {
        if (ConfigManager.load()) {
            ShieldStunHelper.setEnabled(ConfigManager.getConfig().enableStuns);
            source.sendSuccess(() -> Component.literal("Reloaded config!"), false);
        } else {
            source.sendFailure(Component.literal("Failed to reload the config! Check server console for more info.").withStyle(ChatFormatting.RED));
        }
        return Command.SINGLE_SUCCESS;
    }

    private static int stunStatus(CommandSourceStack source) {
        Component status;
        if (ConfigManager.getConfig().enableStuns) {
            status = ENABLED.copy();
        } else {
            status = DISABLED.copy();
        }
        Component message = STUNS_ARE.copy().append(status);
        source.sendSuccess(() -> message, false);
        return Command.SINGLE_SUCCESS;
    }

    private static int enableStuns(CommandSourceStack source) {
        ConfigManager.getConfig().enableStuns = true;
        ConfigManager.save();
        ShieldStunHelper.setEnabled(true);
        Component message = STUNS_HAVE.copy().append(ENABLED.copy());
        source.sendSuccess(() -> message, false);
        return Command.SINGLE_SUCCESS;
    }

    private static int disableStuns(CommandSourceStack source) {
        ConfigManager.getConfig().enableStuns = false;
        ConfigManager.save();
        ShieldStunHelper.setEnabled(false);
        Component message = STUNS_HAVE.copy().append(DISABLED.copy());
        source.sendSuccess(() -> message, false);
        return Command.SINGLE_SUCCESS;
    }
}