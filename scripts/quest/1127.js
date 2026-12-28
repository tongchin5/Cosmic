/* The Long Road quest 1127 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }

    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(1127).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("Speak with the people of El Nath.");
        qm.forceStartQuest();
        qm.dispose();
    } else {
        end(mode, type, selection);
    }
}
