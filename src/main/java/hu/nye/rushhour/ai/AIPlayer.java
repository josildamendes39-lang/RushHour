

package hu.nye.rushhour.ai;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Move;
import hu.nye.rushhour.model.Player;
import hu.nye.rushhour.model.Vehicle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class AIPlayer {

    private final Random random;

    public AIPlayer() {
        this.random = new Random();
    }

    public Move chooseMove(Board board, Player computer) {

        if (board == null || computer == null) {
            throw new IllegalArgumentException(
                    "Board and computer cannot be null."
            );
        }

        if (board.isGameOver()) {
            return null;
        }

        List<Vehicle> vehicles =
                new ArrayList<>(board.getVehicles());
        vehicles.removeIf(vehicle -> vehicle.getId().equals("A"));

        Collections.shuffle(vehicles, random);

        // Try randomly selected vehicles until a valid move is found
        for (Vehicle vehicle : vehicles) {

            List<Move> possibleMoves =
                    getPossibleMoves(board, vehicle);

            if (!possibleMoves.isEmpty()) {
                return possibleMoves.get(
                        random.nextInt(possibleMoves.size())
                );
            }
        }

        return null;
    }

    private List<Move> getPossibleMoves(
            Board board, Vehicle vehicle) {

        List<Move> possibleMoves = new ArrayList<>();

        int currentPosition = vehicle.isHorizontal()
                ? vehicle.getColumn()
                : vehicle.getRow();

        int limit = vehicle.isHorizontal()
                ? board.getColumns()
                : board.getRows();

        for (int position = 0; position < limit; position++) {

            if (position == currentPosition) {
                continue;
            }

            int newRow = vehicle.isHorizontal()
                    ? vehicle.getRow()
                    : position;

            int newColumn = vehicle.isHorizontal()
                    ? position
                    : vehicle.getColumn();

            if (isValidMove(
                    board, vehicle, newRow, newColumn)) {

                possibleMoves.add(
                        new Move(
                                vehicle.getId(),
                                newRow,
                                newColumn
                        )
                );
            }
        }

        return possibleMoves;
    }

    private boolean isValidMove(
            Board originalBoard,
            Vehicle selectedVehicle,
            int newRow,
            int newColumn) {

        Board simulation = new Board(
                originalBoard.getRows(),
                originalBoard.getColumns(),
                originalBoard.getExitARow(),
                originalBoard.getExitBRow()
        );

        try {
            for (Vehicle vehicle : originalBoard.getVehicles()) {

                Vehicle copy = new Vehicle(
                        vehicle.getId(),
                        vehicle.getRow(),
                        vehicle.getColumn(),
                        vehicle.getLength(),
                        vehicle.isHorizontal()
                );

                simulation.addVehicle(copy);
            }

            return simulation.moveVehicle(
                    selectedVehicle.getId(),
                    newRow,
                    newColumn
            );

        } catch (IllegalArgumentException exception) {
            return false;
        }
    }
}
