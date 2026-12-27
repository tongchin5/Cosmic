/*
	9270030.js
	Ralph the wanderer - Singapore Boat Quay Town
	Travels to MapleRoyals areas: Ulu City and Eastern China (Lushan Town).
*/

var status;
var choice;

var destinations = [
    "the Ulu City entrance",
    "Lushan Town in Eastern China",
    "Zipangu's Ninja Castle",
    "Thailand's Floating Market",
    "Shanghai Wai-Tan",
    "Neo Tokyo's Kamuna",
    "Lion King's Castle at Desolate Moor"
];
var maps = [
    541020000,
    702000000,
    800040000,
    500000000,
    701000000,
    802000100,
    211060000
];
var questChoices = [];

function start() {
    status = 0;
    choice = -1;
    questChoices = [];
    var Quest = Java.type("server.quest.Quest");
    var player = cm.getPlayer();
    var npc = cm.getNpc();
    var questDefs = [{id: 4526, name: "Entering Ulu City"}, {id: 4535, name: "Entering Ulu City"}];
    var text = "Where would you like to travel?";
    for (var i = 0; i < destinations.length; i++) {
        text += "\r\n#L" + i + "#" + destinations[i] + "#l";
    }
    for (var j = 0; j < questDefs.length; j++) {
        var q = Quest.getInstance(questDefs[j].id);
        if (q != null && cm.getQuestStatus(questDefs[j].id) == 0 && q.canStart(player, npc)) {
            questChoices.push(questDefs[j]);
            text += "\r\n#L" + (destinations.length + questChoices.length - 1) + "#Start quest: " + questDefs[j].name + "#l";
        }
    }
    cm.sendSimple(text);
}

function action(mode, type, selection) {
    if (mode != 1) {
        cm.dispose();
        return;
    }
    if (status == 0) {
        if (selection >= destinations.length) {
            var qd = questChoices[selection - destinations.length];
            if (qd != null) {
                var Quest = Java.type("server.quest.Quest");
                var quest = Quest.getInstance(qd.id);
                if (quest.canStart(cm.getPlayer(), cm.getNpc())) {
                    quest.start(cm.getPlayer(), cm.getNpc());
                    cm.sendOk("Quest started.");
                } else {
                    cm.sendOk("You cannot start this quest yet.");
                }
            }
            cm.dispose();
            return;
        }
        choice = selection;
        status++;
        cm.sendYesNo("Travel to " + destinations[choice] + "?");
    } else {
        cm.warp(maps[choice], 0);
        cm.dispose();
    }
}
