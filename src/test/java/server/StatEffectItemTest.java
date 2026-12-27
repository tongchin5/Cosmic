package server;

import org.junit.jupiter.api.Test;
import provider.Data;
import provider.wz.XMLDomMapleData;

import java.io.FileInputStream;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StatEffectItemTest {
    @Test
    void marChalicesExposePermanentMaxHpGain() throws Exception {
        Path dir = Path.of("wz/Item.wz/Consume");
        try (FileInputStream fis = new FileInputStream(dir.resolve("0200.img.xml").toFile())) {
            XMLDomMapleData data = new XMLDomMapleData(fis, dir);
            assertChalice(data, "02002033", 2002033, 100);
            assertChalice(data, "02002034", 2002034, 200);
            assertChalice(data, "02002039", 2002039, 50);
        }
    }

    private static void assertChalice(XMLDomMapleData data, String node, int itemId, int expectedMhp) {
        Data spec = data.getChildByPath(node + "/spec");
        StatEffect effect = StatEffect.loadItemEffectFromData(spec, itemId);
        assertEquals(expectedMhp, effect.getMhp(), node);
    }
}
