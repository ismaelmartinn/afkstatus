package com.ismartin.afkPlugin.listeners;

import com.ismartin.afkPlugin.AfkPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.Set;
import java.util.UUID;

public class AfkListener implements Listener {
    private final Set<UUID> jugadoresAfk;
    private final AfkPlugin plugin;

    public AfkListener(Set<UUID> jugadoresAfk, AfkPlugin plugin) {
        this.jugadoresAfk = jugadoresAfk;
        this.plugin = plugin;
    }


    @EventHandler
    public void afkDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        if (jugadoresAfk.contains(player.getUniqueId())) {
            event.setCancelled(true);
        }
    }
    @EventHandler
    public void moveCancelAfk(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        var server = Bukkit.getServer();
        var configMessage = plugin.getConfig();
        if (jugadoresAfk.contains(player.getUniqueId()) && event.hasChangedBlock()) {
            server.sendMessage(
                    Component.text(player.getName(), NamedTextColor.AQUA)
                            .append(Component.text(configMessage.getString("mensajes.ya-no-afk", " ya no está AFK."), NamedTextColor.WHITE))
            );
            player.sendActionBar(
                    Component.text("• ", NamedTextColor.AQUA)
                            .append(Component.text(configMessage.getString("mensajes.ya-no-afk-actionbar", "Ya no estas afk"), NamedTextColor.WHITE))
            );
            jugadoresAfk.remove(player.getUniqueId());
        }
    }

    @EventHandler
    public void quitPlayer(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        jugadoresAfk.remove(player.getUniqueId());
    }
}
