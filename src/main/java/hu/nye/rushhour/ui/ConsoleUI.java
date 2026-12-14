
package hu.nye.rushhour.ui;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Move;

import java.util.Scanner;

public class ConsoleUI {

    private final Scanner scanner;
    public ConsoleUI() {
        this(System.in);
    }

    public ConsoleUI(java.io.InputStream input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null.");
        }

        this.scanner = new Scanner(input);
    }

    public void displayWelcome() {
        System.out.println("================================");
        System.out.println("          RUSH HOUR");
        System.out.println("================================");
        System.out.println("Welcome to Rush Hour!");
    }

    public String readPlayerName() {

        while (true) {
            System.out.print("Enter your name: ");

            String name = scanner.nextLine().trim();

            if (!name.isEmpty()) {
                return name;
            }

            displayMessage("Name cannot be empty.");
        }
    }

    public void displayBoard(Board board) {
        System.out.println("\n--------- GAME BOARD ---------");
        board.display();
        System.out.println("------------------------------");
    }

    public String readVehicleId() {
        System.out.print("Enter vehicle ID: ");
        return scanner.nextLine().trim();
    }

    public int readInteger(String message) {

        while (true) {
            System.out.print(message);

            try {
                int value = Integer.parseInt(
                        scanner.nextLine().trim()
                );

                if (value >= 0) {
                    return value;
                }

                displayMessage("Enter a non-negative number.");

            } catch (NumberFormatException exception) {
                displayMessage("Invalid number. Try again.");
            }
        }
    }

    public Move readMove() {

        System.out.println("\nEnter your move:");

        String vehicleId = readVehicleId();
        int newRow = readInteger("New row: ");
        int newColumn = readInteger("New column: ");

        return new Move(vehicleId, newRow, newColumn);
    }

    public boolean askToExit() {

        System.out.print(
                "Do you want to exit your vehicle? (yes/no): "
        );

        return scanner.nextLine().trim()
                .equalsIgnoreCase("yes");
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void displayWinner(String winnerName) {
        System.out.println("\n================================");
        System.out.println("             GAME OVER");
        System.out.println("Winner: " + winnerName);
        System.out.println("================================");
    }
}
