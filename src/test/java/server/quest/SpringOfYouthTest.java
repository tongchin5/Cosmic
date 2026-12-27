package server.quest;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SpringOfYouthTest {
    @Test
    void questIdsMatchMapleRoyals() {
        assertEquals(5, SpringOfYouth.QUEST_IDS.length);
        assertEquals(3560, SpringOfYouth.QUEST_IDS[0]);
        assertEquals(3564, SpringOfYouth.QUEST_IDS[4]);
        assertEquals(70, SpringOfYouth.MIN_LEVEL);
    }

    @Test
    void emptyChaliceMapsToJobReward() {
        assertEquals(SpringOfYouth.CHALICE_WARRIOR, SpringOfYouth.getChaliceRewardId(SpringOfYouth.EMPTY_CHALICE_WARRIOR));
        assertEquals(SpringOfYouth.CHALICE_MAGICIAN, SpringOfYouth.getChaliceRewardId(SpringOfYouth.EMPTY_CHALICE_MAGICIAN));
        assertEquals(SpringOfYouth.CHALICE_OTHER, SpringOfYouth.getChaliceRewardId(SpringOfYouth.EMPTY_CHALICE_OTHER));
        assertEquals(0, SpringOfYouth.getChaliceRewardId(4000000));
    }

    @Test
    void recognizesOnlyEmptyChaliceIds() {
        assertTrue(SpringOfYouth.isEmptyChalice(4039021));
        assertTrue(SpringOfYouth.isEmptyChalice(4039022));
        assertTrue(SpringOfYouth.isEmptyChalice(4039057));
        assertFalse(SpringOfYouth.isEmptyChalice(2002033));
        assertFalse(SpringOfYouth.isEmptyChalice(2002034));
        assertFalse(SpringOfYouth.isEmptyChalice(2002039));
    }
}
