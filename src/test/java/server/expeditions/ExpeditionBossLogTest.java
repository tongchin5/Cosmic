package server.expeditions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class ExpeditionBossLogTest {
    @Test
    void expeditionEntryLimitsMatchMapleRoyals() {
        assertEquals(2, ExpeditionBossLog.getBossLogEntryLimit(ExpeditionType.ZAKUM));
        assertEquals(2, ExpeditionBossLog.getBossLogEntryLimit(ExpeditionType.HORNTAIL));
        assertEquals(2, ExpeditionBossLog.getBossLogEntryLimit(ExpeditionType.SCARGA));
        assertEquals(1, ExpeditionBossLog.getBossLogEntryLimit(ExpeditionType.PINKBEAN));
        assertEquals(2, ExpeditionBossLog.getBossLogEntryLimit("PAPULATUS"));
    }

    @Test
    void unlimitedExpeditionsHaveNoLogEntry() {
        assertEquals(0, ExpeditionBossLog.getBossLogEntryLimit(ExpeditionType.BALROG_EASY));
        assertEquals(0, ExpeditionBossLog.getBossLogEntryLimit(ExpeditionType.CWKPQ));
        assertFalse(ExpeditionBossLog.isWeeklyBossLog(ExpeditionType.ZAKUM));
        assertFalse(ExpeditionBossLog.isWeeklyBossLog(ExpeditionType.BALROG_EASY));
        assertFalse(ExpeditionBossLog.isWeeklyBossLog("PAPULATUS"));
    }
}
