package net.moonleafmc.moonleafCore.staffchat;

import net.moonleafmc.moonleafCore.util.MessageUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class MCmd implements CommandExecutor {

    private final StaffChat staffChat;

    public MCmd(StaffChat staffChat) {
        this.staffChat = staffChat;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sender.sendMessage(MessageUtil.error("Usage: /m <message>"));
            return true;
        }

        String message = String.join(" ", args);
        String senderName = sender instanceof Player ? ((Player) sender).getName() : "Console";

        staffChat.sendMessage(ChatChannel.MANAGEMENT, message, senderName);
        return true;
    }
}
