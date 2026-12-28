/* Lion King's Castle quest 3175 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }
    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(3175).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("The Lion King needs your help.");
        var Quest = Java.type("server.quest.Quest");
        Quest.getInstance(3175).start(qm.getPlayer(), qm.getNpc());
        qm.dispose();
    } else {
        end(mode, type, selection);
    }
}
