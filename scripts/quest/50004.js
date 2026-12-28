/* Neo Tokyo story quest 50004: A Rush of Core Blaze */
var status = -1;

function start(mode, type, selection) {
    if (mode == -1 || mode == 0) {
        qm.dispose();
        return;
    }
    if (qm.isStart()) {
        qm.sendOk("...");
        qm.forceStartQuest();
        qm.dispose();
    } else {
        end(mode, type, selection);
    }
}

function end(mode, type, selection) {
    if (mode != 1) {
        qm.dispose();
        return;
    }
    var Quest = Java.type("server.quest.Quest");
    Quest.getInstance(50004).complete(qm.getPlayer(), qm.getNpc());
    qm.dispose();
}
