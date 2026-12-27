package client.command.commands.gm0;

import client.Character;
import client.Client;
import client.command.Command;
import server.CharacterSettings;

public class SettingCommand extends Command {
    {
        setDescription("Manage notification settings. Usage: ~setting megaphones disableall|disablegachapon|enableall");
    }

    @Override
    public void execute(Client c, String[] params) {
        Character player = c.getPlayer();
        String syntax = "Syntax: ~setting megaphones disableall|disablegachapon|enableall";
        if (params.length < 2 || !params[0].equals("megaphones")) {
            player.yellowMessage(syntax);
            return;
        }

        int setting;
        switch (params[1]) {
            case "disableall" -> setting = CharacterSettings.MEGAPHONE_NONE;
            case "disablegachapon" -> setting = CharacterSettings.MEGAPHONE_NO_GACHAPON;
            case "enableall" -> setting = CharacterSettings.MEGAPHONE_ALL;
            default -> {
                player.yellowMessage(syntax);
                return;
            }
        }

        player.setMegaphoneSetting(setting);
        String label = switch (setting) {
            case CharacterSettings.MEGAPHONE_NONE -> "Megaphone notifications disabled.";
            case CharacterSettings.MEGAPHONE_NO_GACHAPON -> "Gachapon announcements disabled.";
            default -> "All megaphone and gachapon notifications enabled.";
        };
        player.yellowMessage(label);
    }
}
