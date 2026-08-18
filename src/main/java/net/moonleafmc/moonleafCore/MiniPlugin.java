package net.moonleafmc.moonleafCore;

import org.bukkit.Bukkit;
import org.bukkit.event.Listener;

public abstract class MiniPlugin implements Listener {

    private String name;
    private String author;

    public MiniPlugin(String name, String author) {
        this.name = name;
        this.author = author;
        Bukkit.getPluginManager().registerEvents(this, MoonleafCore.getInstance());
        Bukkit.getLogger().info("Moonleaf> " + "[" + name + "] by " + author + " has been enabled!");
        register();
    }

    // Used for registering commands and shit, should be called in the constructor
    public abstract void register();

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }
}
