/* Lion King's Castle quest 3162 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }
    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(3162).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("Rescue the residents of the Lion King's Castle!");
        qm.forceStartQuest();
        var qs = qm.getQuestRecord(3162);
        var infoNumber = qs.getInfoNumber();
        var expected = qs.getInfoEx(0);
        if (infoNumber > 0 && expected != null && expected.length > 0) {
            qm.setQuestProgress(3162, infoNumber, expected);
        }
        qm.dispose();
    } else {
        end(mode, type, selection);
    }
}
