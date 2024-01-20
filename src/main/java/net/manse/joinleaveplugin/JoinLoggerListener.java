package net.manse.joinleaveplugin;

import org.bukkit.ChatColor;
import org.bukkit.FireworkEffect;
import org.bukkit.FireworkEffect.Type;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.Color;

public class JoinLoggerListener implements Listener {

    private final JoinLogger main;

    public JoinLoggerListener(JoinLogger main) {
        this.main = main;
    }

    @EventHandler
    public void onLeave(PlayerQuitEvent e) {
        if (main.getConfig().getBoolean("Leave-message")) {
            Player player = e.getPlayer();
            String quitMsg = main.getConfig().getString("LeaveMSG");
            if (quitMsg != null) {
                quitMsg = ChatColor.translateAlternateColorCodes('&', quitMsg);
                quitMsg = quitMsg.replace("%player%", player.getName());
                e.setQuitMessage(quitMsg);
            } else {
                System.out.println("ERROR - Could not find specified LeaveMsg in config.yml, supposed to be: 'LeaveMSG'!");
            }
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        if (main.getConfig().getBoolean("JoinTitle")) {
            String msg = main.getConfig().getString("Title");
            String subTitle = main.getConfig().getString("Subtitle");
            int stay = main.getConfig().getInt("stayInTitle");
            int out = main.getConfig().getInt("fadeOutTitle");
            int in = main.getConfig().getInt("fadeInTitle");
            if (msg != null && subTitle != null) {
                msg = msg.replace("%player%", e.getPlayer().getName());
                msg = ChatColor.translateAlternateColorCodes('&', msg);
                subTitle = subTitle.replace("%player%", e.getPlayer().getName());
                subTitle = ChatColor.translateAlternateColorCodes('&', subTitle);
                e.getPlayer().sendTitle(msg, subTitle, in, stay, out);
            }
        }

        if (main.getConfig().getBoolean("FireworkOnJoin")) {
            Color fireworkColor = Color.AQUA;
            Type type = Type.STAR;
            String configType = main.getConfig().getString("FireworkType");
            String colors = main.getConfig().getString("FireworkColor");
            if (configType != null && colors != null) {
                if (configType.equalsIgnoreCase("CREEPER")) {
                    type = Type.CREEPER;
                } else if (configType.equalsIgnoreCase("BURST")) {
                    type = Type.BURST;
                } else if (configType.equalsIgnoreCase("BALL")) {
                    type = Type.BALL;
                } else if (configType.equalsIgnoreCase("BALL_LARGE")) {
                    type = Type.BALL_LARGE;
                }

                switch (colors.toUpperCase()) {
                    case "RED":
                        fireworkColor = Color.RED;
                        break;
                    case "YELLOW":
                        fireworkColor = Color.YELLOW;
                        break;
                    case "PURPLE":
                        fireworkColor = Color.PURPLE;
                        break;
                    case "GREEN":
                        fireworkColor = Color.GREEN;
                        break;
                    case "BLUE":
                        fireworkColor = Color.BLUE;
                        break;
                    case "LIME":
                        fireworkColor = Color.LIME;
                        break;
                    case "BLACK":
                        fireworkColor = Color.BLACK;
                        break;
                    case "MAROON":
                        fireworkColor = Color.MAROON;
                        break;
                }

                Firework firework = e.getPlayer().getWorld().spawn(e.getPlayer().getLocation(), Firework.class);
                FireworkMeta meta = firework.getFireworkMeta();
                meta.addEffect(FireworkEffect.builder().withColor(fireworkColor).with(type).withTrail().build());
                meta.setPower(main.getConfig().getInt("FireworkPower"));
                firework.setFireworkMeta(meta);
            }
        }

        if (main.getConfig().getBoolean("Join-message")) {
            Player player = e.getPlayer();
            String joinMsg = main.getConfig().getString("JoinMSG");
            if (joinMsg != null) {
                joinMsg = ChatColor.translateAlternateColorCodes('&', joinMsg);
                joinMsg = joinMsg.replace("%player%", player.getName());
                e.setJoinMessage(joinMsg);
            } else {
                System.out.println("ERROR - Could not find specified JoinMsg in config.yml, supposed to be: 'JoinMSG'!");
            }
        }
    }
}
