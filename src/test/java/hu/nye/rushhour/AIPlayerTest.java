
package hu.nye.rushhour.ai;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Move;
import hu.nye.rushhour.model.Player;
import hu.nye.rushhour.model.Vehicle;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AIPlayerTest {

    @Test
    void chooseMoveShouldReturnAValidMoveWhenMovesAreAvailable() {

        Board board = new Board(6, 12, 2, 4);

        board.addVehicle(new Vehicle("A", 2, 0, 2, true));
        board.addVehicle(new Vehicle("B", 4, 2, 2, true));

        AIPlayer aiPlayer = new AIPlayer();
        Player computer = new Player("Computer", "B");

        Move move = aiPlayer.chooseMove(board, computer);

        assertNotNull(move);
        assertTrue(board.executeMove(move));
    }

    @Test
    void chooseMoveShouldReturnNullWhenBoardHasNoVehicles() {

        Board board = new Board(6, 12, 2, 4);

        AIPlayer aiPlayer = new AIPlayer();
        Player computer = new Player("Computer", "B");

        Move move = aiPlayer.chooseMove(board, computer);

        assertNull(move);
    }


    @Test
    void chooseMoveShouldRejectNullBoard() {

        AIPlayer aiPlayer = new AIPlayer();
        Player computer = new Player("Computer", "B");

        assertThrows(
                IllegalArgumentException.class,
                () -> aiPlayer.chooseMove(null, computer)
        );
    }

    @Test
    void chooseMoveShouldRejectNullComputer() {

        Board board = new Board(6, 12, 2, 4);
        AIPlayer aiPlayer = new AIPlayer();

        assertThrows(
                IllegalArgumentException.class,
                () -> aiPlayer.chooseMove(board, null)
        );
    }

    @Test
    void chooseMoveShouldReturnNullWhenGameIsOver() {

        Board board = new Board(6, 12, 2, 4);
        board.addVehicle(new Vehicle("A", 2, 10, 2, true));

        board.exitVehicle("A");

        AIPlayer aiPlayer = new AIPlayer();
        Player computer = new Player("Computer", "B");

        assertNull(aiPlayer.chooseMove(board, computer));
    }

    @Test
    void chooseMoveShouldNotChangeOriginalBoard() {

        Board board = new Board(6, 12, 2, 4);

        board.addVehicle(new Vehicle("A", 2, 0, 2, true));
        board.addVehicle(new Vehicle("B", 4, 2, 2, true));

        AIPlayer aiPlayer = new AIPlayer();
        Player computer = new Player("Computer", "B");

        int originalColumnA = board.getVehicleById("A").getColumn();
        int originalColumnB = board.getVehicleById("B").getColumn();

        aiPlayer.chooseMove(board, computer);

        assertEquals(
                originalColumnA,
                board.getVehicleById("A").getColumn()
        );

        assertEquals(
                originalColumnB,
                board.getVehicleById("B").getColumn()
        );
    }

}
