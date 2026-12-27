package client.command.commands.gm0;

import client.Character;
import client.Client;
import client.command.Command;
import constants.game.GameConstants;
import net.server.Server;
import net.server.channel.Channel;
import net.server.world.World;

public class FindCommand extends Command {
    {
        setDescription("Show whether a player is online and where. Usage: /find <name>");
    }

    @Override
    public void execute(Client c, String[] params) {
        Character player = c.getPlayer();
        if (params.length < 1 || params[0].isEmpty()) {
            player.yellowMessage("Syntax: /find <character name>");
            return;
        }

        String name = params[0];
        for (World world : Server.getInstance().getWorlds()) {
            for (Channel channel : Server.getInstance().getChannelsFromWorld(world.getId())) {
                for (Character chr : channel.getPlayerStorage().getAllCharacters()) {
                    if (chr.getName().equalsIgnoreCase(name)) {
                        String worldName = world.getId() < GameConstants.WORLD_NAMES.length ? GameConstants.WORLD_NAMES[world.getId()] : "World " + world.getId();
                        player.message(Character.makeMapleReadable(chr.getName()) + " is online at "
                                + chr.getMap().getMapName() + " (Channel " + channel.getId() + ", " + worldName + ").");
                        return;
                    }
                }
            }
        }
        player.message("Unable to find " + name + " online.");
    }
}
