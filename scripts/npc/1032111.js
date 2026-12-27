/*
	NPC: Small Tree Stump
	MAP: Victoria Road - Top of the Tree That Grew (101010103)
	QUEST: Maybe it's Arwen! (20716)
*/

var status;

function start() {
    status = -1;
    action(1, 0, 0);
}

function action(mode, type, selection) {
    if (mode == -1 || (mode == 0 && status == 0)) {
        cm.dispose();
        return;
    } else if (mode == 0) {
        status--;
    } else {
        status++;
    }


    if (status == 0) {
        var SoY = Java.type('server.quest.SpringOfYouth');
        var emptyIds = [SoY.EMPTY_CHALICE_WARRIOR, SoY.EMPTY_CHALICE_MAGICIAN, SoY.EMPTY_CHALICE_OTHER];
        var emptyId = 0;
        for (var i = 0; i < emptyIds.length; i++) {
            if (cm.haveItem(emptyIds[i], 1)) {
                emptyId = emptyIds[i];
                break;
            }
        }
        if (emptyId != 0) {
            var rewardId = SoY.getChaliceRewardId(emptyId);
            if (!cm.canHold(rewardId, 1)) {
                cm.sendOk("Make sure you have a free spot in your USE inventory.");
            } else {
                cm.gainItem(emptyId, -1);
                cm.gainItem(rewardId, 1);
                cm.sendOk("You fill the Empty Chalice with the pure water from the Spring of Youth. Mar the Fairy's enchantment turns it into her enchanted chalice. #i" + rewardId + "# #t" + rewardId + "#");
            }
            cm.dispose();
            return;
        }
        if (cm.isQuestStarted(20716)) {
            if (!cm.hasItem(4032142)) {
                if (cm.canHold(4032142)) {
                    cm.gainItem(4032142, 1);
                    cm.sendOk("You bottled up some of the clear tree sap.  #i4032142#");
                } else {
                    cm.sendOk("Make sure you have a free spot in your ETC inventory.");
                }
            } else {
                cm.sendOk("A never ending flow of sap is coming from this small tree stump.");
            }
        } else {
            cm.sendOk("A never ending flow of sap is coming from this small tree stump.");
        }
    } else if (status == 1) {
        cm.dispose();

    }
}