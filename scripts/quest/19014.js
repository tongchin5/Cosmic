function start(mode, type, selection) {
    qm.forceStartQuest();
    var qs = qm.getQuestRecord(19014);
    var infoNumber = qs.getInfoNumber();
    var expected = qs.getInfoEx(0);
    if (infoNumber > 0 && expected != null && expected.length > 0) {
        qm.setQuestProgress(19014, infoNumber, expected);
    }
    qm.dispose();
}

function end(mode, type, selection) {
    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(19014).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
