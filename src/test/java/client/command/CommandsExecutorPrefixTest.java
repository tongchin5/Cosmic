package client.command;

import client.Character;
import client.Client;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CommandsExecutorPrefixTest {
    private static Client mockClient(boolean gm) {
        Client client = mock(Client.class);
        Character chr = mock(Character.class);
        when(client.getPlayer()).thenReturn(chr);
        when(chr.isGM()).thenReturn(gm);
        return client;
    }

    @Test
    void slashAndTildeCommandsRecognizedForPlayers() {
        Client player = mockClient(false);
        assertTrue(CommandsExecutor.isCommand(player, "/find bob"));
        assertTrue(CommandsExecutor.isCommand(player, "/trade bob"));
        assertTrue(CommandsExecutor.isCommand(player, "/help"));
        assertTrue(CommandsExecutor.isCommand(player, "/?"));
        assertTrue(CommandsExecutor.isCommand(player, "~servertime"));
        assertTrue(CommandsExecutor.isCommand(player, "~setting megaphones disableall"));
        assertTrue(CommandsExecutor.isCommand(player, "~buyback"));
        assertTrue(CommandsExecutor.isCommand(player, "@rates"));
        assertFalse(CommandsExecutor.isCommand(player, "/unknowncmd"));
        assertFalse(CommandsExecutor.isCommand(player, "!rates"));
    }

    @Test
    void gmStillHasBangAndAtCommands() {
        Client gm = mockClient(true);
        assertTrue(CommandsExecutor.isCommand(gm, "!level 5 10"));
        assertTrue(CommandsExecutor.isCommand(gm, "@rates"));
        assertTrue(CommandsExecutor.isCommand(gm, "/find bob"));
    }
}
