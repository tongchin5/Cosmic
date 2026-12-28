/* The Long Road quest 1129 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }
    if (!qm.haveItem(4039010, 1)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.haveItem(4039009, 1)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.haveItem(4001006, 1)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    qm.gainItem(4039010, -1);
    qm.gainItem(4039009, -1);
    qm.gainItem(4001006, -1);
    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(1129).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("Bring Porter's Crystal Flask, the Mysterious Substance, and the Fire Ore to Chun Ji.");
        qm.forceStartQuest();
        qm.dispose();
    } else {
        end(mode, type, selection);
    }
}
