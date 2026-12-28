function start(mode, type, selection) {
    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(10670).start(qm.getPlayer(), qm.getNpc());
    var qs = qm.getQuestRecord(10670);
    var infoNumber = qs.getInfoNumber();
    var expected = qs.getInfoEx(0);
    if (infoNumber > 0 && expected != null && expected.length > 0) {
        qm.setQuestProgress(10670, infoNumber, expected);
    }
    qm.dispose();
}

function end(mode, type, selection) {
    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(10670).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
