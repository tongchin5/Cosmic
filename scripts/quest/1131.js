/* The Long Road quest 1131 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }
    if (!qm.haveItem(4000081, 200)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.haveItem(4000383, 200)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.haveItem(4000120, 100)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.haveItem(2012000, 30)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.canHold(4039010, 1)) { qm.sendOk("Make sure you have a free spot in your inventory."); qm.dispose(); return; }
    qm.gainItem(4000081, -200);
    qm.gainItem(4000383, -200);
    qm.gainItem(4000120, -100);
    qm.gainItem(2012000, -30);
    qm.gainItem(4039010, 1);
    qm.forceCompleteQuest();
    qm.dispose();
}
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("Gather the ancient recipe ingredients for Carson.");
        qm.forceStartQuest();
        qm.dispose();
    } else {
        end(mode, type, selection);
    }
}
