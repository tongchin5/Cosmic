package client.command.commands.gm0;

import client.Character;
import client.Client;
import client.command.Command;
import server.BuybackService;
import server.ItemInformationProvider;

import java.util.List;

public class BuybackCommand extends Command {
    {
        setDescription("List or repurchase items sold to NPCs within 3 hours. Usage: ~buyback [id]");
    }

    @Override
    public void execute(Client c, String[] params) {
        Character player = c.getPlayer();

        if (params.length >= 1 && !params[0].isEmpty()) {
            long id;
            try {
                id = Long.parseLong(params[0]);
            } catch (NumberFormatException e) {
                player.yellowMessage("Syntax: ~buyback <id>");
                return;
            }
            player.yellowMessage(BuybackService.buy(player, id));
            return;
        }

        List<BuybackService.BuybackEntry> entries = BuybackService.getEntries(player);
        if (entries.isEmpty()) {
            player.yellowMessage("You have no items available for buyback.");
            return;
        }

        long now = System.currentTimeMillis();
        player.message("Items sold to NPCs in the last 3 hours (" + BuybackService.BUYBACK_COST + " mesos each):");
        ItemInformationProvider ii = ItemInformationProvider.getInstance();
        for (BuybackService.BuybackEntry entry : entries) {
            long minutesAgo = Math.max(0, (now - entry.soldTime()) / 60000L);
            player.message(" #" + entry.id() + " " + ii.getName(entry.itemId()) + " x" + entry.quantity()
                    + " (" + minutesAgo + "m ago)");
        }
        player.message("Use ~buyback <id> to repurchase an item.");
    }
}
