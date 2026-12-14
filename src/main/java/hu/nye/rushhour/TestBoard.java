
package hu.nye.rushhour;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Vehicle;

public class TestBoard {

    public static void main(String[] args) {

        Board board = new Board(6, 12, 2, 4);

        Vehicle carA = new Vehicle("A", 2, 10, 2, true);
        Vehicle carB = new Vehicle("B", 4, 0, 2, true);

        board.addVehicle(carA);
        board.addVehicle(carB);

        System.out.println("Initial board:");
        board.display();

        System.out.println("\nChecking exits:");

        System.out.println(
                "A at exit: " + board.isVehicleAAtExit()
        );

        System.out.println(
                "B at exit: " + board.isVehicleBAtExit()
        );

        System.out.println("\nHuman exits:");

        boolean humanWon = board.exitVehicle("A");

        System.out.println("A exited: " + humanWon);
        System.out.println("Winner: " + board.getWinnerId());

        System.out.println("\nFinal board:");
        board.display();
    }

}
