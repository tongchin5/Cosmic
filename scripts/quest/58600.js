/* Adventurer's Assignment quest 58600 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }
    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(58600).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("Complete your Adventurer's Assignment and return to me.");
        qm.forceStartQuest();
        var qs = qm.getQuestRecord(58600);
        var infoNumber = qs.getInfoNumber();
        var expected = qs.getInfoEx(0);
        if (infoNumber > 0 && expected != null && expected.length > 0) {
            qm.setQuestProgress(58600, infoNumber, expected);
        }
        qm.dispose();
    } else {
        end(mode, type, selection);
    }
}
