/*
	Shared quest script for MapleRoyals "Search for the Elixir of Life" quests 59010-59039.
	Used by QuestScriptManager for Reuel's ingredient quests.
*/

function start(mode, type, selection) {
    if (mode == -1) {
        qm.dispose();
        return;
    }
    qm.forceStartQuest();
    qm.dispose();
}

function end(mode, type, selection) {
    if (mode == -1) {
        qm.dispose();
        return;
    }

    var Elixir = Java.type('server.quest.ElixirOfLife');
    var reqs = Elixir.getRequirements(qm.getQuest());
    if (reqs == null) {
        qm.dispose();
        return;
    }

    for (var i = 0; i < reqs.length; i++) {
        if (!qm.haveItem(reqs[i][0], reqs[i][1])) {
            qm.sendOk("You did not bring all the ingredients I requested. Come back when you have them.");
            qm.dispose();
            return;
        }
    }

    for (var i = 0; i < reqs.length; i++) {
        qm.gainItem(reqs[i][0], -reqs[i][1]);
    }

    var reward = Elixir.rollReward();
    qm.gainItem(reward[0], reward[1]);
    qm.forceCompleteQuest();
    qm.sendOk("Excellent work! I brewed this from your ingredients. #v" + reward[0] + "# #t" + reward[0] + "# x" + reward[1]);
    qm.dispose();
}
