/* The Long Road quest 1128 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }

    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(1128).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("Find the Dragonfire Ring and bring it to Chun Ji.");
        qm.forceStartQuest();
        qm.dispose();
    } else {
        end(mode, type, selection);
    }
}
