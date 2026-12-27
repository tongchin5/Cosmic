package net.server.extension;

import dev.maple.extension.api.TradeParticipantHook;
import dev.maple.extension.api.TradeParticipantRegistry;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class CosmicTradeParticipantRegistry implements TradeParticipantRegistry {

    private final CopyOnWriteArrayList<TradeParticipantHook> hooks = new CopyOnWriteArrayList<>();

    @Override
    public void register(TradeParticipantHook hook) {
        if (hook != null) {
            hooks.addIfAbsent(hook);
        }
    }

    @Override
    public void unregister(TradeParticipantHook hook) {
        hooks.remove(hook);
    }

    @Override
    public boolean autoAcceptVisit(int visitorId, int partnerId) {
        for (TradeParticipantHook hook : hooks) {
            if (hook.autoAcceptVisit(visitorId, partnerId)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean relaxInventoryChecks(int characterId) {
        for (TradeParticipantHook hook : hooks) {
            if (hook.relaxInventoryChecks(characterId)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean suppressTradePackets(int characterId) {
        for (TradeParticipantHook hook : hooks) {
            if (hook.suppressTradePackets(characterId)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean onExchangeSuccess(int characterId) {
        boolean claimed = false;
        for (TradeParticipantHook hook : hooks) {
            if (hook.onExchangeSuccess(characterId)) {
                claimed = true;
            }
        }
        return claimed;
    }

    public void clear() {
        hooks.clear();
    }
}
