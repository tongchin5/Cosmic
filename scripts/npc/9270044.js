/*
	Auto-generated MapleRoyals quest NPC script.
	Offers available start/complete actions for the ported quests handled by this NPC.
*/

var choices;

function start() {
    choices = [];
    var Quest = Java.type("server.quest.Quest");
    var player = cm.getPlayer();
    var npc = cm.getNpc();
    var defs = [{"id": 4526, "name": "Entering Ulu City", "action": "end"}, {"id": 4527, "name": "Pushing Forward in Ulu City", "action": "start"}, {"id": 4527, "name": "Pushing Forward in Ulu City", "action": "end"}, {"id": 4528, "name": "Ulu City Energy Thieves", "action": "start"}, {"id": 4528, "name": "Ulu City Energy Thieves", "action": "end"}, {"id": 4529, "name": "Lost Mallet", "action": "start"}, {"id": 4529, "name": "Lost Mallet", "action": "end"}, {"id": 4530, "name": "Savior of Ulu City", "action": "start"}, {"id": 4530, "name": "Savior of Ulu City", "action": "end"}, {"id": 4535, "name": "Entering Ulu City", "action": "end"}, {"id": 4536, "name": "Pushing Forward in Ulu City", "action": "start"}, {"id": 4536, "name": "Pushing Forward in Ulu City", "action": "end"}, {"id": 4537, "name": "Ulu City Energy Thieves", "action": "start"}, {"id": 4537, "name": "Ulu City Energy Thieves", "action": "end"}, {"id": 4538, "name": "Savior of Ulu City", "action": "start"}, {"id": 4538, "name": "Savior of Ulu City", "action": "end"}];
    for (var i = 0; i < defs.length; i++) {
        var def = defs[i];
        var status = cm.getQuestStatus(def.id);
        var quest = Quest.getInstance(def.id);
        if (quest == null) {
            continue;
        }
        if (def.action === "start" && status == 0 && quest.canStart(player, npc)) {
            choices.push({label: "Start: " + def.name, id: def.id, action: "start"});
        } else if (def.action === "end" && status == 1 && quest.canComplete(player, npc)) {
            choices.push({label: "Complete: " + def.name, id: def.id, action: "end"});
        }
    }
    if (choices.length === 0) {
        cm.sendOk("I don't have anything for you right now.");
        cm.dispose();
        return;
    }
    var text = "How can I help you?";
    for (var j = 0; j < choices.length; j++) {
        text += "\r\n#L" + j + "#" + choices[j].label + "#l";
    }
    cm.sendSimple(text);
}

function action(mode, type, selection) {
    if (mode !== 1 || !choices || selection < 0 || selection >= choices.length) {
        cm.dispose();
        return;
    }
    var choice = choices[selection];
    var Quest = Java.type("server.quest.Quest");
    var quest = Quest.getInstance(choice.id);
    var player = cm.getPlayer();
    var npc = cm.getNpc();
    if (choice.action === "start" && quest.canStart(player, npc)) {
        quest.start(player, npc);
        cm.sendOk("Quest started.");
    } else if (choice.action === "end" && quest.canComplete(player, npc)) {
        quest.complete(player, npc);
        cm.sendOk("Quest completed.");
    } else {
        cm.sendOk("You cannot do that right now.");
    }
    cm.dispose();
}
