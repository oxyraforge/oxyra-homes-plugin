
package ru.oxyra.oxyraHomesPlugin.command;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import ru.oxyra.oxyraHomesPlugin.OxyraHomesPlugin;

public class HomeCommand implements BasicCommand {

    private final OxyraHomesPlugin plugin;

    public HomeCommand(OxyraHomesPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void execute(CommandSourceStack source, String[] args) {
        if (!(source.getSender() instanceof Player player)) {
            return;
        }

        String path = "homes." + player.getUniqueId();

        if (!plugin.getHomes().contains(path)) {
            player.sendMessage("§cУ тебя ещё нет дома!");
            return;
        }

        String worldName = plugin.getHomes().getString(path + ".world");
        World world = Bukkit.getWorld(worldName);

        if (world == null) {
            player.sendMessage("§cМир твоего дома не найден!");
            return;
        }

        Location home = new Location(
                world,
                plugin.getHomes().getDouble(path + ".x"),
                plugin.getHomes().getDouble(path + ".y"),
                plugin.getHomes().getDouble(path + ".z"),
                (float) plugin.getHomes().getDouble(path + ".yaw"),
                (float) plugin.getHomes().getDouble(path + ".pitch")
        );

        player.teleport(home);
        player.sendMessage("§aТы телепортирован домой!");
    }
}
