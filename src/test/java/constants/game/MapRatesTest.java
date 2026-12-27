package constants.game;

import constants.id.MapId;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MapRatesTest {
    private static final double WORLDS_EXP = 3.2;
    private static final int WORLD_MESO = 4;
    private static final int WORLD_DROP = 2;

    @Test
    void nonIslandMapsKeepCharacterRates() {
        int lithHarbor = 104000000;
        assertEquals(3.2, MapRates.getMapExpRate(3.2, WORLDS_EXP, lithHarbor), 1e-9);
        assertEquals(4, MapRates.getMapMesoRate(4, WORLD_MESO, lithHarbor));
        assertEquals(2, MapRates.getMapDropRate(2, WORLD_DROP, lithHarbor));
    }

    @Test
    void mapleIslandUsesOneXExpTwoXMesoTwoXDrop() {
        for (int mapId : new int[]{0, 10000, MapId.AMHERST, MapId.SOUTHPERRY}) {
            assertEquals(1.0, MapRates.getMapExpRate(3.2, WORLDS_EXP, mapId), 1e-9);
            assertEquals(2, MapRates.getMapMesoRate(4, WORLD_MESO, mapId));
            assertEquals(2, MapRates.getMapDropRate(2, WORLD_DROP, mapId));
        }
    }

    @Test
    void mapleIslandOverrideKeepsCouponsAndLevelBonuses() {
        // 3.2x world rate x 2x coupon = 6.4 => 2x on Maple Island
        assertEquals(2.0, MapRates.getMapExpRate(6.4, WORLDS_EXP, 10000), 1e-9);
        // 4x world meso x 5 level bonus = 20 => 10x on Maple Island
        assertEquals(10, MapRates.getMapMesoRate(20, WORLD_MESO, 10000));
    }
}
