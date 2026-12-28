/* The Long Road quest 1135 */
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }
    if (!qm.haveItem(4011007, 1)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.haveItem(4021009, 1)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.haveItem(4000121, 500)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.haveItem(4039012, 200)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    if (!qm.haveItem(4000039, 600)) { qm.sendOk("You do not have all the required items."); qm.dispose(); return; }
    qm.gainItem(4011007, -1);
    qm.gainItem(4021009, -1);
    qm.gainItem(4000121, -500);
    qm.gainItem(4039012, -200);
    qm.gainItem(4000039, -600);
    qm.gainItem(4039009, 1);
    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(1135).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("Gather the materials for Porter's Crystal Flask.");
        qm.forceStartQuest();
        qm.dispose();
    } else {
        end(mode, type, selection);
    }
}
