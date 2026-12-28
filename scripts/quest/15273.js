/* Pink Bean Santa gift quest 15273 */
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    if (qm.isStart()) {
        qm.sendOk("Merry Christmas! Here is a present from Pink Bean Santa!");
        qm.forceStartQuest();
        qm.dispose();
    } else { qm.dispose(); }
}
function end(mode, type, selection) { qm.dispose(); }
