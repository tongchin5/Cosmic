/*
	9270030.js
	Ralph the wanderer - Singapore Boat Quay Town
	Travels to MapleRoyals areas: Ulu City and Eastern China (Lushan Town).
*/

var status;
var choice;

function start() {
    status = 0;
    choice = -1;
    cm.sendSimple("Where would you like to travel?\r\n#L0#Ulu City\r\n#L1#Eastern China (Lushan Town)\r\n#L2#Zipangu (Ninja Castle)\r\n#L3#Thailand (Floating Market)\r\n#L4#Shanghai Wai-Tan (China)\r\n#L5#Neo Tokyo (Kamuna)\r\n#L6#Lion King's Castle (Desolate Moor)#l");
}

function action(mode, type, selection) {
    if (mode != 1) {
        cm.dispose();
        return;
    }
    if (status == 0) {
        choice = selection;
        status++;
        var destinations = [
            "the Ulu City entrance",
            "Lushan Town in Eastern China",
            "Zipangu's Ninja Castle",
            "Thailand's Floating Market",
            "Shanghai Wai-Tan",
            "Neo Tokyo's Kamuna",
            "Lion King's Castle at Desolate Moor"
        ];
        cm.sendYesNo("Travel to " + destinations[choice] + "?");
    } else {
        var maps = [
            541020000,
            702000000,
            800040000,
            500000000,
            701000000,
            802000100,
            211060000
        ];
        cm.warp(maps[choice], 0);
        cm.dispose();
    }
}
