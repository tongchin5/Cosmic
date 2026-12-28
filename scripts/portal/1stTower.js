var destinations = {
    211060200: {
        "west00": [211060100, "east00"],
        "east00": [211060300, "west00"]
    }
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
