package constants.game;

// MapleRoyals-style Bonus Party EXP: +10% per active party member (killed/whited a monster within 30s), capped at 6 members
public final class PartyExpBonus {
    public static final float BONUS_PER_ACTIVE_MEMBER = 0.10f;
    public static final int MAX_ACTIVE_MEMBERS = 6;
    public static final long ACTIVITY_TIMEOUT_MILLIS = 30_000L;

    private PartyExpBonus() {
    }

    public static float getBonusMod(int activeMembers) {
        int capped = Math.max(0, Math.min(activeMembers, MAX_ACTIVE_MEMBERS));
        return BONUS_PER_ACTIVE_MEMBER * capped;
    }
}
