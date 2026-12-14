
package hu.nye.rushhour.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Board {

    private final int rows;
    private final int columns;

    private final int exitARow;
    private final int exitBRow;

    private final List<Vehicle> vehicles;

    private String winnerId;

    public Board(int rows, int columns) {
        this(rows, columns, 2, 4);
    }

    public Board(int rows, int columns,
                 int exitARow, int exitBRow) {

        if (rows <= 0 || columns <= 0) {
            throw new IllegalArgumentException(
                    "Invalid board dimensions."
            );
        }

        if (exitARow < 0 || exitARow >= rows
                || exitBRow < 0 || exitBRow >= rows
                || exitARow == exitBRow) {
            throw new IllegalArgumentException(
                    "Invalid exit positions."
            );
        }

        this.rows = rows;
        this.columns = columns;
        this.exitARow = exitARow;
        this.exitBRow = exitBRow;
        this.vehicles = new ArrayList<>();
        this.winnerId = null;
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public int getExitARow() {
        return exitARow;
    }

    public int getExitBRow() {
        return exitBRow;
    }

    public String getWinnerId() {
        return winnerId;
    }

    public boolean isGameOver() {
        return winnerId != null;
    }

    public List<Vehicle> getVehicles() {
        return Collections.unmodifiableList(vehicles);
    }

    public boolean isInsideBoard(int row, int column) {
        return row >= 0 && row < rows
                && column >= 0 && column < columns;
    }

    public Vehicle getVehicleById(String id) {

        for (Vehicle vehicle : vehicles) {
            if (vehicle.getId().equals(id)) {
                return vehicle;
            }
        }

        return null;
    }

    public boolean isCellOccupied(int row, int column) {

        for (Vehicle vehicle : vehicles) {
            if (occupiesCell(vehicle, row, column)) {
                return true;
            }
        }

        return false;
    }

    private boolean occupiesCell(
            Vehicle vehicle, int row, int column) {

        for (int i = 0; i < vehicle.getLength(); i++) {

            int vehicleRow = vehicle.getRow();
            int vehicleColumn = vehicle.getColumn();

            if (vehicle.isHorizontal()) {
                vehicleColumn += i;
            } else {
                vehicleRow += i;
            }

            if (vehicleRow == row && vehicleColumn == column) {
                return true;
            }
        }

        return false;
    }

    public boolean isCellFree(int row, int column) {
        return isInsideBoard(row, column)
                && !isCellOccupied(row, column);
    }

    public boolean isVehicleInsideBoard(Vehicle vehicle) {

        int endRow = vehicle.getRow();
        int endColumn = vehicle.getColumn();

        if (vehicle.isHorizontal()) {
            endColumn += vehicle.getLength() - 1;
        } else {
            endRow += vehicle.getLength() - 1;
        }

        return isInsideBoard(vehicle.getRow(), vehicle.getColumn())
                && isInsideBoard(endRow, endColumn);
    }

    public void addVehicle(Vehicle vehicle) {

        if (vehicle == null) {
            throw new IllegalArgumentException(
                    "Vehicle cannot be null."
            );
        }

        if (getVehicleById(vehicle.getId()) != null) {
            throw new IllegalArgumentException(
                    "Vehicle ID already exists."
            );
        }

        if (!isVehicleInsideBoard(vehicle)) {
            throw new IllegalArgumentException(
                    "Vehicle is outside the board."
            );
        }

        for (int i = 0; i < vehicle.getLength(); i++) {

            int row = vehicle.getRow();
            int column = vehicle.getColumn();

            if (vehicle.isHorizontal()) {
                column += i;
            } else {
                row += i;
            }

            if (isCellOccupied(row, column)) {
                throw new IllegalArgumentException(
                        "Vehicle overlaps another vehicle."
                );
            }
        }

        vehicles.add(vehicle);
    }

    // Validate and execute a normal movement
    public boolean moveVehicle(
            String vehicleId,
            int newRow,
            int newColumn) {

        if (isGameOver()) {
            return false;
        }

        Vehicle vehicle = getVehicleById(vehicleId);

        if (vehicle == null) {
            return false;
        }

        if (newRow < 0 || newColumn < 0) {
            return false;
        }

        int oldRow = vehicle.getRow();
        int oldColumn = vehicle.getColumn();

        if (vehicle.isHorizontal() && newRow != oldRow) {
            return false;
        }

        if (!vehicle.isHorizontal() && newColumn != oldColumn) {
            return false;
        }

        int distance = vehicle.isHorizontal()
                ? newColumn - oldColumn
                : newRow - oldRow;

        if (distance == 0) {
            return false;
        }

        int endRow = newRow;
        int endColumn = newColumn;

        if (vehicle.isHorizontal()) {
            endColumn += vehicle.getLength() - 1;
        } else {
            endRow += vehicle.getLength() - 1;
        }

        if (!isInsideBoard(newRow, newColumn)
                || !isInsideBoard(endRow, endColumn)) {
            return false;
        }

        int step = Integer.signum(distance);

        // Check all newly occupied cells along the path
        for (int position = 1;
             position <= Math.abs(distance);
             position++) {

            int checkRow = oldRow;
            int checkColumn = oldColumn;

            if (vehicle.isHorizontal()) {

                if (step > 0) {
                    checkColumn = oldColumn
                            + vehicle.getLength() - 1 + position;
                } else {
                    checkColumn = oldColumn - position;
                }

            } else {

                if (step > 0) {
                    checkRow = oldRow
                            + vehicle.getLength() - 1 + position;
                } else {
                    checkRow = oldRow - position;
                }
            }

            if (isCellOccupiedByOther(
                    checkRow, checkColumn, vehicle)) {
                return false;
            }
        }

        vehicle.moveTo(newRow, newColumn);

        return true;
    }

    private boolean isCellOccupiedByOther(
            int row, int column, Vehicle ignoredVehicle) {

        for (Vehicle vehicle : vehicles) {

            if (vehicle == ignoredVehicle) {
                continue;
            }

            if (occupiesCell(vehicle, row, column)) {
                return true;
            }
        }

        return false;
    }

    // Check whether a target vehicle is aligned with its exit
    public boolean isVehicleAAtExit() {

        Vehicle vehicle = getVehicleById("A");

        return vehicle != null
                && vehicle.isHorizontal()
                && vehicle.getRow() == exitARow
                && vehicle.getColumn()
                + vehicle.getLength() == columns;
    }

    public boolean isVehicleBAtExit() {

        Vehicle vehicle = getVehicleById("B");

        return vehicle != null
                && vehicle.isHorizontal()
                && vehicle.getRow() == exitBRow
                && vehicle.getColumn() == 0;
    }

    // Remove a target vehicle through its dedicated exit
    public boolean exitVehicle(String vehicleId) {

        if (isGameOver()) {
            return false;
        }

        Vehicle vehicle = getVehicleById(vehicleId);

        if (vehicle == null || !vehicle.isHorizontal()) {
            return false;
        }

        boolean validExit;

        if ("A".equals(vehicleId)) {
            validExit = isVehicleAAtExit();
        } else if ("B".equals(vehicleId)) {
            validExit = isVehicleBAtExit();
        } else {
            return false;
        }

        if (!validExit) {
            return false;
        }

        winnerId = vehicleId;
        vehicles.remove(vehicle);

        return true;
    }

    // Execute a Move object
    public boolean executeMove(Move move) {

        if (move == null) {
            return false;
        }

        return moveVehicle(
                move.getVehicleId(),
                move.getNewRow(),
                move.getNewColumn()
        );
    }

    // Display the board
    public void display() {

        System.out.print("   ");

        for (int column = 0; column < columns; column++) {
            System.out.printf("%2d ", column);
        }

        System.out.println();

        for (int row = 0; row < rows; row++) {

            System.out.printf("%2d ", row);

            for (int column = 0; column < columns; column++) {

                Vehicle found = null;

                for (Vehicle vehicle : vehicles) {
                    if (occupiesCell(vehicle, row, column)) {
                        found = vehicle;
                        break;
                    }
                }

                if (found != null) {
                    System.out.printf("%2s ", found.getId());
                } else {
                    System.out.print(" . ");
                }
            }

            if (row == exitARow) {
                System.out.print(" -> A");
            }

            if (row == exitBRow) {
                System.out.print(" <- B");
            }

            System.out.println();
        }
    }
}
