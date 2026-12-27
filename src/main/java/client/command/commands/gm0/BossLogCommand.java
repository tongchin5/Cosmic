package client.command.commands.gm0;

import client.Character;
import client.Client;
import client.command.Command;
import server.expeditions.ExpeditionBossLog;
import server.expeditions.ExpeditionType;

public class BossLogCommand extends Command {
    {
        setDescription("Show remaining daily/weekly expedition entries. Usage: ~bosslog");
    }

    @Override
    public void execute(Client c, String[] params) {
        Character player = c.getPlayer();
        player.message("Expedition entry limits:");
        boolean any = false;
        for (ExpeditionType type : ExpeditionType.values()) {
            int limit = ExpeditionBossLog.getBossLogEntryLimit(type);
            if (limit <= 0) {
                continue;
            }
            int remaining = ExpeditionBossLog.getRemainingBossLogEntries(player.getId(), type);
            String label = type.name().charAt(0) + type.name().substring(1).toLowerCase().replace('_', ' ');
            player.message(" " + label + ": " + remaining + "/" + limit + " left (" + (ExpeditionBossLog.isWeeklyBossLog(type) ? "weekly" : "daily") + ")");
            any = true;
        }
        int papulatusLimit = ExpeditionBossLog.getBossLogEntryLimit("PAPULATUS");
        if (papulatusLimit > 0) {
            int remaining = ExpeditionBossLog.getRemainingBossLogEntries(player.getId(), "PAPULATUS");
            player.message(" Papulatus: " + remaining + "/" + papulatusLimit + " left (" + (ExpeditionBossLog.isWeeklyBossLog("PAPULATUS") ? "weekly" : "daily") + ")");
            any = true;
        }
        if (!any) {
            player.message(" No limited expeditions configured.");
        }
    }
}
