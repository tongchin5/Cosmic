package server.quest;

import client.Job;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SpringOfYouthTest {
    @Test
    void itemIdsMatchMapleRoyalsQuestItems() {
        assertArrayEquals(new int[]{2012002, 4000036, 4000004, 4000041, 2022039}, SpringOfYouth.ITEM_IDS);
    }

    @Test
    void requiredQuantitiesPerPartMatchGuideAndSums() {
        int[][] expected = {
                {5, 40, 40, 40, 1},
                {10, 70, 70, 70, 2},
                {15, 100, 100, 100, 3},
                {20, 150, 150, 150, 4},
                {25, 200, 200, 200, 5}
        };
        int[] totals = new int[5];
        for (int stage = 1; stage <= SpringOfYouth.MAX_STAGE; stage++) {
            int[] qty = SpringOfYouth.getRequiredQuantities(stage);
            assertArrayEquals(expected[stage - 1], qty);
            for (int i = 0; i < 5; i++) {
                totals[i] += qty[i];
            }
        }
        assertArrayEquals(new int[]{75, 560, 560, 560, 15}, totals);
    }

    @Test
    void rewardHpPerPartAndSeriesTotals() {
        assertEquals(200, SpringOfYouth.getRewardHp(Job.WARRIOR));
        assertEquals(200, SpringOfYouth.getRewardHp(Job.FIGHTER));
        assertEquals(50, SpringOfYouth.getRewardHp(Job.MAGICIAN));
        assertEquals(50, SpringOfYouth.getRewardHp(Job.CLERIC));
        assertEquals(100, SpringOfYouth.getRewardHp(Job.BOWMAN));
        assertEquals(100, SpringOfYouth.getRewardHp(Job.ASSASSIN));
        assertEquals(100, SpringOfYouth.getRewardHp(Job.PIRATE));
        assertEquals(100, SpringOfYouth.getRewardHp(Job.BEGINNER));

        assertEquals(1000, SpringOfYouth.getRewardHp(Job.WARRIOR) * SpringOfYouth.MAX_STAGE);
        assertEquals(250, SpringOfYouth.getRewardHp(Job.MAGICIAN) * SpringOfYouth.MAX_STAGE);
        assertEquals(500, SpringOfYouth.getRewardHp(Job.HUNTER) * SpringOfYouth.MAX_STAGE);
    }

    @Test
    void invalidStageRejected() {
        assertThrows(IllegalArgumentException.class, () -> SpringOfYouth.getRequiredQuantities(0));
        assertThrows(IllegalArgumentException.class, () -> SpringOfYouth.getRequiredQuantities(6));
    }
}
