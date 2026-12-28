function enter(pi) {
    pi.playPortalSound();
    pi.warp(pi.getMapId(), "start00");
    return true;
}
