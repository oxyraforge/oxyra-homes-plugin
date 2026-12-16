package ru.oxyra.oxyraHomesPlugin.command;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.oxyra.oxyraHomesPlugin.dto.PlayerLocation;

public class SetHomeCommand implements BasicCommand {
    @Override
    public void execute(CommandSourceStack source, String[] args) throws CommandSyntaxException {
        CommandSender sender = source.getSender();

        if (sender instanceof Player player) {
            String playerName = player.getName();
            Location location = player.getLocation();
            int x = location.getBlockX();
            int y = location.getBlockY();
            int z = location.getBlockZ();
            PlayerLocation playerLocation = new PlayerLocation(playerName,x,y,z);
            player.sendMessage(playerLocation.toString());
        } else {
            sender.sendMessage("Команда только для игроков");
        }

    }




}
