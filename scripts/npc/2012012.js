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
    var defs = [{"id": 8725, "name": "Lisa's Sad Story", "action": "end"}, {"id": 8726, "name": "Lisa's Revenge", "action": "start"}, {"id": 8728, "name": "Hughes's Colossal Mistake", "action": "end"}, {"id": 8729, "name": "Lisa's Make-up Kit", "action": "start"}];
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
        cm.sendOk("Can you help me find the Ancient Book? I lost it somewhere in El Nath...");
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
