
package hu.nye.rushhour;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Vehicle;
import hu.nye.rushhour.model.Move;
import hu.nye.rushhour.service.GameService;

public class TestGame {

    public static void main(String[] args) {

        Board board = new Board(6, 12);

        Vehicle carA = new Vehicle("A", 2, 0, 2, true);
        Vehicle carB = new Vehicle("B", 0, 3, 2, false);

        board.addVehicle(carA);
        board.addVehicle(carB);

        GameService gameService = new GameService(board);

        System.out.println("Initial board:");
        gameService.displayBoard();

        System.out.println("\nMoving vehicle A:");

        Move move = new Move("A", 2, 2);

        gameService.executeMove(move);

        System.out.println("\nUpdated board:");
        gameService.displayBoard();
    }
}
