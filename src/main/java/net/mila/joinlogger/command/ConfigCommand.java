package net.mila.joinlogger.command;

import net.mila.joinlogger.JoinLoggerPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.util.StringUtil;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public final class ConfigCommand implements CommandExecutor, TabCompleter {
    private static final String RELOAD_PERMISSION = "JoinLogger.admin.config.reload";
    private final JoinLoggerPlugin plugin;

    public ConfigCommand(JoinLoggerPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String label,
            @NotNull String[] args
    ) {
        if (args.length != 1) {
            return false;
        }

        if (is(args[0])) {
            if (!sender.hasPermission(RELOAD_PERMISSION)) {
                sender.sendMessage(Component.text("You don't have access", NamedTextColor.RED));
                return true;
            }
            plugin.reloadPluginConfig();
            sender.sendMessage(Component.text("Successfully reloaded the config!", NamedTextColor.GREEN));
            return true;
        }

        return false;
    }

    @Override
    public @NotNull List<String> onTabComplete(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String alias,
            @NotNull String[] args
    ) {
        if (args.length != 1 || !sender.hasPermission(RELOAD_PERMISSION)) {
            return List.of();
        }
        return StringUtil.copyPartialMatches(args[0], List.of("reload", "rl"), new ArrayList<>());
    }

    private static boolean is(String value) {
        return value.equalsIgnoreCase("reload") || value.equalsIgnoreCase("rl");
    }
}
