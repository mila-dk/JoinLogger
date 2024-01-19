package net.manse.joinleaveplugin;

import org.bukkit.ChatColor;
import org.bukkit.FireworkEffect;
import org.bukkit.FireworkEffect.Type;
import org.bukkit.block.data.type.Fire;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.Color;

public class JoinLoggerListener implements Listener {

    private JoinLogger main;

    public JoinLoggerListener(JoinLogger main) {
        this.main = main;
    }

    @EventHandler
    public void onleave(PlayerQuitEvent e) {
        if (main.getConfig().getBoolean("Leave-message")) {
            Player player = e.getPlayer();
            String quitMsg = main.getConfig().getString("LeaveMSG");
            if (quitMsg != null) {
                quitMsg = ChatColor.translateAlternateColorCodes('&', quitMsg);

                quitMsg = quitMsg.replace("%player%", player.getName());

                e.setQuitMessage(quitMsg);
            } else {
                System.out.println("ERROR-Could not find Specified LeaveMsg in config.yml, supposed to be: 'LeaveMSG' !");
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

                msg = msg.replace("%player%",e.getPlayer().getName());
                msg = ChatColor.translateAlternateColorCodes('&', msg);
                subTitle = subTitle.replace("%player%",e.getPlayer().getName());
                subTitle = ChatColor.translateAlternateColorCodes('&', subTitle);

                e.getPlayer().sendTitle(msg, subTitle, in, stay, out);
            }
        }


        if (main.getConfig().getBoolean("FireworkOnJoin")) {
            Color fireworkColor = Color.AQUA;
            Type type = Type.STAR;
            String ConfigType = main.getConfig().getString("FireworkType");
            String colors = main.getConfig().getString("FireworkColor");
            if (ConfigType == null || colors == null) {
                return;
            }

            if (ConfigType.equalsIgnoreCase("CREEPER")) {
                type = Type.CREEPER;
            } else if (ConfigType.equalsIgnoreCase("BURST")) {
                type = Type.BURST;
            } else if (ConfigType.equalsIgnoreCase("BALL")) {
                type = Type.BALL;
            } else if (ConfigType.equalsIgnoreCase("BALL_LARGE")) {
                type = Type.BALL_LARGE;
            }

            if (colors.equalsIgnoreCase("RED")) {
                fireworkColor = Color.RED;
            } else if (colors.equalsIgnoreCase("YELLOW")) {
                fireworkColor = Color.YELLOW;
            } else if (colors.equalsIgnoreCase("PURPLE")) {
                fireworkColor = Color.PURPLE;
            } else if (colors.equalsIgnoreCase("GREEN")) {
                fireworkColor = Color.GREEN;
            } else if (colors.equalsIgnoreCase("BLUE")) {
                fireworkColor = Color.BLUE;
            } else if (colors.equalsIgnoreCase("LIME")) {
                fireworkColor = Color.LIME;
            } else if (colors.equalsIgnoreCase("BLACK")) {
                fireworkColor = Color.BLACK;
            } else if (colors.equalsIgnoreCase("MAROON")) {
                fireworkColor = Color.MAROON;
            }


            Firework firework = e.getPlayer().getWorld().spawn(e.getPlayer().getLocation(), Firework.class);
            FireworkMeta meta = firework.getFireworkMeta();
            meta.addEffect(FireworkEffect.builder().withColor(fireworkColor).with(type).withTrail().build());
            meta.setPower(main.getConfig().getInt("FireworkPower"));
            firework.setFireworkMeta(meta);
        }
        if (main.getConfig().getBoolean("Join-message")) {
            Player player = e.getPlayer();
            String joinMsg = main.getConfig().getString("JoinMSG");
            if (joinMsg != null) {
                joinMsg = ChatColor.translateAlternateColorCodes('&', joinMsg);

                joinMsg = joinMsg.replace("%player%", player.getName());

                e.setJoinMessage(joinMsg);
            } else {
                System.out.println("ERROR-Could not find Specified JoinMsg in config.yml, supposed to be: 'JoinMSG' !");
            }
        }
    }




}