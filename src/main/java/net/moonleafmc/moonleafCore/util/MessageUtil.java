package net.moonleafmc.moonleafCore.util;

import net.moonleafmc.moonleafCore.MoonleafCore;
import org.bukkit.ChatColor;

public class MessageUtil {

    public static String colorize(String input) {
        if (input == null) {
            return "";
        }
        return ChatColor.translateAlternateColorCodes('&', input);
    }

    public static String prefix() {
        return colorize(configString("color-scheme.prefix", "&3[Moonleaf]&r "));
    }

    public static String success(String message) {
        return applyColor("color-scheme.success", "&a", message);
    }

    public static String error(String message) {
        return applyColor("color-scheme.error", "&c", message);
    }

    public static String warning(String message) {
        return applyColor("color-scheme.warning", "&e", message);
    }

    public static String info(String message) {
        return applyColor("color-scheme.info", "&b", message);
    }

    public static String neutral(String message) {
        return applyColor("color-scheme.neutral", "&7", message);
    }

    public static String prefixed(String message) {
        return prefix() + message;
    }

    public static String prefixedSuccess(String message) {
        return prefix() + success(message);
    }

    public static String prefixedError(String message) {
        return prefix() + error(message);
    }

    public static String configString(String path, String fallback) {
        return MoonleafCore.getInstance().getConfig().getString(path, fallback);
    }

    private static String applyColor(String configPath, String fallback, String message) {
        return colorize(configString(configPath, fallback) + message);
    }
}
