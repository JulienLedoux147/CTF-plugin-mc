package io.github.julienledoux147.ctf;

import org.bukkit.plugin.java.JavaPlugin;

public final class CTF extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("CTFplugin enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("CTFplugin disabled.");
    }
}