package server.quest;

import client.Job;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// MapleRoyals-style "Water from the Spring of Youth" 5-part HP quest series (Mar the Fairy)
public final class SpringOfYouth {
    private static final Logger log = LoggerFactory.getLogger(SpringOfYouth.class);

    public static final int MIN_LEVEL = 70;
    public static final int MAX_STAGE = 5;

    public static final int SAP_OF_ANCIENT_TREE = 2012002;
    public static final int MEDICINE_WITH_WEIRD_VIBES = 4000036;
    public static final int SQUISHY_LIQUID = 4000004;
    public static final int MALADYS_EXPERIMENTAL_FROG = 4000041;
    public static final int NEPENDEATHS_HONEY = 2022039;

    public static final int[] ITEM_IDS = {
            SAP_OF_ANCIENT_TREE, MEDICINE_WITH_WEIRD_VIBES, SQUISHY_LIQUID, MALADYS_EXPERIMENTAL_FROG, NEPENDEATHS_HONEY
    };

    private static final int[][] REQUIRED_QUANTITIES = {
            {5, 40, 40, 40, 1},
            {10, 70, 70, 70, 2},
            {15, 100, 100, 100, 3},
            {20, 150, 150, 150, 4},
            {25, 200, 200, 200, 5}
    };

    private SpringOfYouth() {
    }

    public static int[] getRequiredQuantities(int stage) {
        if (stage < 1 || stage > MAX_STAGE) {
            throw new IllegalArgumentException("Invalid Spring of Youth stage: " + stage);
        }
        return REQUIRED_QUANTITIES[stage - 1].clone();
    }

    public static int getRewardHp(Job job) {
        if (job.isA(Job.WARRIOR)) {
            return 200;
        }
        if (job.isA(Job.MAGICIAN)) {
            return 50;
        }
        return 100;
    }

    public static int getStage(int charid) {
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT stage FROM spring_of_youth WHERE charid = ?")) {
            ps.setInt(1, charid);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt("stage") : 0;
            }
        } catch (SQLException e) {
            log.error("Failed to load Spring of Youth stage for character {}", charid, e);
            return 0;
        }
    }

    public static void setStage(int charid, int stage) {
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO spring_of_youth (charid, stage) VALUES (?, ?) ON DUPLICATE KEY UPDATE stage = ?")) {
            ps.setInt(1, charid);
            ps.setInt(2, stage);
            ps.setInt(3, stage);
            ps.executeUpdate();
        } catch (SQLException e) {
            log.error("Failed to save Spring of Youth stage {} for character {}", stage, charid, e);
        }
    }
}
