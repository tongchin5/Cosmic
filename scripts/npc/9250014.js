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
    var defs = [{"id": 8730, "name": "Ponlaa's Party Dress & Glass Shoes", "action": "end"}, {"id": 8731, "name": "Chief's Request", "action": "start"}, {"id": 8731, "name": "Chief's Request", "action": "end"}, {"id": 8732, "name": "The Party Dress & the Glass Shoes are Ready", "action": "start"}, {"id": 8739, "name": "Entering the Floating Market Protection Squad4", "action": "end"}, {"id": 8740, "name": "Entering the Floating Market Protection Squad5", "action": "start"}, {"id": 8751, "name": "The Welcoming Ritual 1", "action": "start"}, {"id": 8755, "name": "The Welcoming Ritual 5", "action": "end"}, {"id": 8756, "name": "The Plan to Win His Heart", "action": "end"}, {"id": 8757, "name": "The Chief Refuses", "action": "start"}, {"id": 8758, "name": "Chief's Fruit Pot", "action": "end"}, {"id": 8759, "name": "The Seducer and Its Strange Ingredients", "action": "start"}, {"id": 8759, "name": "The Seducer and Its Strange Ingredients", "action": "end"}, {"id": 8760, "name": "The Seducer", "action": "start"}];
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
