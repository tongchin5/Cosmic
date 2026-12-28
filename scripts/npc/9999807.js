/*
	9999807.js
	Reuel - Alchemist of Life
	Map: Magatia - Zenumist Research Institute Lab - 2nd Floor Hallway (261010100)
	MapleRoyals "Search for the Elixir of Life" HP quest series
*/

var Elixir = Java.type('server.quest.ElixirOfLife');
var Quest = Java.type('server.quest.Quest');

function start() {
    var player = cm.getPlayer();

    if (!Elixir.isEligible(player)) {
        cm.sendOk("I only employ strong adventurers who have reached level 120 and completed their 4th job advancement. Magicians need not apply.");
        cm.dispose();
        return;
    }

    if (!cm.isQuestCompleted(Elixir.INTRO_QUEST)) {
        cm.startQuest(Elixir.INTRO_QUEST);
        Quest.getInstance(Elixir.INTRO_QUEST).complete(player, 9999807);
        cm.sendOk("Ah, another adventurer willing to help with my research! The Elixir of Life is real, and together we will find it. Return to me when you are ready to gather ingredients.");
        cm.dispose();
        return;
    }

    var ids = Elixir.QUEST_IDS;
    var active = -1;
    for (var i = 0; i < ids.length; i++) {
        if (cm.isQuestStarted(ids[i])) {
            active = ids[i];
            break;
        }
    }

    if (active == -1) {
        for (var i = 0; i < ids.length; i++) {
            if (!cm.isQuestCompleted(ids[i])) {
                active = ids[i];
                break;
            }
        }
        if (active == -1) {
            cm.sendOk("You have completed all of my research requests. Thank you for your help!");
            cm.dispose();
            return;
        }
        if (!cm.startQuest(active)) {
            cm.sendOk("I do not have any more work for you right now.");
            cm.dispose();
            return;
        }
    }

    var reqs = Elixir.getRequirements(active);
    var ready = true;
    var msg = "Did you bring all the ingredients I requested?\r\n\r\n";
    for (var i = 0; i < reqs.length; i++) {
        var itemId = reqs[i][0], count = reqs[i][1];
        var have = cm.haveItem(itemId, count) ? count : 0;
        if (!cm.haveItem(itemId, count)) {
            ready = false;
        }
        msg += "#v" + itemId + "# #t" + itemId + "# #b" + have + "/" + count + "#k\r\n";
    }

    if (!ready) {
        cm.sendOk(msg);
        cm.dispose();
        return;
    }

    var reward = Elixir.rollReward();
    if (!cm.canHold(reward[0], reward[1])) {
        cm.sendOk("Make sure you have a free spot in your inventory before I brew this.");
        cm.dispose();
        return;
    }

    for (var i = 0; i < reqs.length; i++) {
        cm.gainItem(reqs[i][0], -reqs[i][1]);
    }

    cm.gainItem(reward[0], reward[1]);
    cm.completeQuest(active);
    cm.sendOk("Excellent work! I brewed this from your ingredients. #v" + reward[0] + "# #t" + reward[0] + "# x" + reward[1]);
    cm.dispose();
}
