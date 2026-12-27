package constants.game;

// MapleRoyals-style 3rd/4th job advancement HP boosts (all classes except Magicians)
public final class JobAdvanceHp {
    private static final int[] WARRIOR_3RD = {1000, 1050};
    private static final int[] WARRIOR_4TH = {1800, 1850};
    private static final int[] OTHER_3RD = {600, 650};
    private static final int[] OTHER_4TH = {900, 950};

    private JobAdvanceHp() {
    }

    public static int[] getBoostedHpRange(int jobId) {
        int job = jobId % 1000;
        boolean thirdJob = job % 10 == 1;
        boolean fourthJob = job % 10 == 2;
        if (!thirdJob && !fourthJob) {
            return null;
        }
        if (job > 0 && job < 200) {
            return thirdJob ? WARRIOR_3RD : WARRIOR_4TH;
        }
        if (job >= 300 && job < 600) {
            return thirdJob ? OTHER_3RD : OTHER_4TH;
        }
        return null;
    }
}
