var destinations = {
    211060400: { "west00": [211060300, "east00"] },
    211060400: { "east00": [211060500, "west00"] },
    211060400: { "out00": [211060410, "in00"] }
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
