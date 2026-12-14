
package hu.nye.rushhour.persistence;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PlayerRecordTest {

    @Test
    void constructorShouldCreatePlayerRecord() {
        PlayerRecord player = new PlayerRecord("Josilda", 3);

        assertEquals("Josilda", player.getPlayerName());
        assertEquals(3, player.getWins());
    }

    @Test
    void constructorShouldRejectNullName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PlayerRecord(null, 0)
        );
    }

    @Test
    void constructorShouldRejectEmptyName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PlayerRecord(" ", 0)
        );
    }

    @Test
    void constructorShouldRejectNegativeWins() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PlayerRecord("Josilda", -1)
        );
    }

    @Test
    void addWinShouldIncreaseWins() {
        PlayerRecord player = new PlayerRecord("Josilda", 3);

        player.addWin();

        assertEquals(4, player.getWins());
    }
}
