package client.command.commands.gm0;

import client.Character;
import client.Client;
import client.command.Command;
import server.Trade;

public class TradeCommand extends Command {
    {
        setDescription("Send a trade request to a player in the same map. Usage: /trade <name>");
    }

    @Override
    public void execute(Client c, String[] params) {
        Character player = c.getPlayer();
        if (params.length < 1 || params[0].isEmpty()) {
            player.yellowMessage("Syntax: /trade <character name>");
            return;
        }

        Character target = null;
        for (Character chr : player.getMap().getCharacters()) {
            if (chr.getName().equalsIgnoreCase(params[0])) {
                target = chr;
                break;
            }
        }

        if (target == null) {
            player.yellowMessage("That player is not in the same area.");
            return;
        }
        if (target == player) {
            player.yellowMessage("You cannot trade with yourself.");
            return;
        }
        if (player.getTrade() != null) {
            player.yellowMessage("You are already in a trade.");
            return;
        }
        if (!target.isAlive() || !player.isAlive()) {
            player.yellowMessage("Both players must be alive to trade.");
            return;
        }

        Trade.startTrade(player);
        Trade.inviteTrade(player, target);
    }
}
