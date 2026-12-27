package net.server.extension;

import dev.maple.extension.api.HostMonsterDrops;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public final class CosmicHostMonsterDrops implements HostMonsterDrops {

    private static final Logger log = LoggerFactory.getLogger(CosmicHostMonsterDrops.class);
    private static final int MAX_LIMIT = 64;

    @Override
    public List<DropSource> findSources(int itemId, int limit) {
        if (itemId <= 0 || limit <= 0) {
            return List.of();
        }
        int bounded = Math.min(limit, MAX_LIMIT);
        List<DropSource> result = new ArrayList<>();
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT dropperid, chance FROM drop_data "
                             + "WHERE itemid = ? AND chance > 0 "
                             + "ORDER BY chance DESC, dropperid ASC LIMIT ?")) {
            ps.setInt(1, itemId);
            ps.setInt(2, bounded);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(new DropSource(rs.getInt("dropperid"), rs.getInt("chance")));
                }
            }
        } catch (SQLException e) {
            log.error("Error retrieving drop sources for item {}", itemId, e);
            return List.of();
        }
        return result;
    }
}
