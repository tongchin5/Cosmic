/* Author: aaroncsn <MapleSea Like, Incomplete>
	NPC Name: 		Athena Pierce
	Map(s): 		Altair Camp: Conference Hall(300000010)
	Description: 		Unknown
*/

function originalStart() {
    cm.sendOk("It is been a while since we left Ossyria to avoid the Black Magician. If not for the world tree, I do not know where we would have been. I have been trying to establish myself here, but that is not easy. I wonder how things are like back home.");
    cm.dispose();
}

var _questChoices = [];
var _questMenuActive = false;

function start() {
    _questChoices = [];
    _questMenuActive = false;
    var Quest = Java.type("server.quest.Quest");
    var player = cm.getPlayer();
    var npc = cm.getNpc();
    var defs = [{"id": 31204, "name": "Another Me?", "action": "end"}, {"id": 31205, "name": "Exploration Captain, Athena Pierce", "action": "start"}, {"id": 31211, "name": "Athena Pierce's Concerns", "action": "start"}, {"id": 31212, "name": "The Violent Forest", "action": "end"}, {"id": 31213, "name": "Town Planning", "action": "start"}, {"id": 31226, "name": "Darkness Draws Near", "action": "end"}, {"id": 31227, "name": "Unavoidable Fate", "action": "start"}, {"id": 31232, "name": "Title - Ellin Forest Guardian", "action": "start"}];
    for (var i = 0; i < defs.length; i++) {
        var def = defs[i];
        var status = cm.getQuestStatus(def.id);
        var quest = Quest.getInstance(def.id);
        if (quest == null) {
            continue;
        }
        if (def.action === "start" && status == 0 && quest.canStart(player, npc)) {
            _questChoices.push({label: "Start: " + def.name, id: def.id, action: "start"});
        } else if (def.action === "end" && status == 1 && quest.canComplete(player, npc)) {
            _questChoices.push({label: "Complete: " + def.name, id: def.id, action: "end"});
        }
    }
    if (_questChoices.length === 0) {
        originalStart();
        return;
    }
    _questMenuActive = true;
    var text = "How can I help you?";
    for (var j = 0; j < _questChoices.length; j++) {
        text += "\r\n#L" + j + "#" + _questChoices[j].label + "#l";
    }
    cm.sendSimple(text);
}

function action(mode, type, selection) {
    if (!_questMenuActive) {
        originalAction(mode, type, selection);
        return;
    }
    if (mode !== 1 || selection < 0 || selection >= _questChoices.length) {
        cm.dispose();
        return;
    }
    var choice = _questChoices[selection];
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
