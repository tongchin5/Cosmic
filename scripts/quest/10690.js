function start(mode, type, selection) {
    qm.forceStartQuest();
    qm.dispose();
}

function end(mode, type, selection) {
    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(10690).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
