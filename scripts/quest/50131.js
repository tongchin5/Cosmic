/* Delivering Santa's Presents finale 50131 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }
    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(50131).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("Thank you for delivering all the presents!");
        qm.forceStartQuest();
        qm.dispose();
    } else { end(mode, type, selection); }
}
