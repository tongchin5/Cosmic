package server.quest;

import client.Character;
import provider.Data;
import provider.DataTool;
import provider.wz.XMLDomMapleData;
import tools.Randomizer;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

// MapleRoyals "Search for the Elixir of Life" (Reuel, quests 59010-59039)
public final class ElixirOfLife {
    public static final int MIN_LEVEL = 120;
    public static final int INTRO_QUEST = 59000;
    public static final int REWARD_TONIC_OF_CREATION = 2002035; // +10 MaxHP
    public static final int REWARD_CHAOS_ELIXIR = 2002036;      // +20 MaxHP

    public static final int[] QUEST_IDS = new int[30];

    static {
        for (int i = 0; i < 30; i++) {
            QUEST_IDS[i] = 59010 + i;
        }
    }

    private static volatile Map<Integer, int[][]> requirements;

    private ElixirOfLife() {
    }

    private static Path resolveCheckPath() {
        String property = System.getProperty("wz-path");
        if (property != null && !property.isBlank()) {
            Path candidate = Path.of(property, "Quest.wz", "Check.img.xml");
            if (Files.exists(candidate)) {
                return candidate;
            }
        }
        return Path.of("wz", "Quest.wz", "Check.img.xml");
    }

    private static Map<Integer, int[][]> loadRequirements() {
        Map<Integer, int[][]> result = new LinkedHashMap<>();
        Path checkPath = resolveCheckPath();
        Data check;
        try (FileInputStream fis = new FileInputStream(checkPath.toFile())) {
            check = new XMLDomMapleData(fis, checkPath.getParent());
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read " + checkPath, e);
        }
        for (int questId : QUEST_IDS) {
            Data items = check.getChildByPath(questId + "/1/item");
            if (items == null) {
                continue;
            }
            int[][] reqs = new int[items.getChildren().size()][2];
            int index = 0;
            for (Data item : items.getChildren()) {
                reqs[index][0] = DataTool.getInt(item.getChildByPath("id"));
                reqs[index][1] = DataTool.getInt(item.getChildByPath("count"), 1);
                index++;
            }
            result.put(questId, reqs);
        }
        return result;
    }

    public static int[][] getRequirements(int questId) {
        Map<Integer, int[][]> reqs = requirements;
        if (reqs == null) {
            synchronized (ElixirOfLife.class) {
                reqs = requirements;
                if (reqs == null) {
                    reqs = loadRequirements();
                    requirements = reqs;
                }
            }
        }
        int[][] found = reqs.get(questId);
        if (found == null) {
            return null;
        }
        int[][] copy = new int[found.length][];
        for (int i = 0; i < found.length; i++) {
            copy[i] = found[i].clone();
        }
        return copy;
    }

    public static boolean isEligible(Character chr) {
        return chr != null && isEligible(chr.getLevel(), chr.getJob().getId());
    }

    static boolean isEligible(int level, int jobId) {
        if (level < MIN_LEVEL) {
            return false;
        }
        // Matches the MapleRoyals quest 59000 job whitelist: Beginner or Explorer 4th job, excluding Magicians.
        return switch (jobId) {
            case 0, 112, 122, 132, 312, 322, 412, 422, 512, 522 -> true;
            default -> false;
        };
    }

    // Returns {itemId, quantity}: 1-2 Chaos Elixir (+20 HP) or 3-5 Tonic of Creation (+10 HP), average 35 HP
    public static int[] rollReward() {
        if (Randomizer.nextInt(2) == 0) {
            return new int[]{REWARD_CHAOS_ELIXIR, 1 + Randomizer.nextInt(2)};
        }
        return new int[]{REWARD_TONIC_OF_CREATION, 3 + Randomizer.nextInt(3)};
    }
}
