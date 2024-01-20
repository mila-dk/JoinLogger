package net.manse.joinleaveplugin;

import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.util.StringUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JoinLoggerConfigCmd implements CommandExecutor, TabCompleter {

    private final JoinLogger main;

    public JoinLoggerConfigCmd(JoinLogger main) {
        this.main = main;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {
        if (sender instanceof Player) {
            if (args.length == 1) {
                String arg = args[0];
                if (arg.equalsIgnoreCase("rl") || arg.equalsIgnoreCase("reload")) {
                    if (sender.hasPermission("JoinLogger.admin.config.reload")) {
                        main.saveDefaultConfig();
                        main.reloadConfig();
                        sender.sendMessage(ChatColor.GREEN + "Successfully reloaded the config!");
                        return true;
                    } else {
                        sender.sendMessage(ChatColor.RED + "You don't have access");
                    }
                } else if (arg.equalsIgnoreCase("get") || arg.equalsIgnoreCase("grep")) {
                    if (sender.hasPermission("JoinLogger.admin.config.getConfig")) {
                        // Displaying the header with Discord link
                        sender.sendMessage("# <----------------------------------> #");
                        sender.sendMessage("# <            JoinLogger config file           > #");
                        sender.sendMessage("# <----------------------------------> #");
                        TextComponent discordLink = new TextComponent("# <   Our discord discord.gg/NUKknRGk8     > #");
                        discordLink.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://discord.gg/NUKknRGkmB"));
                        sender.spigot().sendMessage(discordLink);
                        sender.sendMessage("# <----------------------------------> #");
                        sender.sendMessage(" ");

                        // Displaying join and leave messages
                        String joinMSG = main.getConfig().getString("JoinMSG");
                        if (joinMSG != null) {
                            joinMSG = ChatColor.translateAlternateColorCodes('&', joinMSG);
                            joinMSG = joinMSG.replace("%player%", sender.getName());

                            if (main.getConfig().getBoolean("Join-message")) {
                                sender.sendMessage("Join msg: " + joinMSG);
                            } else {
                                sender.sendMessage("Join msg: " + ChatColor.UNDERLINE + "disabled");
                            }
                        }

                        String leaveMSG = main.getConfig().getString("LeaveMSG");
                        if (leaveMSG != null) {
                            leaveMSG = ChatColor.translateAlternateColorCodes('&', leaveMSG);
                            leaveMSG = leaveMSG.replace("%player%", sender.getName());

                            if (main.getConfig().getBoolean("Leave-message")) {
                                sender.sendMessage("Leave msg: " + leaveMSG);
                            } else {
                                sender.sendMessage("Leave msg: " + ChatColor.UNDERLINE + "disabled");
                            }
                        }
                        sender.sendMessage(" ");
                        sender.sendMessage("Placeholder's:");
                        sender.sendMessage("  %player%");
                        sender.sendMessage("  &" + ChatColor.MAGIC + "1");
                        sender.sendMessage("  ");

                        // Displaying firework settings
                        if (main.getConfig().getBoolean("FireworkOnJoin")) {
                            sender.sendMessage("Firework-on-join: Enabled");
                            int power = main.getConfig().getInt("FireworkPower");
                            if (power > 0 && power < 4) {
                                sender.sendMessage("Firework Power: " + power);
                            } else {
                                sender.sendMessage("Firework Power: " + ChatColor.YELLOW + "[WARNING] Power Is Over MAXIMUM. Maximum Is 3 ");
                            }
                            sender.sendMessage("Firework Color: " + main.getConfig().getString("FireworkColor"));
                            sender.sendMessage("Firework Type: " + main.getConfig().getString("FireworkType"));
                            sender.sendMessage(" ");
                        } else {
                            sender.sendMessage("Firework-on-join: Disabled");
                            sender.sendMessage(" ");
                        }

                        // Displaying join title settings
                        if (main.getConfig().getBoolean("JoinTitle")) {
                            sender.sendMessage("JoinTitle: Enabled");
                            sender.sendMessage(" ");
                            String title = main.getConfig().getString("Title");
                            title = title.replace("%player%", sender.getName());
                            title = ChatColor.translateAlternateColorCodes('&', title);

                            String subT = main.getConfig().getString("Subtitle");
                            subT = subT.replace("%player%", sender.getName());
                            subT = ChatColor.translateAlternateColorCodes('&', subT);
                            sender.sendMessage("Title: " + title);
                            sender.sendMessage("Subtitle: " + subT);

                            sender.sendMessage("fadeInTitle: " + ticksToSec(main.getConfig().getInt("fadeInTitle")) + "s. ticks: " + main.getConfig().getInt("fadeInTitle"));
                            sender.sendMessage("stayInTitle: " + ticksToSec(main.getConfig().getInt("stayInTitle")) + "s. ticks: " + main.getConfig().getInt("stayInTitle"));
                            sender.sendMessage("fadeOutTitle: " + ticksToSec(main.getConfig().getInt("fadeOutTitle")) + "s. ticks: " + main.getConfig().getInt("fadeOutTitle"));

                        } else {
                            sender.sendMessage("JoinTitle: Disabled");
                            sender.sendMessage(" ");
                        }
                    } else {
                        sender.sendMessage(ChatColor.RED + "You don't have access");
                    }
                }
            }
        }
        return false;
    }

    public int ticksToSec(int i) {
        return i / 20;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length == 1) {
            if (sender.hasPermission("JoinLogger.admin.config.reload") || sender.hasPermission("JoinLogger.admin.config.getConfig")) {
                return StringUtil.copyPartialMatches(args[0], Arrays.asList("reload", "rl", "grep", "get"), new ArrayList<>());
            } else {
                return null;
            }
        }
        return null;
    }
}
