/* The Long Road quest 1126 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }
    if (!qm.haveItem(4039006, 200)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    qm.gainItem(4039006, -200);
    qm.forceCompleteQuest();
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
