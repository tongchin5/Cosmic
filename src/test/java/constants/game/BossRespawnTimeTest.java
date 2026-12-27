package constants.game;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BossRespawnTimeTest {
    @Test
    void randomizesWithinTwentyPercentOfBase() {
        int base = 10800; // 3 hours
        int min = (int) Math.round(base * BossRespawnTime.MIN_FACTOR);
        int max = (int) Math.round(base * BossRespawnTime.MAX_FACTOR);
        boolean sawLow = false;
        boolean sawHigh = false;
        for (int i = 0; i < 50000; i++) {
            int result = BossRespawnTime.randomizeSeconds(base);
            assertTrue(result >= min && result <= max, "result=" + result);
            if (result < min + 300) {
                sawLow = true;
            }
            if (result > max - 300) {
                sawHigh = true;
            }
        }
        assertTrue(sawLow, "never saw values near -20%");
        assertTrue(sawHigh, "never saw values near +20%");
    }

    @Test
    void nonPositiveBaseLeftUnchanged() {
        assertEquals(0, BossRespawnTime.randomizeSeconds(0));
        assertEquals(-5, BossRespawnTime.randomizeSeconds(-5));
        assertEquals(1, BossRespawnTime.randomizeSeconds(1));
    }
}
