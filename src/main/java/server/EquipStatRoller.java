package server;

import tools.Randomizer;

/**
 * Equipment stat variance rolls, including the MapleRoyals "Godly Items" feature:
 * a godly roll extends the upper end of every varied stat's roll range by +5.
 */
public final class EquipStatRoller {
    // MapleRoyals actual roll chance is 5% (staff-confirmed Sept 2022; originally advertised as 10%)
    public static final double GODLY_ROLL_CHANCE = 0.05;
    public static final int GODLY_STAT_BONUS = 5;

    private EquipStatRoller() {
    }

    public static boolean rollGodly() {
        return Randomizer.nextDouble() < GODLY_ROLL_CHANCE;
    }

    public static short getRandStat(short defaultValue, int maxRange, boolean godly) {
        if (defaultValue == 0) {
            return 0;
        }
        int lMaxRange = (int) Math.min(Math.ceil(defaultValue * 0.1), maxRange);
        int bonus = godly ? GODLY_STAT_BONUS : 0;
        return (short) ((defaultValue - lMaxRange) + Math.floor(Randomizer.nextDouble() * (lMaxRange * 2 + bonus + 1)));
    }

    public static short getRandUpgradedStat(short defaultValue, int maxRange) {
        if (defaultValue == 0) {
            return 0;
        }
        return (short) (defaultValue + Math.floor(Randomizer.nextDouble() * (maxRange + 1)));
    }
}
