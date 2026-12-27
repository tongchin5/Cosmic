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
    cm.sendSimple("Where would you like to travel?\r\n#L0#Ulu City\r\n#L1#Eastern China (Lushan Town)\r\n#L2#Zipangu (Ninja Castle)\r\n#L3#Thailand (Floating Market)\r\n#L4#Shanghai Wai-Tan (China)#l");
}

function action(mode, type, selection) {
    if (mode != 1) {
        cm.dispose();
        return;
    }
    if (status == 0) {
        choice = selection;
        status++;
        cm.sendYesNo(choice == 0 ? "Travel to the Ulu City entrance?" : (choice == 1 ? "Travel to Lushan Town in Eastern China?" : (choice == 2 ? "Travel to Zipangu's Ninja Castle?" : (choice == 3 ? "Travel to Thailand's Floating Market?" : "Travel to Shanghai Wai-Tan?"))));
    } else {
        if (choice == 0) {
            cm.warp(541020000, 0);
        } else if (choice == 1) {
            cm.warp(702000000, 0);
        } else if (choice == 2) {
            cm.warp(800040000, 0);
        } else if (choice == 3) {
            cm.warp(500000000, 0);
        } else {
            cm.warp(701000000, 0);
        }
        cm.dispose();
    }
}
