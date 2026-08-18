package net.moonleafmc.moonleafCore.cmd;

import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class HatCmd implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(!(sender instanceof Player)) {
            sender.sendMessage("§cThis command can only be used by players.");
            return true;
        }
        // put the current hat back into their inventory
        Player player = (Player) sender;

        if(player.getInventory().getItemInMainHand().getType() == Material.AIR) {
            player.sendMessage("§cYou must be holding an item to use this command.");
            return true;
        }

        ItemStack i_is_idot = player.getInventory().getHelmet();
        player.getInventory().setHelmet(player.getInventory().getItemInMainHand());
        player.getInventory().setItemInMainHand(i_is_idot);


        sender.sendMessage("§ayar you put that item in yer head dawg");
        return true;
    }
}
