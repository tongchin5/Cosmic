package server;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BuybackServiceTest {
    @Test
    void equipStatsRoundTrip() {
        int[] stats = {8, 3, 10, 12, 14, 16, 100, 120, 77, 55, 90, 80, 15, 20, 25, 6, 7, 2, 4, 500, 42};
        String encoded = BuybackService.serializeEquipStats(stats);
        assertEquals("8,3,10,12,14,16,100,120,77,55,90,80,15,20,25,6,7,2,4,500,42", encoded);
        assertArrayEquals(stats, BuybackService.parseEquipStats(encoded));
    }

    @Test
    void invalidEquipStatsRejected() {
        assertNull(BuybackService.parseEquipStats(null));
        assertNull(BuybackService.parseEquipStats(""));
        assertNull(BuybackService.parseEquipStats("1,2,3"));
        assertNull(BuybackService.parseEquipStats("1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,notanumber"));
        assertThrows(IllegalArgumentException.class, () -> BuybackService.serializeEquipStats(new int[]{1, 2, 3}));
    }

    @Test
    void buybackConstantsMatchMapleRoyals() {
        assertEquals(5_000_000, BuybackService.BUYBACK_COST);
        assertEquals(3 * 60 * 60 * 1000L, BuybackService.BUYBACK_WINDOW_MILLIS);
        assertEquals(250, BuybackService.MAX_ENTRIES);
    }
}
