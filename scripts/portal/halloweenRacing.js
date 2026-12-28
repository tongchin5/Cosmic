function enter(pi) {
    var mapId = pi.getPlayer().getMapId();
    var exitMap = Math.floor(mapId / 1000) * 1000 + 500;
    pi.playPortalSound();
    pi.warp(exitMap, "sp");
    return true;
}
