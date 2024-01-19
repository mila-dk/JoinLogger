package net.manse.joinleaveplugin;

import org.bukkit.plugin.java.JavaPlugin;

public final class JoinLogger extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        //Config
        getConfig().options().copyDefaults();
        saveDefaultConfig();
        //Command/Events
        getServer().getPluginManager().registerEvents(new JoinLoggerListener(this), this);
        getCommand("config").setExecutor(new JoinLoggerConfigCmd(this));
        getCommand("config").setTabCompleter(new JoinLoggerConfigCmd(this));

    }


    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
