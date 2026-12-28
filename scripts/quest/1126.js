/* The Long Road quest 1126 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }

    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(1126).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("Bring 200 of Blin's Flame to Chumji.");
        qm.forceStartQuest();
        qm.dispose();
    } else {
        end(mode, type, selection);
    }
}
