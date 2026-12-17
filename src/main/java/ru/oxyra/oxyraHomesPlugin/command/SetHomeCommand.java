
package ru.oxyra.oxyraHomesPlugin.command;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import ru.oxyra.oxyraHomesPlugin.OxyraHomesPlugin;

public class SetHomeCommand implements BasicCommand {

    private final OxyraHomesPlugin plugin;

    public SetHomeCommand(OxyraHomesPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void execute(CommandSourceStack source, String[] args) {
        if (!(source.getSender() instanceof Player player)) {
            return;
        }

        Location location = player.getLocation();
        String path = "homes." + player.getUniqueId();

        plugin.getHomes().set(path + ".world", location.getWorld().getName());
        plugin.getHomes().set(path + ".x", location.getX());
        plugin.getHomes().set(path + ".y", location.getY());
        plugin.getHomes().set(path + ".z", location.getZ());
        plugin.getHomes().set(path + ".yaw", location.getYaw());
        plugin.getHomes().set(path + ".pitch", location.getPitch());

        plugin.saveHomes();

        player.sendMessage("§aДом успешно установлен!");
    }
}
