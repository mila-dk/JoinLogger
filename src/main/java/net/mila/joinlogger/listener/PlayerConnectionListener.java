package net.mila.joinlogger.listener;

import net.mila.joinlogger.JoinLoggerPlugin;
import net.mila.joinlogger.config.PluginSettings;
import net.mila.joinlogger.text.MessageFormatter;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bukkit.FireworkEffect;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.meta.FireworkMeta;

import java.time.Duration;

public final class PlayerConnectionListener implements Listener {
    private final JoinLoggerPlugin plugin;

    public PlayerConnectionListener(JoinLoggerPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        PluginSettings settings = plugin.settings();
        if (settings.leaveMessageEnabled()) {
            if (settings.leaveMessage() == null) {
                plugin.getLogger().warning("Missing LeaveMSG in config.yml");
                return;
            }
            event.quitMessage(format(settings.leaveMessage(), event.getPlayer()));
        }
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        PluginSettings settings = plugin.settings();
        Player player = event.getPlayer();

        if (settings.joinTitleEnabled() && (settings.title() == null || settings.subtitle() == null)) {
            plugin.getLogger().warning("Missing Title or Subtitle in config.yml");
        }
        if ((settings.joinTitleEnabled() && settings.title() != null && settings.subtitle() != null)
                || settings.fireworkEnabled()) {
            player.getScheduler().run(plugin, task -> showJoinEffects(player, settings), null);
        }

        if (settings.joinMessageEnabled()) {
            if (settings.joinMessage() == null) {
                plugin.getLogger().warning("Missing JoinMSG in config.yml");
                return;
            }
            event.joinMessage(format(settings.joinMessage(), player));
        }
    }

    private void showJoinEffects(Player player, PluginSettings settings) {
        if (settings.joinTitleEnabled() && settings.title() != null && settings.subtitle() != null) {
            player.showTitle(Title.title(
                    format(settings.title(), player),
                    format(settings.subtitle(), player),
                    Title.Times.times(
                            Duration.ofMillis(settings.titleFadeInTicks() * 50L),
                            Duration.ofMillis(settings.titleStayTicks() * 50L),
                            Duration.ofMillis(settings.titleFadeOutTicks() * 50L)
                    )
            ));
        }

        if (settings.fireworkEnabled()) {
            Firework firework = player.getWorld().spawn(player.getLocation(), Firework.class);
            FireworkMeta metadata = firework.getFireworkMeta();
            metadata.addEffect(FireworkEffect.builder()
                    .withColor(settings.fireworkColor())
                    .with(settings.fireworkType())
                    .withTrail()
                    .build());
            metadata.setPower(settings.fireworkPower());
            firework.setFireworkMeta(metadata);
        }
    }

    private static Component format(String message, Player player) {
        return MessageFormatter.deserialize(message.replace("%player%", player.getName()));
    }
}
