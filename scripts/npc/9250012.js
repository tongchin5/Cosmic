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
    var defs = [{"id": 8736, "name": "Entering the Floating Market Protection Squad1", "action": "start"}, {"id": 8741, "name": "Entering the Floating Market Protection Squad6", "action": "end"}, {"id": 8742, "name": "Eliminating Jr.Necki and Toad", "action": "start"}, {"id": 8742, "name": "Eliminating Jr.Necki and Toad", "action": "end"}, {"id": 8743, "name": "The Lost Key", "action": "start"}, {"id": 8743, "name": "The Lost Key", "action": "end"}, {"id": 8744, "name": "Chai's First Crush 1", "action": "start"}, {"id": 8747, "name": "An Earring for Nid 1", "action": "start"}, {"id": 8749, "name": "Making Earrings for Nid 3", "action": "end"}, {"id": 8765, "name": "Chai's First Crush 3", "action": "end"}];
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
