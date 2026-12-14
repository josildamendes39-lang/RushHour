
package hu.nye.rushhour.service;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Move;
import hu.nye.rushhour.model.Player;
import hu.nye.rushhour.model.Vehicle;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameServiceTest {

    @Test
    void constructorShouldRejectNullBoard() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new GameService(null)
        );
    }

    @Test
    void executeMoveShouldRejectNullMove() {

        Board board = new Board(6, 12, 2, 4);
        GameService service = new GameService(board);

        assertFalse(service.executeMove(null));
    }

    @Test
    void executeMoveShouldMoveVehicleWhenMoveIsValid() {

        Board board = new Board(6, 12, 2, 4);
        board.addVehicle(new Vehicle("A", 2, 0, 2, true));

        GameService service = new GameService(board);

        Move move = new Move("A", 2, 1);

        assertTrue(service.executeMove(move));
        assertEquals(1, board.getVehicleById("A").getColumn());
    }

    @Test
    void executeMoveShouldRejectInvalidMove() {

        Board board = new Board(6, 12, 2, 4);
        board.addVehicle(new Vehicle("A", 2, 0, 2, true));

        GameService service = new GameService(board);

        Move move = new Move("A", 2, 11);

        assertFalse(service.executeMove(move));
    }

    @Test
    void exitVehicleShouldDeclareWinner() {

        Board board = new Board(6, 12, 2, 4);
        board.addVehicle(new Vehicle("A", 2, 10, 2, true));

        GameService service = new GameService(board);

        assertTrue(service.exitVehicle("A"));
        assertTrue(service.hasWinner());
    }

    @Test
    void getWinnerShouldReturnHumanPlayer() {

        Board board = new Board(6, 12, 2, 4);
        board.addVehicle(new Vehicle("A", 2, 10, 2, true));

        GameService service = new GameService(board);

        service.exitVehicle("A");

        Player human = new Player("Maria", "A");
        Player computer = new Player("Computer", "B");

        Player winner = service.getWinner(human, computer);

        assertEquals(human, winner);
        assertEquals(1, human.getWins());
    }

    @Test
    void getWinnerShouldReturnNullWhenThereIsNoWinner() {

        Board board = new Board(6, 12, 2, 4);
        GameService service = new GameService(board);

        Player human = new Player("Maria", "A");
        Player computer = new Player("Computer", "B");

        assertNull(service.getWinner(human, computer));
    }

    @Test
    void getBoardShouldReturnCurrentBoard() {

        Board board = new Board(6, 12, 2, 4);
        GameService service = new GameService(board);

        assertSame(board, service.getBoard());
    }


    @Test
    void getWinnerShouldCountOnlyOneWinWhenCalledMultipleTimes() {

        Board board = new Board(6, 12, 2, 4);
        board.addVehicle(new Vehicle("A", 2, 10, 2, true));

        GameService service = new GameService(board);

        service.exitVehicle("A");

        Player human = new Player("Maria", "A");
        Player computer = new Player("Computer", "B");

        service.getWinner(human, computer);
        service.getWinner(human, computer);
        service.getWinner(human, computer);

        assertEquals(1, human.getWins());
    }

}
