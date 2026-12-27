function enter(pi) {
    var mapId = pi.getPlayer().getMapId();
    if (mapId > 211080100) {
        pi.playPortalSound();
        pi.warp(mapId - 100, 0);
        return true;
    }
    pi.playPortalSound();
    pi.warp(211080000, "east00");
    return true;
}
