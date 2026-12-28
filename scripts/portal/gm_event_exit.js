function enter(pi) {
    pi.playPortalSound();
    pi.warp(pi.getMap().getReturnMap().getId(), "sp");
    return true;
}
