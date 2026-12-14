
package hu.nye.rushhour.persistence;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FilePlayerRepositoryTest {

    @TempDir
    Path tempDir;

    @Test
    void saveShouldCreatePlayerRecord() {
        FilePlayerRepository repository =
                new FilePlayerRepository(tempDir.resolve("players.txt"));

        PlayerRecord player = new PlayerRecord("Josilda", 3);

        repository.save(player);

        PlayerRecord result = repository.findByName("Josilda");

        assertNotNull(result);
        assertEquals("Josilda", result.getPlayerName());
        assertEquals(3, result.getWins());
    }

    @Test
    void findAllShouldReturnAllPlayers() {
        FilePlayerRepository repository =
                new FilePlayerRepository(tempDir.resolve("players.txt"));

        repository.save(new PlayerRecord("Ana", 2));
        repository.save(new PlayerRecord("Maria", 5));

        assertEquals(2, repository.findAll().size());
    }

    @Test
    void saveShouldUpdateExistingPlayer() {
        FilePlayerRepository repository =
                new FilePlayerRepository(tempDir.resolve("players.txt"));

        repository.save(new PlayerRecord("Ana", 2));
        repository.save(new PlayerRecord("Ana", 4));

        assertEquals(1, repository.findAll().size());
        assertEquals(4, repository.findByName("Ana").getWins());
    }

    @Test
    void findByNameShouldReturnNullForUnknownPlayer() {
        FilePlayerRepository repository =
                new FilePlayerRepository(tempDir.resolve("players.txt"));

        assertNull(repository.findByName("Unknown"));
    }

    @Test
    void constructorShouldRejectNullPath() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new FilePlayerRepository(null)
        );
    }

    @Test
    void saveShouldRejectNullPlayer() {
        FilePlayerRepository repository =
                new FilePlayerRepository(tempDir.resolve("players.txt"));

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.save(null)
        );
    }

    @Test
    void findByNameShouldRejectEmptyName() {
        FilePlayerRepository repository =
                new FilePlayerRepository(tempDir.resolve("players.txt"));

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.findByName("")
        );
    }
}
