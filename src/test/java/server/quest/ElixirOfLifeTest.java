package server.quest;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ElixirOfLifeTest {
    @Test
    void hasThirtyRepeatableIngredientQuests() {
        assertEquals(30, ElixirOfLife.QUEST_IDS.length);
        assertEquals(59010, ElixirOfLife.QUEST_IDS[0]);
        assertEquals(59039, ElixirOfLife.QUEST_IDS[29]);
        assertEquals(120, ElixirOfLife.MIN_LEVEL);
    }

    @Test
    void requirementsMatchMapleRoyalsQuestData() {
        int[][] first = ElixirOfLife.getRequirements(59010);
        assertNotNull(first);
        assertEquals(3, first.length);
        assertEquals(4009800, first[0][0]);
        assertEquals(30, first[0][1]);
        assertEquals(4009801, first[1][0]);
        assertEquals(20, first[1][1]);
        assertEquals(4009802, first[2][0]);
        assertEquals(30, first[2][1]);

        int[][] last = ElixirOfLife.getRequirements(59039);
        assertNotNull(last);
        assertEquals(3, last.length);
        assertEquals(4009887, last[0][0]);
        assertEquals(50, last[0][1]);
        assertEquals(4009888, last[1][0]);
        assertEquals(1, last[1][1]);
        assertEquals(4009889, last[2][0]);
        assertEquals(15, last[2][1]);
        assertNull(ElixirOfLife.getRequirements(59000));
    }

    @Test
    void eligibilityMatchesQuest59000JobWhitelist() {
        org.junit.jupiter.api.Assertions.assertFalse(ElixirOfLife.isEligible(119, 112));
        org.junit.jupiter.api.Assertions.assertFalse(ElixirOfLife.isEligible(120, 110));
        org.junit.jupiter.api.Assertions.assertFalse(ElixirOfLife.isEligible(120, 111));
        org.junit.jupiter.api.Assertions.assertFalse(ElixirOfLife.isEligible(120, 212));
        org.junit.jupiter.api.Assertions.assertFalse(ElixirOfLife.isEligible(120, 1212));
        org.junit.jupiter.api.Assertions.assertFalse(ElixirOfLife.isEligible(120, 2212));
        org.junit.jupiter.api.Assertions.assertTrue(ElixirOfLife.isEligible(120, 0));
        org.junit.jupiter.api.Assertions.assertTrue(ElixirOfLife.isEligible(120, 112));
        org.junit.jupiter.api.Assertions.assertTrue(ElixirOfLife.isEligible(120, 522));
    }

    @Test
    void rewardRollMatchesExpectedPotionRanges() {
        boolean sawChaos = false;
        boolean sawTonic = false;
        long totalHp = 0;
        int rolls = 10000;
        for (int i = 0; i < rolls; i++) {
            int[] reward = ElixirOfLife.rollReward();
            if (reward[0] == ElixirOfLife.REWARD_CHAOS_ELIXIR) {
                sawChaos = true;
                assertTrue(reward[1] >= 1 && reward[1] <= 2, "chaos qty=" + reward[1]);
                totalHp += 20L * reward[1];
            } else {
                assertEquals(ElixirOfLife.REWARD_TONIC_OF_CREATION, reward[0]);
                sawTonic = true;
                assertTrue(reward[1] >= 3 && reward[1] <= 5, "tonic qty=" + reward[1]);
                totalHp += 10L * reward[1];
            }
        }
        assertTrue(sawChaos && sawTonic);
        double average = (double) totalHp / rolls;
        assertTrue(average > 33.0 && average < 37.0, "average HP=" + average);
    }
}
