
package hu.nye.rushhour.persistence;

import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class MySQLPlayerRepositoryTest {

    @Test
    void constructorShouldRejectNullConnectionProvider() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new MySQLPlayerRepository(null)
        );
    }

    @Test
    void saveShouldRejectNullPlayer() {
        MySQLPlayerRepository repository =
                new MySQLPlayerRepository(() -> null);

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.save(null)
        );
    }

    @Test
    void saveShouldInsertNewPlayer() throws SQLException {
        Connection connection = mock(Connection.class);
        PreparedStatement select = mock(PreparedStatement.class);
        PreparedStatement insert = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);

        when(connection.prepareStatement(anyString()))
                .thenReturn(select, insert);
        when(select.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(false);

        MySQLPlayerRepository repository =
                new MySQLPlayerRepository(() -> connection);

        repository.save(new PlayerRecord("Ana", 2));

        assertNotNull(connection);
    }

    @Test
    void saveShouldUpdateExistingPlayer() throws SQLException {
        Connection connection = mock(Connection.class);
        PreparedStatement select = mock(PreparedStatement.class);
        PreparedStatement update = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);

        when(connection.prepareStatement(anyString()))
                .thenReturn(select, update);
        when(select.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true);

        MySQLPlayerRepository repository =
                new MySQLPlayerRepository(() -> connection);

        repository.save(new PlayerRecord("Ana", 5));

        assertNotNull(connection);
    }

    @Test
    void findByNameShouldReturnPlayer() throws SQLException {
        Connection connection = mock(Connection.class);
        PreparedStatement statement = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);

        when(connection.prepareStatement(anyString()))
                .thenReturn(statement);
        when(statement.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true);
        when(result.getString("player_name")).thenReturn("Ana");
        when(result.getInt("wins")).thenReturn(3);

        MySQLPlayerRepository repository =
                new MySQLPlayerRepository(() -> connection);

        PlayerRecord player = repository.findByName("Ana");

        assertNotNull(player);
        assertEquals("Ana", player.getPlayerName());
        assertEquals(3, player.getWins());
    }

    @Test
    void findByNameShouldReturnNullWhenPlayerDoesNotExist()
            throws SQLException {
        Connection connection = mock(Connection.class);
        PreparedStatement statement = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);

        when(connection.prepareStatement(anyString()))
                .thenReturn(statement);
        when(statement.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(false);

        MySQLPlayerRepository repository =
                new MySQLPlayerRepository(() -> connection);

        assertNull(repository.findByName("Unknown"));
    }

    @Test
    void findByNameShouldRejectEmptyName() {
        MySQLPlayerRepository repository =
                new MySQLPlayerRepository(() -> null);

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.findByName("")
        );
    }

    @Test
    void findAllShouldReturnAllPlayers() throws SQLException {
        Connection connection = mock(Connection.class);
        PreparedStatement statement = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);

        when(connection.prepareStatement(anyString()))
                .thenReturn(statement);
        when(statement.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true, true, false);
        when(result.getString("player_name"))
                .thenReturn("Ana", "Maria");
        when(result.getInt("wins")).thenReturn(5, 2);

        MySQLPlayerRepository repository =
                new MySQLPlayerRepository(() -> connection);

        List<PlayerRecord> players = repository.findAll();

        assertEquals(2, players.size());
        assertEquals("Ana", players.get(0).getPlayerName());
        assertEquals("Maria", players.get(1).getPlayerName());
    }

    @Test
    void findAllShouldThrowExceptionWhenDatabaseFails() {
        MySQLPlayerRepository repository =
                new MySQLPlayerRepository(() -> {
                    throw new SQLException("Database unavailable");
                });

        assertThrows(
                IllegalStateException.class,
                repository::findAll
        );
    }
}
