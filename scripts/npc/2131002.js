/* Author: aaroncsn <MapleSea Like, Incomplete>
	NPC Name: 		Euryth
	Map(s): 		Elin Forest:Altair Camp(300000000)
	Description: 		Unknown
*/

function originalStart() {
    cm.sendOk("My name is #p2131002#... As you can see, I am a fairy. People tell me I do not act fairy-like, but... I like making things out of metal objects. Shhh, don't tell this to anyone, but I also like MMA.");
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
    var defs = [{"id": 31201, "name": "Lush Forest", "action": "start"}, {"id": 31207, "name": "Yuris' Sudden Craving", "action": "start"}, {"id": 31209, "name": "An Elven Surprise", "action": "end"}, {"id": 31225, "name": "Yuris' Communication Device", "action": "start"}];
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
