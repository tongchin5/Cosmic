/* The Long Road quest 1137 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }
    if (!qm.haveItem(4039011, 1)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.haveItem(4005000, 1)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.haveItem(4005001, 1)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.haveItem(4005002, 1)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.haveItem(4005003, 1)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.haveItem(4005004, 1)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (qm.getMeso() < 1000000) { qm.sendOk("You do not have the required 1,000,000 mesos."); qm.dispose(); return; }
    if (!qm.canHold(4031062, 1)) { qm.sendOk("Make sure you have a free spot in your inventory."); qm.dispose(); return; }
    qm.gainItem(4039011, -1);
    qm.gainItem(4005000, -1);
    qm.gainItem(4005001, -1);
    qm.gainItem(4005002, -1);
    qm.gainItem(4005003, -1);
    qm.gainItem(4005004, -1);
    qm.gainMeso(-1000000);
    qm.gainItem(4031062, 1);
    qm.forceCompleteQuest();
    qm.dispose();
}
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("Bring the Powerless Breath of Lava, the Fire Crystal, and the magic crystals to Chun Ji.");
        qm.forceStartQuest();
        qm.dispose();
    } else {
        end(mode, type, selection);
    }
}
