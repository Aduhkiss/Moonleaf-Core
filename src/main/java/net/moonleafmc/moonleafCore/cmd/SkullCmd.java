package net.moonleafmc.moonleafCore.cmd;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

public class SkullCmd implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(!(sender instanceof Player)) {
            sender.sendMessage("§cThis command can only be used by players.");
            return false;
        }

        if(args.length == 0 || args == null) {
            sender.sendMessage("§cUsage: /skull <player>");
            return false;
        }

        Player caller = (Player) sender;
        OfflinePlayer target = Bukkit.getOfflinePlayer(args[0]);

        ItemStack skull = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) skull.getItemMeta();
        meta.setDisplayName("§b" + target.getName());
        meta.setOwningPlayer(target);
        skull.setItemMeta(meta);

        // give the item to the player
        caller.getInventory().addItem(skull);

        // if the player's inventory is full drop the item in the world
        if(caller.getInventory().firstEmpty() == -1) {
            caller.getWorld().dropItemNaturally(caller.getLocation(), skull);
        }

        caller.sendMessage("§aYou have given yourself a skull of " + target.getName());
        return true;
    }
}
