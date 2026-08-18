package net.moonleafmc.moonleafCore.staffchat;

import net.moonleafmc.moonleafCore.MoonleafCore;
import net.moonleafmc.moonleafCore.util.MessageUtil;

// any different chat channels you need to make are here

public enum ChatChannel {

    STAFF("moonleafmc.chat.staff", "&3[S] &e{caller}: &b{message}"),
    MANAGEMENT("moonleafmc.chat.management", "&4[M] &c{caller}: &b{message}");

    String permission;
    String format;

    ChatChannel(String permission, String format) {
        this.permission = permission;
        this.format = format;
    }

    public String getPermission() {
        return permission;
    }

    public String getFormat() {
        String path = "staff-chat." + name().toLowerCase() + "-format";
        String configured = MoonleafCore.getInstance().getConfig().getString(path, format);
        return MessageUtil.colorize(configured);
    }
}
