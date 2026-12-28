function enter(pi) {
    var pn = pi.getPortal().getName();
    if (pn.indexOf("next") == 0) {
        pi.playPortalSound();
        pi.warp(674012011, 0);
        return true;
    }
    if (pn.indexOf("out") == 0) {
        pi.playPortalSound();
        pi.warp(674012000, 0);
        return true;
    }
    return false;
}
