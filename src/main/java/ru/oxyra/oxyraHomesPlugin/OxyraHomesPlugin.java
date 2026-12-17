
package ru.oxyra.oxyraHomesPlugin;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.configuration.file.YamlConfiguration;
import ru.oxyra.oxyraHomesPlugin.command.HomeCommand;
import ru.oxyra.oxyraHomesPlugin.command.SetHomeCommand;

import java.io.File;
import java.io.IOException;

public final class OxyraHomesPlugin extends JavaPlugin {

    private File homesFile;
    private YamlConfiguration homes;

    @Override
    public void onEnable() {
        if (!getDataFolder().exists()) {
            getDataFolder().mkdirs();
        }

        homesFile = new File(getDataFolder(), "homes.yml");

        if (!homesFile.exists()) {
            saveResource("homes.yml", false);
        }

        homes = YamlConfiguration.loadConfiguration(homesFile);

        registerCommand("sethome", new SetHomeCommand(this));
        registerCommand("home", new HomeCommand(this));

        getLogger().info("OxyraHomesPlugin enabled!");
    }

    public YamlConfiguration getHomes() {
        return homes;
    }

    public void saveHomes() {
        try {
            homes.save(homesFile);
        } catch (IOException e) {
            getLogger().severe("Failed to save homes.yml!");
            e.printStackTrace();
        }
    }
}
