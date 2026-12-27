package client;

import constants.skills.Crossbowman;
import constants.skills.Fighter;
import constants.skills.Hunter;
import constants.skills.Page;
import constants.skills.Spearman;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SkillFactoryFinalAttackTest {
    @Test
    void explorerFinalAttackConstantsUseActiveIds() {
        assertEquals(1101002, Fighter.FINAL_ATTACK_SWORD);
        assertEquals(1101003, Fighter.FINAL_ATTACK_AXE);
        assertEquals(1201002, Page.FINAL_ATTACK_SWORD);
        assertEquals(1201003, Page.FINAL_ATTACK_BW);
        assertEquals(1301002, Spearman.FINAL_ATTACK_SPEAR);
        assertEquals(1301003, Spearman.FINAL_ATTACK_POLEARM);
        assertEquals(3101001, Hunter.FINAL_ATTACK);
        assertEquals(3201001, Crossbowman.FINAL_ATTACK);
    }

    @Test
    void activeFinalAttackIdsRecognizedAndPassiveIdsRejected() {
        int[] active = {1101002, 1101003, 1201002, 1201003, 1301002, 1301003, 3101001, 3201001};
        for (int id : active) {
            assertTrue(SkillFactory.isFinalAttack(id), "active " + id);
        }
        int[] passive = {1100002, 1100003, 1200002, 1200003, 1300002, 1300003, 3100001, 3200001};
        for (int id : passive) {
            assertFalse(SkillFactory.isFinalAttack(id), "passive " + id);
        }
    }
}
