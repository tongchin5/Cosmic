function enter(pi) {
    var mapId = pi.getPlayer().getMapId();
    if (mapId === 211080000) {
        pi.playPortalSound();
        pi.warp(211080100, "west00");
        return true;
    }
    if (mapId === 211080100 || mapId === 211080200) {
        pi.playPortalSound();
        pi.warp(mapId + 100, "west00");
        return true;
    }
    return false;
}
