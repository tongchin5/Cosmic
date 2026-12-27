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
    var defs = [{"id": 8725, "name": "Lisa's Sad Story", "action": "start"}, {"id": 8729, "name": "Lisa's Make-up Kit", "action": "end"}, {"id": 8730, "name": "Ponlaa's Party Dress & Glass Shoes", "action": "start"}, {"id": 8732, "name": "The Party Dress & the Glass Shoes are Ready", "action": "end"}, {"id": 8747, "name": "An Earring for Nid 1", "action": "end"}, {"id": 8748, "name": "Making Earrings for Nid 2", "action": "start"}, {"id": 8748, "name": "Making Earrings for Nid 2", "action": "end"}, {"id": 8749, "name": "Making Earrings for Nid 3", "action": "start"}, {"id": 8752, "name": "The Welcoming Ritual 2", "action": "end"}, {"id": 8753, "name": "The Welcoming Ritual 3", "action": "start"}, {"id": 8783, "name": "Lost Banana Leaf", "action": "start"}, {"id": 8783, "name": "Lost Banana Leaf", "action": "end"}];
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
