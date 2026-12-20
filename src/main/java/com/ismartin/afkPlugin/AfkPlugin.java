package com.ismartin.afkPlugin;

import com.ismartin.afkPlugin.commands.AfkCommand;
import com.ismartin.afkPlugin.listeners.AfkListener;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class AfkPlugin extends JavaPlugin {

    private final Set<UUID> jugadoresAfk = new HashSet<>();


    public void reloadConfig() {
        super.reloadConfig();
    }


    @Override
    public void onEnable() {
        // Plugin startup logic
        saveDefaultConfig();

        AfkCommand afkCommand = new AfkCommand(jugadoresAfk, this);
        getServer().getPluginManager().registerEvents(new AfkListener(jugadoresAfk, this), this);
        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event ->  {
            event.registrar().register(afkCommand.create());
        });


    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        jugadoresAfk.clear();
    }
}