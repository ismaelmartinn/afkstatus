package com.ismartin.afkPlugin.commands;

import com.ismartin.afkPlugin.AfkPlugin;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Set;
import java.util.UUID;

public class AfkCommand {
    private final Set<UUID> jugadoresAfk;
    private final AfkPlugin plugin;
    public AfkCommand(Set<UUID> jugadoresAfk, AfkPlugin plugin) {
        this.jugadoresAfk = jugadoresAfk;
        this.plugin = plugin;
    }



    public LiteralCommandNode<CommandSourceStack> create() {
        return Commands.literal("afk")
                .requires(source -> source.getSender().hasPermission("afkstatus.use"))
                .executes(context -> {
                    var server = Bukkit.getServer();
                    var source = context.getSource();
                    var configMessage = plugin.getConfig();


                    if (!(source.getExecutor() instanceof Player player)) {
                        source.getSender().sendMessage(
                                Component.text()
                                        .append(Component.text("✘ ", NamedTextColor.RED))
                                        .append(Component.text(configMessage.getString("mensajes.solo-jugadores", "El comando solo lo puede ejecutar un jugador."))))
                                ;
                        return 0;
                    }

                    if (jugadoresAfk.contains(player.getUniqueId())) {

                        server.sendMessage(
                                Component.text()
                                        .append(Component.text("☼ ", NamedTextColor.YELLOW))
                                        .append(Component.text(player.getName(), NamedTextColor.AQUA))
                                        .append(Component.text(configMessage.getString("mensajes.ya-no-afk", " ha vuelto."), NamedTextColor.WHITE))
                        );
                        player.sendActionBar(
                                Component.text()
                                        .append(Component.text("☼ ", NamedTextColor.YELLOW))
                                        .append(Component.text(configMessage.getString("mensajes.ya-no-afk-actionbar", "Has vuelto"), NamedTextColor.WHITE))
                        );
                        jugadoresAfk.remove(player.getUniqueId());
                    } else {
                        server.sendMessage(
                                Component.text()
                                        .append(Component.text("⏾ ", NamedTextColor.GOLD))
                                        .append(Component.text(player.getName(), NamedTextColor.AQUA))
                                        .append(Component.text(configMessage.getString("mensajes.afk"," está AFK."), NamedTextColor.WHITE))
                        );
                        player.sendActionBar(
                                Component.text()
                                        .append(Component.text("⏾ ", NamedTextColor.GOLD))
                                        .append(Component.text(configMessage.getString("mensajes.afk-actionbar", "Estás AFK · Muévete para volver"), NamedTextColor.WHITE))
                        );
                        jugadoresAfk.add(player.getUniqueId());
                    }
                    return Command.SINGLE_SUCCESS;
                })
                .then(Commands.literal("list")
                        .executes(context -> {
                            var source = context.getSource();
                            var configMessage = plugin.getConfig();
                            if (jugadoresAfk.isEmpty()) {
                                source.getSender().sendMessage(
                                        Component.text()
                                                .append(Component.text("⏾ ", NamedTextColor.GOLD))
                                                .append(Component.text(configMessage.getString("mensajes.lista-vacia", "No hay nadie AFK ahora mismo."), NamedTextColor.GRAY)))
                                        ;
                            } else {
                                if (jugadoresAfk.size() == 1) {
                                    String texto = configMessage.getString("mensajes.lista-uno", "Hay {cantidad} jugador AFK:");
                                    String resultado = texto.replace("{cantidad}", Integer.toString(jugadoresAfk.size()));
                                    source.getSender().sendMessage(Component.text(resultado, NamedTextColor.WHITE));
                                } else {
                                    String texto = configMessage.getString("mensajes.lista-varios", "Hay {cantidad} jugadores AFK:");
                                    String resultado = texto.replace("{cantidad}", Integer.toString(jugadoresAfk.size()));
                                    source.getSender().sendMessage(Component.text(resultado, NamedTextColor.WHITE));
                                }

                                for (UUID item : jugadoresAfk) {
                                    Player player = Bukkit.getPlayer(item);
                                    if (player != null) {
                                        source.getSender().sendMessage(Component.text(player.getName(), NamedTextColor.AQUA));
                                    }
                                }
                            }
                            return Command.SINGLE_SUCCESS;
                        })
                )
                // Reload config.yml

                .then(Commands.literal("reload")
                        .requires(source -> source.getSender().hasPermission("afkstatus.reload"))
                        .executes(context -> {
                            plugin.reloadConfig();
                            var configMessage = plugin.getConfig();
                            var source = context.getSource();
                            source.getSender().sendMessage(
                                    Component.text()
                                            .append(Component.text("✓ ", NamedTextColor.GREEN))
                                            .append(Component.text(configMessage.getString("mensajes.recargado", "Configuración recargada."),
                                                    NamedTextColor.WHITE))

                            );
                            return Command.SINGLE_SUCCESS;
                        })
                )
                .build();
    }



}


