package constants.game;

import tools.Randomizer;

// MapleRoyals-style area boss respawn timers: randomized between -20% and +20% of base respawn time
public final class BossRespawnTime {
    public static final double MIN_FACTOR = 0.8;
    public static final double MAX_FACTOR = 1.2;

    private BossRespawnTime() {
    }

    public static int randomizeSeconds(int baseSeconds) {
        if (baseSeconds <= 0) {
            return baseSeconds;
        }
        double factor = MIN_FACTOR + Randomizer.nextDouble() * (MAX_FACTOR - MIN_FACTOR);
        return Math.max(1, (int) Math.round(baseSeconds * factor));
    }
}
