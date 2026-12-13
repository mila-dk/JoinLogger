package net.mila.joinlogger;

import net.mila.joinlogger.command.ConfigCommand;
import net.mila.joinlogger.config.PluginSettings;
import net.mila.joinlogger.listener.PlayerConnectionListener;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public final class JoinLoggerPlugin extends JavaPlugin {
    private volatile PluginSettings settings;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        reloadPluginConfig();
        getServer().getPluginManager().registerEvents(new PlayerConnectionListener(this), this);

        ConfigCommand configCommand = new ConfigCommand(this);
        PluginCommand command = Objects.requireNonNull(getCommand("config"), "config command is missing from plugin.yml");
        command.setExecutor(configCommand);
        command.setTabCompleter(configCommand);
    }

    public PluginSettings settings() {
        return Objects.requireNonNull(settings, "Plugin settings have not been loaded");
    }

    public synchronized void reloadPluginConfig() {
        reloadConfig();
        settings = PluginSettings.from(getConfig());
    }
}
