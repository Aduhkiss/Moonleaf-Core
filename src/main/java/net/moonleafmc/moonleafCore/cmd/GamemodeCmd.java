package net.moonleafmc.moonleafCore.cmd;

import net.moonleafmc.moonleafCore.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GamemodeCmd implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length < 1) {
            sender.sendMessage(MessageUtil.error("Usage: /gamemode <mode> [player]"));
            return true;
        }

        GameMode mode = parseGameMode(args[0]);
        if (mode == null) {
            sender.sendMessage(MessageUtil.error("Invalid gamemode."));
            return true;
        }

        Player target;
        if (args.length >= 2) {
            target = Bukkit.getPlayer(args[1]);
            if (target == null) {
                sender.sendMessage(MessageUtil.error("Player not found."));
                return true;
            }
        } else {
            if (!(sender instanceof Player)) {
                sender.sendMessage(MessageUtil.error("Usage: /gamemode <mode> <player>"));
                return true;
            }
            target = (Player) sender;
        }

        target.setGameMode(mode);
        target.sendMessage(MessageUtil.success("Gamemode set to " + mode.name().toLowerCase() + "."));
        if (target != sender) {
            sender.sendMessage(MessageUtil.success("Set " + target.getName() + "'s gamemode to " + mode.name().toLowerCase() + "."));
        }
        return true;
    }

    private GameMode parseGameMode(String input) {
        switch (input.toLowerCase()) {
            case "0":
            case "survival":
            case "s":
                return GameMode.SURVIVAL;
            case "1":
            case "creative":
            case "c":
                return GameMode.CREATIVE;
            case "2":
            case "adventure":
            case "a":
                return GameMode.ADVENTURE;
            case "3":
            case "spectator":
            case "sp":
            case "spec":
                return GameMode.SPECTATOR;
            default:
                return null;
        }
    }
}
