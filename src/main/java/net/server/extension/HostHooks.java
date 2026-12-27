package net.server.extension;

import client.Character;
import dev.maple.extension.api.HostEvent;
import dev.maple.extension.api.HostRuntime;
import dev.maple.extension.api.TradeParticipantRegistry;

/**
 * Convenience accessors for engine code. Engine code imports this instead of
 * plugin packages.
 */
public final class HostHooks {

    private HostHooks() {
    }

    public static boolean isArtificial(Character character) {
        return ExtensionLoader.isArtificial(character);
    }

    public static boolean isArtificial(int characterId) {
        return ExtensionLoader.isArtificial(characterId);
    }

    public static void publish(HostEvent event) {
        ExtensionLoader.publish(event);
    }

    public static boolean tradeAutoAcceptVisit(int visitorId, int partnerId) {
        TradeParticipantRegistry registry = tradeRegistry();
        return registry != null && registry.autoAcceptVisit(visitorId, partnerId);
    }

    public static boolean tradeRelaxInventoryChecks(int characterId) {
        TradeParticipantRegistry registry = tradeRegistry();
        return registry != null && registry.relaxInventoryChecks(characterId);
    }

    public static boolean tradeSuppressPackets(int characterId) {
        TradeParticipantRegistry registry = tradeRegistry();
        return registry != null && registry.suppressTradePackets(characterId);
    }

    public static boolean tradeOnExchangeSuccess(int characterId) {
        TradeParticipantRegistry registry = tradeRegistry();
        return registry != null && registry.onExchangeSuccess(characterId);
    }

    public static boolean tradeRelaxAny(int firstId, int secondId) {
        return tradeRelaxInventoryChecks(firstId) || tradeRelaxInventoryChecks(secondId);
    }

    private static TradeParticipantRegistry tradeRegistry() {
        HostRuntime runtime = ExtensionLoader.getInstance().getRuntime();
        return runtime == null ? null : runtime.tradeParticipants().orElse(null);
    }
}
