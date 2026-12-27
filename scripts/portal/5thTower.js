var destinations = {
    211061000: { "west00": [211060900, "east00"] },
    211061000: { "out00": [211060810, "in01"] },
    211061000: { "out10": [211060820, "in01"] },
    211061000: { "out20": [211060830, "in01"] }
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
