/*
	9270030.js
	Ralph the wanderer - Singapore Boat Quay Town
	Travels to Ulu City Entrance (MapleRoyals Ulu City access).
*/

var status = 0;

function start() {
    status = 0;
    cm.sendYesNo("The Ulu City entrance is just past the docks. Would you like me to show you the way?");
}

function action(mode, type, selection) {
    if (mode != 1) {
        cm.dispose();
        return;
    }
    cm.warp(541020000, 0);
    cm.dispose();
}
