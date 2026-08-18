package net.moonleafmc.moonleafCore.staffchat;

import net.moonleafmc.moonleafCore.MiniPlugin;
import net.moonleafmc.moonleafCore.MoonleafCore;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class StaffChat extends MiniPlugin {

    public StaffChat() {
        super("Staff Chat", "Atticus Zambrana");
    }

    @Override
    public void register() {
        MoonleafCore.getInstance().getCommand("s").setExecutor(new SCmd(this));
        MoonleafCore.getInstance().getCommand("m").setExecutor(new MCmd(this));
    }

    //TODO: Don't use name, use UUID or a custom profile based system, please this is fucking stupid
    public void sendMessage(ChatChannel channel, String message, String senderName) {
        for(Player pl : Bukkit.getOnlinePlayers()) {
            if(pl.hasPermission(channel.getPermission())) {
                pl.sendMessage(channel.getFormat().replace("{caller}", senderName).replace("{message}", message));
            }
        }
    }
}
