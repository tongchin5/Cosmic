/* Quest 8836 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }
    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(8836).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("Gather food for the Christmas feast.");
        qm.forceStartQuest();
        qm.dispose();
    } else { end(mode, type, selection); }
}
