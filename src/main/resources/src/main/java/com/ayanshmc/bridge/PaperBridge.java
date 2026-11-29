package com.ayanshmc.bridge;

import org.bukkit.plugin.java.JavaPlugin;

public final class PaperBridge extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("AYANSHMC PAPER BRIDGE ENABLED!");
        getLogger().info("AI Server Manager bridge is starting.");
    }

    @Override
    public void onDisable() {
        getLogger().info("AYANSHMC PAPER BRIDGE DISABLED!");
    }
}
