package ru.oxyra.oxyraHomesPlugin;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;
import ru.oxyra.oxyraHomesPlugin.command.SetHomeCommand;

public final class OxyraHomesPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLifecycleManager().registerEventHandler(
                LifecycleEvents.COMMANDS,
                event -> event.registrar().register(
                        "sethome",
                        new SetHomeCommand()
                )
        );
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
