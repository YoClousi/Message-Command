package com.clousi.mc;

import com.avrix.commands.Command;
import com.avrix.commands.CommandAccessLevel;
import com.avrix.commands.CommandName;
import com.avrix.commands.CommandDescription;
import com.avrix.commands.CommandExecutionScope;
import com.avrix.enums.CommandScope;
import com.avrix.enums.AccessLevel;
import com.avrix.utils.ChatUtils;
import zombie.core.raknet.UdpConnection;

@CommandName("mc")
@CommandAccessLevel(AccessLevel.NONE)
@CommandExecutionScope(CommandScope.CHAT)
@CommandDescription("Sends a message when entering a command.")

public class MessageCommand extends Command {

    @Override
    public String onInvoke(UdpConnection udpConnection, String[] strings) {
        if (udpConnection == null) return "";

        for (String line : Main.getInstance().getDefaultConfig().getStringList("Text")) {
            String formattedLine = formatLine(line, udpConnection.username);
            ChatUtils.sendMessageToPlayer(udpConnection, formattedLine);
        }

        return "";
    }

    public static String formatLine(String line, String playerName) {
        return line.replaceAll("<PLAYER>", playerName).replaceAll("<SPACE>", ChatUtils.SPACE_SYMBOL);
    }
}
