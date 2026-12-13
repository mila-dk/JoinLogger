package net.mila.joinlogger.config;

import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.Locale;

public record PluginSettings(
        boolean joinMessageEnabled,
        String joinMessage,
        boolean leaveMessageEnabled,
        String leaveMessage,
        boolean joinTitleEnabled,
        String title,
        String subtitle,
        int titleFadeInTicks,
        int titleStayTicks,
        int titleFadeOutTicks,
        boolean fireworkEnabled,
        int fireworkPower,
        Color fireworkColor,
        FireworkEffect.Type fireworkType
) {
    public static PluginSettings from(FileConfiguration config) {
        return new PluginSettings(
                config.getBoolean("Join-message"),
                config.getString("JoinMSG"),
                config.getBoolean("Leave-message"),
                config.getString("LeaveMSG"),
                config.getBoolean("JoinTitle"),
                config.getString("Title"),
                config.getString("Subtitle"),
                config.getInt("fadeInTitle"),
                config.getInt("stayInTitle"),
                config.getInt("fadeOutTitle"),
                config.getBoolean("FireworkOnJoin"),
                Math.max(0, Math.min(3, config.getInt("FireworkPower"))),
                parseFireworkColor(config.getString("FireworkColor")),
                parseFireworkType(config.getString("FireworkType"))
        );
    }

    private static Color parseFireworkColor(String value) {
        if (value == null) {
            return Color.AQUA;
        }
        return switch (value.toUpperCase(Locale.ROOT)) {
            case "RED" -> Color.RED;
            case "YELLOW" -> Color.YELLOW;
            case "PURPLE" -> Color.PURPLE;
            case "GREEN" -> Color.GREEN;
            case "BLUE" -> Color.BLUE;
            case "LIME" -> Color.LIME;
            case "BLACK" -> Color.BLACK;
            case "MAROON" -> Color.MAROON;
            default -> Color.AQUA;
        };
    }

    private static FireworkEffect.Type parseFireworkType(String value) {
        if (value == null) {
            return FireworkEffect.Type.STAR;
        }
        try {
            return FireworkEffect.Type.valueOf(value.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException exception) {
            return FireworkEffect.Type.STAR;
        }
    }
}
