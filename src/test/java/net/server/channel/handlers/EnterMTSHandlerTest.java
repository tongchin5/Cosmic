package net.server.channel.handlers;

import constants.id.MapId;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EnterMTSHandlerTest {
    @Test
    void freeMarketMapsRecognized() {
        assertTrue(EnterMTSHandler.isInFreeMarket(MapId.FM_ENTRANCE));
        assertTrue(EnterMTSHandler.isInFreeMarket(MapId.FM_ENTRANCE + 1));
        assertTrue(EnterMTSHandler.isInFreeMarket(MapId.FM_ENTRANCE + 22));
        assertFalse(EnterMTSHandler.isInFreeMarket(MapId.FM_ENTRANCE - 1));
        assertFalse(EnterMTSHandler.isInFreeMarket(MapId.FM_ENTRANCE + 23));
        assertFalse(EnterMTSHandler.isInFreeMarket(100000000));
        // Other 910 maps (e.g. Henesys PQ 910010000) must still allow Trade button warp.
        assertFalse(EnterMTSHandler.isInFreeMarket(MapId.HENESYS_PQ));
        assertFalse(EnterMTSHandler.isInFreeMarket(910500000));
    }
}
