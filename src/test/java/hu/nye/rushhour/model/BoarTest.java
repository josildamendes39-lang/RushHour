
package hu.nye.rushhour.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
class BoardTest {

    @Test
    void addVehicleShouldPlaceVehicleOnBoard() {

        Board board = new Board(6, 12, 2, 4);
        Vehicle vehicle = new Vehicle("A", 2, 0, 2, true);

        board.addVehicle(vehicle);

        assertNotNull(board.getVehicleById("A"));
        assertTrue(board.isCellOccupied(2, 0));
        assertTrue(board.isCellOccupied(2, 1));
    }

    @Test
    void addVehicleShouldRejectOverlappingVehicles() {

        Board board = new Board(6, 12, 2, 4);

        Vehicle first = new Vehicle("A", 2, 0, 2, true);
        Vehicle second = new Vehicle("C", 2, 1, 2, true);

        board.addVehicle(first);

        assertThrows(
                IllegalArgumentException.class,
                () -> board.addVehicle(second)
        );
    }

    @Test
    void getVehicleByIdShouldReturnNullForUnknownVehicle() {

        Board board = new Board(6, 12, 2, 4);

        assertNull(board.getVehicleById("X"));
    }

    @Test
    void addVehicleShouldRejectDuplicateId() {

        Board board = new Board(6, 12, 2, 4);

        board.addVehicle(new Vehicle("A", 2, 0, 2, true));

        Vehicle duplicate = new Vehicle("A", 4, 0, 2, true);

        assertThrows(
                IllegalArgumentException.class,
                () -> board.addVehicle(duplicate)
        );
    }

    @Test
    void executeMoveShouldMoveVehicleToNewPosition() {

        Board board = new Board(6, 12, 2, 4);

        board.addVehicle(new Vehicle("A", 2, 0, 2, true));

        Move move = new Move("A", 2, 1);

        assertTrue(board.executeMove(move));
        assertEquals(1, board.getVehicleById("A").getColumn());
    }

    @Test
    void executeMoveShouldRejectMoveOutsideBoard() {

        Board board = new Board(6, 12, 2, 4);

        board.addVehicle(new Vehicle("A", 2, 0, 2, true));

        Move move = new Move("A", 2, 11);

        assertFalse(board.executeMove(move));
    }

    @Test
    void exitVehicleShouldRemoveVehicleAAndDeclareWinner() {

        Board board = new Board(6, 12, 2, 4);

        board.addVehicle(new Vehicle("A", 2, 10, 2, true));

        assertTrue(board.exitVehicle("A"));
        assertTrue(board.isGameOver());
        assertEquals("A", board.getWinnerId());
        assertNull(board.getVehicleById("A"));
    }

    @Test
    void exitVehicleShouldRemoveVehicleBAndDeclareWinner() {

        Board board = new Board(6, 12, 2, 4);

        board.addVehicle(new Vehicle("B", 4, 0, 2, true));

        assertTrue(board.exitVehicle("B"));
        assertTrue(board.isGameOver());
        assertEquals("B", board.getWinnerId());
        assertNull(board.getVehicleById("B"));
    }

    @Test
    void simpleConstructorShouldUseDefaultExitRows() {

        Board board = new Board(6, 12);

        assertEquals(6, board.getRows());
        assertEquals(12, board.getColumns());
        assertEquals(2, board.getExitARow());
        assertEquals(4, board.getExitBRow());
    }

    @Test
    void isCellFreeShouldReturnTrueForEmptyCell() {

        Board board = new Board(6, 12, 2, 4);

        assertTrue(board.isCellFree(0, 0));
    }

    @Test
    void isCellFreeShouldReturnFalseForOccupiedCell() {

        Board board = new Board(6, 12, 2, 4);
        board.addVehicle(new Vehicle("A", 2, 0, 2, true));

        assertFalse(board.isCellFree(2, 0));
    }

    @Test
    void isCellFreeShouldReturnFalseOutsideBoard() {

        Board board = new Board(6, 12, 2, 4);

        assertFalse(board.isCellFree(6, 0));
        assertFalse(board.isCellFree(0, 12));
    }

    @Test
    void moveVehicleShouldMoveVerticalVehicleDown() {

        Board board = new Board(6, 12, 2, 4);
        board.addVehicle(new Vehicle("C", 0, 3, 2, false));

        assertTrue(board.moveVehicle("C", 1, 3));
        assertEquals(1, board.getVehicleById("C").getRow());
    }

