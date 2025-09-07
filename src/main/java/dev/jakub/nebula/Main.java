package dev.jakub.nebula;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Level;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info(Level.WARNING, "Nebula-Framework cannot be enabled");
        Bukkit.getPluginManager().disablePlugin(this);
    }
}
