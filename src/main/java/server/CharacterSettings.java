package server;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// Per-character persistent settings (e.g. ~setting megaphones)
public final class CharacterSettings {
    private static final Logger log = LoggerFactory.getLogger(CharacterSettings.class);

    public static final int MEGAPHONE_ALL = 0;
    public static final int MEGAPHONE_NO_GACHAPON = 1;
    public static final int MEGAPHONE_NONE = 2;

    private CharacterSettings() {
    }

    public static int getMegaphoneSetting(int charid) {
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT megaphone_setting FROM character_settings WHERE charid = ?")) {
            ps.setInt(1, charid);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt("megaphone_setting") : MEGAPHONE_ALL;
            }
        } catch (SQLException e) {
            log.error("Failed to load megaphone setting for character {}", charid, e);
            return MEGAPHONE_ALL;
        }
    }

    public static void setMegaphoneSetting(int charid, int setting) {
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO character_settings (charid, megaphone_setting) VALUES (?, ?) ON DUPLICATE KEY UPDATE megaphone_setting = ?")) {
            ps.setInt(1, charid);
            ps.setInt(2, setting);
            ps.setInt(3, setting);
            ps.executeUpdate();
        } catch (SQLException e) {
            log.error("Failed to save megaphone setting {} for character {}", setting, charid, e);
        }
    }
}
