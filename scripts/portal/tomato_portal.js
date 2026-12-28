function enter(pi) {
    var pn = pi.getPortal().getName();
    if (pn.indexOf("next") == 0 || pn.indexOf("out") == 0) {
        pi.warp(674012000, 0);
        return true;
    }
    return false;
}
