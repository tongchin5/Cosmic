package client.command.commands.gm0;

import client.Client;
import client.command.Command;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ServerTimeCommand extends Command {
    {
        setDescription("Show the current server date and time. Usage: ~servertime");
    }

    @Override
    public void execute(Client c, String[] params) {
        SimpleDateFormat format = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.ENGLISH);
        c.getPlayer().yellowMessage("Server time: " + format.format(new Date()));
    }
}
