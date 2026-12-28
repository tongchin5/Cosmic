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
        qm.dispose();
    } else {
        end(mode, type, selection);
    }
}
