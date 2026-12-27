var status = -1;
var exchangeItem = 4000439;

function originalStart() {
    action(1, 0, 0);
}

function originalAction(mode, type, selection) {
    if (mode == 1) {
        status++;
    } else {
        cm.dispose();
        return;
    }
    if (status == 0) {
        cm.sendSimple("My name is #p2131001#, I am the strongest magician around these parts.#b\r\n#L0#Hey, take these rubbles. You can perform your magic on them.#l");
    } else if (status == 1) {
        if (!cm.haveItem(exchangeItem, 100)) {
            cm.sendNext("You don't have enough... I need at least 100.");
            cm.dispose();
        } else {
            // thanks yuxaij for noticing a few methods having parameters not matching the expected Math library function parameter types
            cm.sendGetNumber("Hey, that's a good idea! I can give you #i4310000#Perfect Pitch for each 100 #i" + exchangeItem + "##t" + exchangeItem + "# you give me. How many do you want? (Current Items: " + cm.itemQuantity(exchangeItem) + ")", Math.min(300, cm.itemQuantity(exchangeItem) / 100), 1, Math.min(300, cm.itemQuantity(exchangeItem) / 100));
        }
    } else if (status == 2) {
        if (selection >= 1 && selection <= cm.itemQuantity(exchangeItem) / 100) {
            if (!cm.canHold(4310000, selection)) {
                cm.sendOk("Please make some space in ETC tab.");
            } else {
                cm.gainItem(4310000, selection);
                cm.gainItem(exchangeItem, -(selection * 100));
                cm.sendOk("Thanks!");
            }
        }
        cm.dispose();
    }
}

var _questChoices = [];
var _questMenuActive = false;

function start() {
    _questChoices = [];
    _questMenuActive = false;
    var Quest = Java.type("server.quest.Quest");
    var player = cm.getPlayer();
    var npc = cm.getNpc();
    var defs = [{"id": 31205, "name": "Exploration Captain, Athena Pierce", "action": "end"}, {"id": 31206, "name": "Perzen's Barrier", "action": "start"}, {"id": 31206, "name": "Perzen's Barrier", "action": "end"}, {"id": 31217, "name": "Fever Medicine", "action": "end"}, {"id": 31218, "name": "Child of Destiny", "action": "start"}, {"id": 31218, "name": "Child of Destiny", "action": "end"}, {"id": 31227, "name": "Unavoidable Fate", "action": "end"}, {"id": 31228, "name": "Choosing Survival", "action": "start"}, {"id": 31228, "name": "Choosing Survival", "action": "end"}, {"id": 31229, "name": "Lady of the Corrupted Forest", "action": "start"}, {"id": 31229, "name": "Lady of the Corrupted Forest", "action": "end"}];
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
