
package hu.nye.rushhour.model;

public class Move {

    private final String vehicleId;
    private final int newRow;
    private final int newColumn;

    public Move(String vehicleId, int newRow, int newColumn) {

        if (vehicleId == null || vehicleId.isBlank()) {
            throw new IllegalArgumentException("Invalid vehicle ID.");
        }

        if (newRow < 0 || newColumn < 0) {
            throw new IllegalArgumentException("Invalid position.");
        }

        this.vehicleId = vehicleId;
        this.newRow = newRow;
        this.newColumn = newColumn;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public int getNewRow() {
        return newRow;
    }

    public int getNewColumn() {
        return newColumn;
    }

    @Override
    public String toString() {
        return "Move{" +
                "vehicleId='" + vehicleId + '\'' +
                ", newRow=" + newRow +
                ", newColumn=" + newColumn +
                '}';
    }
}

