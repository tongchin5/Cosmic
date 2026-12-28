function enter(pi) {
    pi.playPortalSound();
    pi.warp(pi.getMap().getReturnMap().getId(), 0);
    return true;
}
