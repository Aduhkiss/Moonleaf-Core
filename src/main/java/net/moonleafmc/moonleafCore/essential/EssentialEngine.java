package net.moonleafmc.moonleafCore.essential;

import net.moonleafmc.moonleafCore.MiniPlugin;
import net.moonleafmc.moonleafCore.MoonleafCore;
import net.moonleafmc.moonleafCore.cmd.*;

public class EssentialEngine extends MiniPlugin {
    public EssentialEngine() {
        super("Essential Engine", "Atticus Zambrana");
    }

    @Override
    public void register() {
        MoonleafCore.getInstance().getCommand("feed").setExecutor(new FeedCmd());
        MoonleafCore.getInstance().getCommand("heal").setExecutor(new HealCmd());
        MoonleafCore.getInstance().getCommand("gamemode").setExecutor(new GamemodeCmd());
        MoonleafCore.getInstance().getCommand("teleport").setExecutor(new TeleportCmd());
        MoonleafCore.getInstance().getCommand("hat").setExecutor(new HatCmd());
        MoonleafCore.getInstance().getCommand("skull").setExecutor(new SkullCmd());
    }
}
