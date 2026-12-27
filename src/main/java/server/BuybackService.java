package server;

import client.Character;
import client.inventory.Equip;
import client.inventory.Item;
import client.inventory.manipulator.InventoryManipulator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// MapleRoyals-style ~buyback: repurchase items sold to NPCs within 3 hours, 5,000,000 mesos each
public final class BuybackService {
    private static final Logger log = LoggerFactory.getLogger(BuybackService.class);

    public static final int BUYBACK_COST = 5_000_000;
    public static final long BUYBACK_WINDOW_MILLIS = 3 * 60 * 60 * 1000L;
    public static final int MAX_ENTRIES = 250;

    private static final int EQUIP_STAT_COUNT = 21;

    private BuybackService() {
    }

    public record BuybackEntry(long id, int itemId, int quantity, String owner, short flag, long expiration,
                               String giftFrom, String equipStats, long soldTime) {
    }

    public static void recordSale(Character chr, Item item) {
        if (chr == null || item == null || item.getItemId() <= 0) {
            return;
        }

        long now = System.currentTimeMillis();
        String equipStats = item instanceof Equip equip ? serializeEquipStats(encodeEquipStats(equip)) : null;

        try (Connection con = DatabaseConnection.getConnection()) {
            try (PreparedStatement ps = con.prepareStatement("DELETE FROM buyback_items WHERE charid = ? AND sold_time < ?")) {
                ps.setInt(1, chr.getId());
                ps.setLong(2, now - BUYBACK_WINDOW_MILLIS);
                ps.executeUpdate();
            }
            try (PreparedStatement ps = con.prepareStatement("INSERT INTO buyback_items (charid, itemid, quantity, owner, flag, expiration, giftfrom, equip_stats, sold_time) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)")) {
                ps.setInt(1, chr.getId());
                ps.setInt(2, item.getItemId());
                ps.setInt(3, item.getQuantity());
                ps.setString(4, item.getOwner() != null ? item.getOwner() : "");
                ps.setInt(5, item.getFlag());
                ps.setLong(6, item.getExpiration());
                ps.setString(7, item.getGiftFrom() != null ? item.getGiftFrom() : "");
                ps.setString(8, equipStats);
                ps.setLong(9, now);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            log.error("Failed to record buyback item for character {}", chr.getId(), e);
        }
    }

    public static List<BuybackEntry> getEntries(Character chr) {
        List<BuybackEntry> entries = new ArrayList<>();
        long now = System.currentTimeMillis();

        try (Connection con = DatabaseConnection.getConnection()) {
            try (PreparedStatement ps = con.prepareStatement("DELETE FROM buyback_items WHERE charid = ? AND sold_time < ?")) {
                ps.setInt(1, chr.getId());
                ps.setLong(2, now - BUYBACK_WINDOW_MILLIS);
                ps.executeUpdate();
            }
            try (PreparedStatement ps = con.prepareStatement("SELECT id, itemid, quantity, owner, flag, expiration, giftfrom, equip_stats, sold_time FROM buyback_items WHERE charid = ? AND sold_time >= ? ORDER BY id DESC LIMIT ?")) {
                ps.setInt(1, chr.getId());
                ps.setLong(2, now - BUYBACK_WINDOW_MILLIS);
                ps.setInt(3, MAX_ENTRIES);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        entries.add(new BuybackEntry(
                                rs.getLong("id"),
                                rs.getInt("itemid"),
                                rs.getInt("quantity"),
                                rs.getString("owner"),
                                (short) rs.getInt("flag"),
                                rs.getLong("expiration"),
                                rs.getString("giftfrom"),
                                rs.getString("equip_stats"),
                                rs.getLong("sold_time")));
                    }
                }
            }
        } catch (SQLException e) {
            log.error("Failed to load buyback items for character {}", chr.getId(), e);
        }
        return entries;
    }

    public static synchronized String buy(Character chr, long id) {
        BuybackEntry entry = getEntry(chr, id);
        if (entry == null || System.currentTimeMillis() - entry.soldTime() > BUYBACK_WINDOW_MILLIS) {
            return "That item is no longer available for buyback.";
        }
        if (chr.getMeso() < BUYBACK_COST) {
            return "You need " + BUYBACK_COST + " mesos to buy back this item.";
        }

        Item item = restoreItem(entry);
        if (item == null) {
            return "That item could not be restored.";
        }

        var client = chr.getClient();
        if (client == null || !InventoryManipulator.checkSpace(client, item.getItemId(), item.getQuantity(), item.getOwner())) {
            return "Please make sure you have enough inventory space.";
        }

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM buyback_items WHERE id = ? AND charid = ?")) {
            ps.setLong(1, id);
            ps.setInt(2, chr.getId());
            if (ps.executeUpdate() != 1) {
                return "That item is no longer available for buyback.";
            }
        } catch (SQLException e) {
            log.error("Failed to remove buyback item {} for character {}", id, chr.getId(), e);
            return "Could not process buyback right now.";
        }

        chr.gainMeso(-BUYBACK_COST, true, true, false);
        InventoryManipulator.addFromDrop(client, item, true);
        return "You bought back " + ItemInformationProvider.getInstance().getName(item.getItemId()) + " for " + BUYBACK_COST + " mesos.";
    }

    private static BuybackEntry getEntry(Character chr, long id) {
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT id, itemid, quantity, owner, flag, expiration, giftfrom, equip_stats, sold_time FROM buyback_items WHERE id = ? AND charid = ?")) {
            ps.setLong(1, id);
            ps.setInt(2, chr.getId());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new BuybackEntry(
                            rs.getLong("id"),
                            rs.getInt("itemid"),
                            rs.getInt("quantity"),
                            rs.getString("owner"),
                            (short) rs.getInt("flag"),
                            rs.getLong("expiration"),
                            rs.getString("giftfrom"),
                            rs.getString("equip_stats"),
                            rs.getLong("sold_time"));
                }
            }
        } catch (SQLException e) {
            log.error("Failed to load buyback item {} for character {}", id, chr.getId(), e);
        }
        return null;
    }

    private static Item restoreItem(BuybackEntry entry) {
        Item item;
        if (entry.equipStats() != null) {
            int[] stats = parseEquipStats(entry.equipStats());
            if (stats == null) {
                return null;
            }
            Equip equip = new Equip(entry.itemId(), (short) 0, 0);
            equip.setUpgradeSlots((byte) stats[0]);
            equip.setLevel((byte) stats[1]);
            equip.setStr((short) stats[2]);
            equip.setDex((short) stats[3]);
            equip.setInt((short) stats[4]);
            equip.setLuk((short) stats[5]);
            equip.setHp((short) stats[6]);
            equip.setMp((short) stats[7]);
            equip.setWatk((short) stats[8]);
            equip.setMatk((short) stats[9]);
            equip.setWdef((short) stats[10]);
            equip.setMdef((short) stats[11]);
            equip.setAcc((short) stats[12]);
            equip.setAvoid((short) stats[13]);
            equip.setHands((short) stats[14]);
            equip.setSpeed((short) stats[15]);
            equip.setJump((short) stats[16]);
            equip.setVicious(stats[17]);
            equip.setItemLevel((byte) stats[18]);
            equip.setItemExp(stats[19]);
            equip.setRingId(stats[20]);
            item = equip;
        } else {
            item = new Item(entry.itemId(), (short) 0, (short) entry.quantity());
        }

        item.setOwner(entry.owner());
        item.setFlag(entry.flag());
        item.setExpiration(entry.expiration());
        item.setGiftFrom(entry.giftFrom());
        return item;
    }

    static int[] encodeEquipStats(Equip equip) {
        return new int[]{
                equip.getUpgradeSlots(), equip.getLevel(), equip.getStr(), equip.getDex(), equip.getInt(),
                equip.getLuk(), equip.getHp(), equip.getMp(), equip.getWatk(), equip.getMatk(), equip.getWdef(),
                equip.getMdef(), equip.getAcc(), equip.getAvoid(), equip.getHands(), equip.getSpeed(), equip.getJump(),
                equip.getVicious(), equip.getItemLevel(), equip.getItemExp(), equip.getRingId()
        };
    }

    static String serializeEquipStats(int[] stats) {
        if (stats == null || stats.length != EQUIP_STAT_COUNT) {
            throw new IllegalArgumentException("Expected " + EQUIP_STAT_COUNT + " equip stats");
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < stats.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(stats[i]);
        }
        return sb.toString();
    }

    static int[] parseEquipStats(String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        String[] parts = value.split(",");
        if (parts.length != EQUIP_STAT_COUNT) {
            return null;
        }
        int[] stats = new int[EQUIP_STAT_COUNT];
        try {
            for (int i = 0; i < parts.length; i++) {
                stats[i] = Integer.parseInt(parts[i]);
            }
        } catch (NumberFormatException e) {
            return null;
        }
        return stats;
    }
}
