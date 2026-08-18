package net.moonleafmc.moonleafCore.cmd;

import net.moonleafmc.moonleafCore.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class HealCmd implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(MessageUtil.error("Usage: /heal <player>"));
                return true;
            }
            Player player = (Player) sender;
            heal(player);
            player.sendMessage(MessageUtil.success("You have been healed."));
            return true;
        }

        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            sender.sendMessage(MessageUtil.error("Player not found."));
            return true;
        }

        heal(target);
        target.sendMessage(MessageUtil.success("You have been healed."));
        sender.sendMessage(MessageUtil.success("Healed " + target.getName() + "."));
        return true;
    }

    private void heal(Player player) {
        player.setHealth(player.getMaxHealth());
        player.setFoodLevel(20);
        player.setSaturation(20);
    }
}
