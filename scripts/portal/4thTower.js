var destinations = {
    211060800: { "west00": [211060700, "east00"] },
    211060800: { "east00": [211060900, "west00"] },
    211060800: { "out00": [211060610, "in01"] },
    211060800: { "out01": [211060810, "in00"] },
    211060800: { "out10": [211060620, "in01"] },
    211060800: { "out11": [211060820, "in00"] },
    211060800: { "out20": [211060830, "in00"] }
};

function enter(pi) {
    var mapId = pi.getPlayer().getMapId();
    var portalName = pi.getPortal().getName();
    var byMap = destinations[mapId];
    if (byMap && byMap[portalName]) {
        pi.playPortalSound();
        pi.warp(byMap[portalName][0], byMap[portalName][1]);
        return true;
    }
    return false;
}