    @Test
    void moveVehicleShouldMoveVerticalVehicleUp() {

        Board board = new Board(6, 12, 2, 4);
        board.addVehicle(new Vehicle("C", 2, 3, 2, false));

        assertTrue(board.moveVehicle("C", 0, 3));
        assertEquals(0, board.getVehicleById("C").getRow());
    }

    @Test
    void moveVehicleShouldRejectMovementBlockedByAnotherVehicle() {

        Board board = new Board(6, 12, 2, 4);

        board.addVehicle(new Vehicle("A", 2, 0, 2, true));
        board.addVehicle(new Vehicle("C", 2, 3, 2, true));

        assertFalse(board.moveVehicle("A", 2, 2));
        assertEquals(0, board.getVehicleById("A").getColumn());
    }

    @Test
    void moveVehicleShouldRejectMovementInWrongAxis() {

        Board board = new Board(6, 12, 2, 4);
        board.addVehicle(new Vehicle("A", 2, 0, 2, true));

        assertFalse(board.moveVehicle("A", 3, 0));
    }
    @Test
    void displayShouldPrintBoard() {

        Board board = new Board(6, 12, 2, 4);

        board.addVehicle(
                new Vehicle("A", 2, 0, 2, true)
        );

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));

            board.display();

        } finally {
            System.setOut(originalOut);
        }

        assertTrue(output.toString().contains("A"));
    }

    @Test
    void constructorShouldRejectZeroRows() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Board(0, 12, 2, 4)
        );
    }

    @Test
    void constructorShouldRejectZeroColumns() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Board(6, 0, 2, 4)
        );
    }

    @Test
    void constructorShouldRejectNegativeExitARow() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Board(6, 12, -1, 4)
        );
    }

    @Test
    void constructorShouldRejectExitBOutsideBoard() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Board(6, 12, 2, 6)
        );
    }

    @Test
    void constructorShouldRejectSameExitRows() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Board(6, 12, 2, 2)
        );
    }

    @Test
    void moveVehicleShouldRejectUnknownVehicle() {
        Board board = new Board(6, 12, 2, 4);

        assertFalse(board.moveVehicle("X", 2, 1));
    }

    @Test
    void moveVehicleShouldRejectNegativeCoordinates() {
        Board board = new Board(6, 12, 2, 4);
        board.addVehicle(new Vehicle("A", 2, 2, 2, true));

        assertFalse(board.moveVehicle("A", 2, -1));
        assertFalse(board.moveVehicle("A", -1, 2));
    }

    @Test
    void moveVehicleShouldRejectZeroDistance() {
        Board board = new Board(6, 12, 2, 4);
        board.addVehicle(new Vehicle("A", 2, 2, 2, true));

        assertFalse(board.moveVehicle("A", 2, 2));
    }

    @Test
    void moveVehicleShouldRejectVerticalMovementInWrongColumn() {
        Board board = new Board(6, 12, 2, 4);
        board.addVehicle(new Vehicle("C", 0, 3, 2, false));

        assertFalse(board.moveVehicle("C", 1, 4));
    }

    @Test
    void moveVehicleShouldRejectVerticalMovementBlockedByAnotherVehicle() {
        Board board = new Board(6, 12, 2, 4);

        board.addVehicle(new Vehicle("C", 0, 3, 2, false));
        board.addVehicle(new Vehicle("D", 2, 3, 2, true));

        assertFalse(board.moveVehicle("C", 1, 3));
        assertEquals(0, board.getVehicleById("C").getRow());
    }


    @Test
    void moveVehicleShouldRejectHorizontalMovementBlockedWhenMovingLeft() {
        Board board = new Board(6, 12, 2, 4);

        board.addVehicle(new Vehicle("A", 2, 2, 2, true));
        board.addVehicle(new Vehicle("C", 2, 0, 2, true));

        assertFalse(board.moveVehicle("A", 2, 1));
        assertEquals(2, board.getVehicleById("A").getColumn());
    }

    @Test
    void moveVehicleShouldRejectMovementAfterGameOver() {
        Board board = new Board(6, 12, 2, 4);

        board.addVehicle(new Vehicle("A", 2, 10, 2, true));
        board.addVehicle(new Vehicle("C", 2, 1, 2, true));

        assertTrue(board.exitVehicle("A"));

        assertFalse(board.moveVehicle("C", 1, 3));
    }


}
