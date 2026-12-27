package net.server.extension;

import client.Character;
import client.Client;
import dev.maple.extension.api.HostCommandHandler;
import dev.maple.extension.api.HostCommandRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class CosmicHostCommandRegistry implements HostCommandRegistry {

    private static final Logger log = LoggerFactory.getLogger(CosmicHostCommandRegistry.class);

    public record RegisteredCommand(String syntax, int level, String description, HostCommandHandler handler) {
    }

    private final Map<String, RegisteredCommand> commands = new ConcurrentHashMap<>();

    @Override
    public void register(String syntax, int level, String description, HostCommandHandler handler) {
        String key = syntax.toLowerCase();
        commands.put(key, new RegisteredCommand(key, level, description, handler));
        log.info("Registered extension command '!{}' (gm level {})", key, level);
    }

    public RegisteredCommand get(String syntax) {
        return commands.get(syntax.toLowerCase());
    }
}
