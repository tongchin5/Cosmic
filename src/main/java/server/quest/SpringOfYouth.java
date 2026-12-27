package server.quest;

// MapleRoyals "Water from the Spring of Youth" (quests 3560-3564 / Mar the Fairy)
public final class SpringOfYouth {
    public static final int MIN_LEVEL = 70;

    public static final int[] QUEST_IDS = {3560, 3561, 3562, 3563, 3564};

    public static final int EMPTY_CHALICE_OTHER = 4039021;
    public static final int EMPTY_CHALICE_WARRIOR = 4039022;
    public static final int EMPTY_CHALICE_MAGICIAN = 4039057;

    public static final int CHALICE_OTHER = 2002033;   // +100 MaxHP
    public static final int CHALICE_WARRIOR = 2002034; // +200 MaxHP
    public static final int CHALICE_MAGICIAN = 2002039; // +50 MaxHP

    private SpringOfYouth() {
    }

    public static boolean isEmptyChalice(int itemId) {
        return itemId == EMPTY_CHALICE_OTHER || itemId == EMPTY_CHALICE_WARRIOR || itemId == EMPTY_CHALICE_MAGICIAN;
    }

    public static int getChaliceRewardId(int emptyChaliceId) {
        return switch (emptyChaliceId) {
            case EMPTY_CHALICE_WARRIOR -> CHALICE_WARRIOR;
            case EMPTY_CHALICE_MAGICIAN -> CHALICE_MAGICIAN;
            case EMPTY_CHALICE_OTHER -> CHALICE_OTHER;
            default -> 0;
        };
    }
}
