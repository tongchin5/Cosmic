/* Lion King's Castle quest 3182 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }
    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(3182).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("Alcaster's crystal will lift the Lion King's curse.");
        var Quest = Java.type("server.quest.Quest");
        Quest.getInstance(3182).start(qm.getPlayer(), qm.getNpc());
        var qs = qm.getQuestRecord(3182);
        var infoNumber = qs.getInfoNumber();
        var expected = qs.getInfoEx(0);
        if (infoNumber > 0 && expected != null && expected.length > 0) {
            qm.setQuestProgress(3182, infoNumber, expected);
        }
        qm.dispose();
    } else {
        end(mode, type, selection);
    }
}
