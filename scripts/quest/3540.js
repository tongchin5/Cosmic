/* In Search for the Lost Memory 3540 */
function start(mode, type, selection) {
    if (mode == -1 || mode == 0) { qm.dispose(); return; }
    qm.sendOk("The lost memory has been restored.");
    qm.forceStartQuest();
    qm.forceCompleteQuest();
    qm.dispose();
}
function end(mode, type, selection) { qm.dispose(); }
