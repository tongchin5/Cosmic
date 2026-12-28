/* Yummy Meat for Pink Bean Santa */
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("Bring me some delicious Yummy Meat!");
        var Quest = Java.type("server.quest.Quest");
        Quest.getInstance(15286).start(qm.getPlayer(), qm.getNpc());
        qm.dispose();
    } else { end(mode, type, selection); }
}
function end(mode, type, selection) {
    if (mode != 1) { qm.dispose(); return; }
    if (qm.haveItem(3996071, 1)) {
        if (!qm.canHold(3996072, 1)) {
            qm.sendOk("Make sure you have a free spot in your inventory.");
            qm.dispose();
            return;
        }
        qm.gainItem(3996071, -1);
        qm.gainItem(3996072, 1);
    }
    if (!qm.haveItem(3996072, 1)) { qm.sendOk("You still need Yummy Meat."); qm.dispose(); return; }
    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(15286).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
