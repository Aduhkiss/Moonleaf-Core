package net.moonleafmc.moonleafCore;

import net.moonleafmc.moonleafCore.essential.EssentialEngine;
import net.moonleafmc.moonleafCore.staffchat.StaffChat;
import org.bukkit.plugin.java.JavaPlugin;

public final class MoonleafCore extends JavaPlugin {

    private static MoonleafCore instance;

    @Override
    public void onEnable() {
        // Plugin startup logic
        MoonleafCore.instance = this;
        saveDefaultConfig();

        new StaffChat();
        new EssentialEngine();
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public static MoonleafCore getInstance() {
        return instance;
    }
}
