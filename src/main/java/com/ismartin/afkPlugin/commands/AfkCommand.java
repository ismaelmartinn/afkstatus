package com.ismartin.afkPlugin.commands;

import com.ismartin.afkPlugin.AfkPlugin;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.BasicCommand;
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
                .executes(context -> {
                    var server = Bukkit.getServer();
                    var source = context.getSource();
                    var configMessage = plugin.getConfig();

                    if (!(source.getExecutor() instanceof Player player)) {
                        source.getSender().sendMessage(Component.text(configMessage.getString("mensajes.solo-jugadores")));
                        return 0;
                    }

                    if (jugadoresAfk.contains(player.getUniqueId())) {
                        server.sendMessage(
                                Component.text(player.getName(), NamedTextColor.AQUA)
                                        .append(Component.text(configMessage.getString("mensajes.ya-no-afk"), NamedTextColor.WHITE))
                        );
                        jugadoresAfk.remove(player.getUniqueId());
                    } else {
                        server.sendMessage(
                                Component.text(player.getName(), NamedTextColor.AQUA)
                                        .append(Component.text(configMessage.getString("mensajes.afk"), NamedTextColor.WHITE))
                        );
                        jugadoresAfk.add(player.getUniqueId());
                    }
                    return Command.SINGLE_SUCCESS;
                })
                .then(Commands.literal("list")
                        .executes(context -> {
                            var source = context.getSource();
                            var configMessage = plugin.getConfig();
                            boolean isVoid = jugadoresAfk.isEmpty();
                            if (isVoid) {
                                source.getSender().sendMessage(Component.text(configMessage.getString("mensajes.lista-vacia"), NamedTextColor.RED));
                            } else {
                                if (jugadoresAfk.size() == 1) {
                                    String texto = configMessage.getString("mensajes.lista-uno");
                                    String resultado = texto.replace("{cantidad}", Integer.toString(jugadoresAfk.size()));
                                    source.getSender().sendMessage(Component.text(resultado, NamedTextColor.WHITE));
                                } else {
                                    String texto = configMessage.getString("mensajes.lista-varios");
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
                        .executes(context -> {
                            var source = context.getSource();
                            plugin.reloadConfig();
                            source.getSender().sendMessage(Component.text(
                                    "Configuración recargada.",
                                    NamedTextColor.WHITE
                            ));
                            return Command.SINGLE_SUCCESS;
                        })
                )
                .build();
    }



}


