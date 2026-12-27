package net.server.extension;

import client.BotClient;
import client.Character;
import client.Client;
import client.DefaultDates;
import client.creator.CharacterFactoryRecipe;
import client.creator.novice.BeginnerCreator;
import config.YamlConfig;
import dev.maple.extension.api.HostCharacterMetadataCallback;
import dev.maple.extension.api.HostCharacterProvisionMetadata;
import dev.maple.extension.api.HostCharacterProvisionRequest;
import dev.maple.extension.api.HostCharacterProvisionResult;
import dev.maple.extension.api.HostCharacterProvisioner;
import net.server.Server;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.BCrypt;
import tools.DatabaseConnection;
import tools.HexTool;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Objects;

/**
 * Atomic native account + beginner character provisioning. The metadata
 * callback runs in the same transaction before commit.
 */
public final class CosmicHostCharacterProvisioner implements HostCharacterProvisioner {

    private static final Logger log = LoggerFactory.getLogger(CosmicHostCharacterProvisioner.class);

    @Override
    public HostCharacterProvisionResult provision(
            HostCharacterProvisionRequest request,
            HostCharacterMetadataCallback metadataCallback
    ) throws Exception {
        Objects.requireNonNull(request, "request");
        Objects.requireNonNull(metadataCallback, "metadataCallback");

        String encodedPassword = encodePassword(request.credential());
        Character provisioned;
        HostCharacterProvisionResult result;

        try (Connection con = DatabaseConnection.getConnection()) {
            con.setAutoCommit(false);
            con.setTransactionIsolation(Connection.TRANSACTION_READ_UNCOMMITTED);
            try {
                ensureAvailable(con, "accounts", "name", request.accountName());
                ensureAvailable(con, "characters", "name", request.characterName());

                int accountId = insertAccount(con, request.accountName(), encodedPassword);

                Client mockClient = new BotClient(request.worldId(), 0);
                mockClient.setAccID(accountId);
                mockClient.setAccountName(request.accountName());
                mockClient.setWorld(request.worldId());

                Character character = BeginnerCreator.prepareProvisionedCharacter(mockClient, request.characterName());
                if (character == null) {
                    throw new IllegalArgumentException("host rejected default beginner character");
                }

                CharacterFactoryRecipe recipe = BeginnerCreator.createDefaultRecipe();
                if (!character.insertNewChar(recipe, con)) {
                    throw new IllegalStateException("native character insertion failed");
                }

                HostCharacterProvisionMetadata metadata = new HostCharacterProvisionMetadata(
                        character.getId(),
                        accountId,
                        request.accountName(),
                        request.characterName(),
                        request.worldId());
                metadataCallback.persist(con, metadata);
                con.commit();

                provisioned = character;
                result = new HostCharacterProvisionResult(
                        character.getId(), accountId, request.characterName());
            } catch (Exception e) {
                con.rollback();
                throw e;
            } finally {
                con.setTransactionIsolation(Connection.TRANSACTION_REPEATABLE_READ);
                con.setAutoCommit(true);
            }
        }

        publishPostCommit(provisioned);
        return result;
    }

    private static void publishPostCommit(Character character) {
        try {
            Server.getInstance().createCharacterEntry(character);
        } catch (RuntimeException failure) {
            log.warn("Provisioned character {} ({}) committed, but login cache publication failed",
                    character.getName(), character.getId(), failure);
        }
    }

    private static int insertAccount(Connection con, String accountName, String encodedPassword)
            throws SQLException {
        String sql = "INSERT INTO accounts (name, password, birthday, tempban) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, accountName);
            ps.setString(2, encodedPassword);
            ps.setDate(3, Date.valueOf(DefaultDates.getBirthday()));
            ps.setTimestamp(4, Timestamp.valueOf(DefaultDates.getTempban()));
            if (ps.executeUpdate() != 1) {
                throw new IllegalStateException("native account insertion failed");
            }
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (!keys.next()) {
                    throw new IllegalStateException("native account id was not generated");
                }
                return keys.getInt(1);
            }
        }
    }

    private static void ensureAvailable(
            Connection con,
            String table,
            String column,
            String value
    ) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(
                "SELECT 1 FROM " + table + " WHERE " + column + " = ?")) {
            ps.setString(1, value);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    throw new IllegalArgumentException(column + " is already in use");
                }
            }
        }
    }

    private static String encodePassword(char[] credential) throws Exception {
        String raw = new String(credential);
        if (YamlConfig.config.server.BCRYPT_MIGRATION) {
            return BCrypt.hashpw(raw, BCrypt.gensalt(12));
        }
        MessageDigest digester = MessageDigest.getInstance("SHA-512");
        digester.update(raw.getBytes(StandardCharsets.UTF_8), 0, raw.length());
        return HexTool.toHexString(digester.digest()).replace(" ", "").toLowerCase();
    }
}
