/* The Long Road quest 1128 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }
    if (!qm.haveItem(4039007, 1)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    qm.gainItem(4039007, -1);
    qm.forceCompleteQuest();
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
