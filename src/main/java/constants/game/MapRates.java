package constants.game;

import constants.id.MapId;

// MapleRoyals-style rates: Maple Island uses EXP 1x, meso 2x, item drop 2x
public final class MapRates {
    public static final double MAPLE_ISLAND_EXP_RATE = 1.0;
    public static final int MAPLE_ISLAND_MESO_RATE = 2;
    public static final int MAPLE_ISLAND_DROP_RATE = 2;

    private MapRates() {
    }

    public static double getMapExpRate(double charExpRate, double worldExpRate, int mapId) {
        if (MapId.isMapleIsland(mapId)) {
            return charExpRate / worldExpRate * MAPLE_ISLAND_EXP_RATE;
        }
        return charExpRate;
    }

    public static int getMapMesoRate(int charMesoRate, int worldMesoRate, int mapId) {
        if (MapId.isMapleIsland(mapId)) {
            return (int) Math.round((double) charMesoRate / worldMesoRate * MAPLE_ISLAND_MESO_RATE);
        }
        return charMesoRate;
    }

    public static int getMapDropRate(int charDropRate, int worldDropRate, int mapId) {
        if (MapId.isMapleIsland(mapId)) {
            return (int) Math.round((double) charDropRate / worldDropRate * MAPLE_ISLAND_DROP_RATE);
        }
        return charDropRate;
    }
}
