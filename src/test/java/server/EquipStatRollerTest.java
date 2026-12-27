package server;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class EquipStatRollerTest {
    @Test
    void normalRollStaysWithinNormalRange() {
        for (int i = 0; i < 20000; i++) {
            short watk = EquipStatRoller.getRandStat((short) 100, 5, false);
            assertTrue(watk >= 95 && watk <= 105, "watk=" + watk);
        }
    }

    @Test
    void godlyRollExtendsUpperRangeByFive() {
        boolean sawAboveNormal = false;
        int max = 0;
        for (int i = 0; i < 20000; i++) {
            short watk = EquipStatRoller.getRandStat((short) 100, 5, true);
            assertTrue(watk >= 95 && watk <= 110, "watk=" + watk);
            if (watk > 105) {
                sawAboveNormal = true;
            }
            max = Math.max(max, watk);
        }
        assertTrue(sawAboveNormal, "godly rolls never exceeded normal max 105");
        assertTrue(max >= 109, "godly max too low: " + max);
    }

    @Test
    void godlyExtendsWdefRangeByFive() {
        // Blue Dragon Armor example: WDef base 180, cap 10 -> normal 170..190, godly 170..195
        boolean sawAboveNormal = false;
        for (int i = 0; i < 20000; i++) {
            short wdef = EquipStatRoller.getRandStat((short) 180, 10, true);
            assertTrue(wdef >= 170 && wdef <= 195, "wdef=" + wdef);
            if (wdef > 190) {
                sawAboveNormal = true;
            }
        }
        assertTrue(sawAboveNormal, "godly WDef rolls never exceeded normal max 190");
    }

    @Test
    void godlyChanceIsApproximatelyFivePercent() {
        int rolls = 100000;
        int godlyCount = 0;
        for (int i = 0; i < rolls; i++) {
            if (EquipStatRoller.rollGodly()) {
                godlyCount++;
            }
        }
        assertTrue(godlyCount > 4200 && godlyCount < 5800, "godlyCount=" + godlyCount);
    }
}
