
package hu.nye.rushhour.ui;

import hu.nye.rushhour.model.Move;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleUITest {

    private ConsoleUI createUI(String input) {
        return new ConsoleUI(
                new ByteArrayInputStream(
                        input.getBytes(StandardCharsets.UTF_8)
                )
        );
    }

    @Test
    void readPlayerNameShouldReturnEnteredName() {
        ConsoleUI ui = createUI("Maria\n");

        assertEquals("Maria", ui.readPlayerName());
    }

    @Test
    void readPlayerNameShouldTrimSpaces() {
        ConsoleUI ui = createUI("  Maria  \n");

        assertEquals("Maria", ui.readPlayerName());
    }

    @Test
    void readVehicleIdShouldReturnEnteredId() {
        ConsoleUI ui = createUI("A\n");

        assertEquals("A", ui.readVehicleId());
    }

    @Test
    void readIntegerShouldReturnValidNumber() {
        ConsoleUI ui = createUI("5\n");

        assertEquals(5, ui.readInteger("New row: "));
    }

    @Test
    void readIntegerShouldRejectInvalidInputAndContinue() {
        ConsoleUI ui = createUI("abc\n-2\n4\n");

        assertEquals(4, ui.readInteger("New column: "));
    }

    @Test
    void readMoveShouldReturnCorrectMove() {
        ConsoleUI ui = createUI("A\n2\n5\n");

        Move move = ui.readMove();

        assertEquals("A", move.getVehicleId());
        assertEquals(2, move.getNewRow());
        assertEquals(5, move.getNewColumn());
    }

    @Test
    void askToExitShouldReturnTrueForYes() {
        ConsoleUI ui = createUI("yes\n");

        assertTrue(ui.askToExit());
    }

    @Test
    void askToExitShouldReturnFalseForNo() {
        ConsoleUI ui = createUI("no\n");

        assertFalse(ui.askToExit());
    }
}
