
package hu.nye.rushhour.persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MySQLPlayerRepository implements PlayerRepository {

    private static final String URL =
            "jdbc:mysql://localhost:3306/rushhou_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private final ConnectionProvider connectionProvider;

    public MySQLPlayerRepository() {
        this(() -> DriverManager.getConnection(URL, USER, PASSWORD));
    }

    public MySQLPlayerRepository(ConnectionProvider connectionProvider) {
        if (connectionProvider == null) {
            throw new IllegalArgumentException(
                    "Connection provider cannot be null.");
        }
        this.connectionProvider = connectionProvider;
    }

    @Override
    public void save(PlayerRecord playerRecord) {
        if (playerRecord == null) {
            throw new IllegalArgumentException(
                    "Player record cannot be null.");
        }

        String selectSql =
                "SELECT id FROM players WHERE player_name = ?";
        String insertSql =
                "INSERT INTO players (player_name, wins) VALUES (?, ?)";
        String updateSql =
                "UPDATE players SET wins = ? WHERE player_name = ?";

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement select =
                     connection.prepareStatement(selectSql)) {

            select.setString(1, playerRecord.getPlayerName());

            try (ResultSet result = select.executeQuery()) {
                if (result.next()) {
                    try (PreparedStatement update =
                                 connection.prepareStatement(updateSql)) {
                        update.setInt(1, playerRecord.getWins());
                        update.setString(2, playerRecord.getPlayerName());
                        update.executeUpdate();
                    }
                } else {
                    try (PreparedStatement insert =
                                 connection.prepareStatement(insertSql)) {
                        insert.setString(1, playerRecord.getPlayerName());
                        insert.setInt(2, playerRecord.getWins());
                        insert.executeUpdate();
                    }
                }
            }
        } catch (SQLException exception) {
            throw new IllegalStateException(
                    "Could not save player.", exception);
        }
    }

    @Override
    public PlayerRecord findByName(String playerName) {
        if (playerName == null || playerName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Player name cannot be empty.");
        }

        String sql =
                "SELECT player_name, wins FROM players WHERE player_name = ?";

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, playerName);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return new PlayerRecord(
                            result.getString("player_name"),
                            result.getInt("wins")
                    );
                }
                return null;
            }
        } catch (SQLException exception) {
            throw new IllegalStateException(
                    "Could not find player.", exception);
        }
    }

    @Override
    public List<PlayerRecord> findAll() {
        String sql =
                "SELECT player_name, wins FROM players ORDER BY wins DESC";

        List<PlayerRecord> players = new ArrayList<>();

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                players.add(new PlayerRecord(
                        result.getString("player_name"),
                        result.getInt("wins")
                ));
            }

            return players;
        } catch (SQLException exception) {
            throw new IllegalStateException(
                    "Could not retrieve players.", exception);
        }
    }
}
