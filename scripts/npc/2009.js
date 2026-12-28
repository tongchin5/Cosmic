/*
	2009.js
	Bobby Buzzcut
	Quest 1080 - A Favour for Bobby
*/

var QUEST = 1080;

function start() {
    var player = cm.getPlayer();
    if (cm.isQuestCompleted(QUEST)) {
        cm.sendOk("Hey, you're looking good! Come back whenever you want to change your look.");
        cm.dispose();
        return;
    }
    if (cm.isQuestStarted(QUEST)) {
        if (cm.haveItem(4000001, 200) && cm.haveItem(4000004, 100) && cm.haveItem(4000019, 100)
            && cm.haveItem(4000000, 100) && cm.haveItem(4000016, 100)) {
            cm.sendOk("You're back! And you got the stuff! And the thangs, too! Sweet!!!");
            cm.completeQuest(QUEST);
        } else {
            cm.sendOk("Hmmm, you haven't got the items I need yet. Please find me 200 Orange Mushroom Caps, 100 Squishy Liquid, 100 of each Snail Shell and last but not least, 77 Spores.");
        }
        cm.dispose();
        return;
    }
    if (player.getLevel() < 15) {
        cm.sendOk("Come back when you're a little more experienced.");
        cm.dispose();
        return;
    }
    cm.sendYesNo("Hiya there! Are ya here to get cut or cut? I do many kinds of cutting! All I'm asking is that you get me some items first... Think we got a deal?");
}

function action(mode, type, selection) {
    if (mode == 1) {
        cm.startQuest(QUEST);
        cm.sendOk("Alrighty, then! Woo! Let's get going, I ain't got much of that patience...!");
    }
    cm.dispose();
}
