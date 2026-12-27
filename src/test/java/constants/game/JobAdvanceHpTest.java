package constants.game;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class JobAdvanceHpTest {
    @Test
    void warriorThirdAndFourthJobRanges() {
        assertArrayEquals(new int[]{1000, 1050}, JobAdvanceHp.getBoostedHpRange(111));
        assertArrayEquals(new int[]{1000, 1050}, JobAdvanceHp.getBoostedHpRange(121));
        assertArrayEquals(new int[]{1000, 1050}, JobAdvanceHp.getBoostedHpRange(131));
        assertArrayEquals(new int[]{1800, 1850}, JobAdvanceHp.getBoostedHpRange(112));
        assertArrayEquals(new int[]{1800, 1850}, JobAdvanceHp.getBoostedHpRange(122));
        assertArrayEquals(new int[]{1800, 1850}, JobAdvanceHp.getBoostedHpRange(132));
    }

    @Test
    void archerThiefPirateThirdAndFourthJobRanges() {
        for (int jobId : new int[]{311, 321, 411, 421, 511, 521}) {
            assertArrayEquals(new int[]{600, 650}, JobAdvanceHp.getBoostedHpRange(jobId), "job " + jobId);
        }
        for (int jobId : new int[]{312, 322, 412, 422, 512, 522}) {
            assertArrayEquals(new int[]{900, 950}, JobAdvanceHp.getBoostedHpRange(jobId), "job " + jobId);
        }
    }

    @Test
    void noBoostForMagesSecondFirstOrBeginnerJobs() {
        for (int jobId : new int[]{0, 100, 110, 200, 210, 211, 212, 230, 231, 232, 300, 310, 400, 500}) {
            assertNull(JobAdvanceHp.getBoostedHpRange(jobId), "job " + jobId);
        }
    }

    @Test
    void cygnusAndAranFollowSameRule() {
        assertArrayEquals(new int[]{1000, 1050}, JobAdvanceHp.getBoostedHpRange(1111));
        assertArrayEquals(new int[]{1800, 1850}, JobAdvanceHp.getBoostedHpRange(1112));
        assertArrayEquals(new int[]{600, 650}, JobAdvanceHp.getBoostedHpRange(1311));
        assertArrayEquals(new int[]{1000, 1050}, JobAdvanceHp.getBoostedHpRange(2111));
        assertNull(JobAdvanceHp.getBoostedHpRange(1211));
    }
}
