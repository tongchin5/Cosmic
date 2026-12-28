function enter(pi) {
    var mapId = pi.getPlayer().getMapId();
    pi.playPortalSound();
    pi.warp(mapId === 921140000 ? 921140001 : 921140003, 0);
    return true;
}
