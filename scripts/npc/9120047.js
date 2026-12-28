/*
	Auto-generated MapleRoyals quest NPC script.
	Offers available start/complete actions for ported Neo Tokyo quests handled by this NPC.
*/

var choices;

function start() {
    choices = [];
    var Quest = Java.type("server.quest.Quest");
    var player = cm.getPlayer();
    var npc = cm.getNpc();
    var defs = [{"id": 50002, "name": "Dida, the Center of Controversy", "action": "start"}, {"id": 50002, "name": "Dida, the Center of Controversy", "action": "end"}, {"id": 50003, "name": "I'm Going to Stop It!", "action": "start"}, {"id": 50008, "name": "The Father of \"Symbol of Peace\"", "action": "end"}, {"id": 50009, "name": "AI and Love", "action": "start"}];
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
        cm.sendOk("I have nothing for you right now.");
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
