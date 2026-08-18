package net.moonleafmc.moonleafCore.cmd;

import net.moonleafmc.moonleafCore.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TeleportCmd implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(MessageUtil.error("Console must specify both a target and destination."));
                return true;
            }
            Player player = (Player) sender;
            Player target = Bukkit.getPlayer(args[0]);
            if (target == null) {
                sender.sendMessage(MessageUtil.error("Player not found."));
                return true;
            }
            player.teleport(target);
            player.sendMessage(MessageUtil.success("Teleported to " + target.getName() + "."));
            return true;
        }

        if (args.length == 2) {
            Player target = Bukkit.getPlayer(args[0]);
            Player destination = Bukkit.getPlayer(args[1]);
            if (target == null || destination == null) {
                sender.sendMessage(MessageUtil.error("Player not found."));
                return true;
            }
            target.teleport(destination);
            sender.sendMessage(MessageUtil.success("Teleported " + target.getName() + " to " + destination.getName() + "."));
            return true;
        }

        if (args.length == 3 || args.length == 4) {
            Player target;
            int offset;
            if (args.length == 4) {
                target = Bukkit.getPlayer(args[0]);
                if (target == null) {
                    sender.sendMessage(MessageUtil.error("Player not found."));
                    return true;
                }
                offset = 1;
            } else {
                if (!(sender instanceof Player)) {
                    sender.sendMessage(MessageUtil.error("Console must specify a player to teleport."));
                    return true;
                }
                target = (Player) sender;
                offset = 0;
            }

            try {
                double x = parseCoord(args[offset], target.getLocation().getX());
                double y = parseCoord(args[offset + 1], target.getLocation().getY());
                double z = parseCoord(args[offset + 2], target.getLocation().getZ());
                Location loc = new Location(target.getWorld(), x, y, z, target.getLocation().getYaw(), target.getLocation().getPitch());
                target.teleport(loc);
                sender.sendMessage(MessageUtil.success("Teleported " + (target == sender ? "you" : target.getName()) + " to " + x + ", " + y + ", " + z + "."));
                return true;
            } catch (NumberFormatException e) {
                sender.sendMessage(MessageUtil.error("Invalid coordinates."));
                return true;
            }
        }

        sender.sendMessage(MessageUtil.error("Usage: /tp <player> | /tp <player> <player> | /tp [player] <x> <y> <z>"));
        return true;
    }

    private double parseCoord(String input, double relative) {
        if (input.startsWith("~")) {
            if (input.length() == 1) {
                return relative;
            }
            return relative + Double.parseDouble(input.substring(1));
        }
        return Double.parseDouble(input);
    }
}
