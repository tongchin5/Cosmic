var destinations = {
    211060600: { "west00": [211060500, "east00"] },
    211060600: { "east00": [211060700, "west00"] },
    211060600: { "out00": [211060410, "in01"] },
    211060600: { "out01": [211060610, "in00"] },
    211060600: { "out10": [211060620, "in00"] }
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
