package constants.game;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PartyExpBonusTest {
    @Test
    void bonusIsTenPercentPerActiveMemberCappedAtSix() {
        assertEquals(0.0f, PartyExpBonus.getBonusMod(0), 1e-6f);
        assertEquals(0.10f, PartyExpBonus.getBonusMod(1), 1e-6f);
        assertEquals(0.20f, PartyExpBonus.getBonusMod(2), 1e-6f);
        assertEquals(0.60f, PartyExpBonus.getBonusMod(6), 1e-6f);
        assertEquals(0.60f, PartyExpBonus.getBonusMod(10), 1e-6f);
        assertEquals(0.0f, PartyExpBonus.getBonusMod(-1), 1e-6f);
    }
}
