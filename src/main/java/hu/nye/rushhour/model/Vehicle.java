
package hu.nye.rushhour.model;

public class Vehicle {

    private final String id;
    private int row;
    private int column;
    private final int length;
    private final boolean horizontal;

    public Vehicle(String id, int row, int column,
                   int length, boolean horizontal) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Invalid vehicle ID.");
        }

        if (row < 0 || column < 0) {
            throw new IllegalArgumentException("Invalid position.");
        }

        if (length != 2 && length != 3) {
            throw new IllegalArgumentException("Length must be 2 or 3.");
        }

        this.id = id;
        this.row = row;
        this.column = column;
        this.length = length;
        this.horizontal = horizontal;
    }

    public String getId() {
        return id;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public int getLength() {
        return length;
    }

    public boolean isHorizontal() {
        return horizontal;
    }

    void moveTo(int newRow, int newColumn) {

        if (horizontal && newRow != row) {
            throw new IllegalArgumentException(
                    "Horizontal vehicle cannot change rows."
            );
        }

        if (!horizontal && newColumn != column) {
            throw new IllegalArgumentException(
                    "Vertical vehicle cannot change columns."
            );
        }

        if (newRow < 0 || newColumn < 0) {
            throw new IllegalArgumentException(
                    "Invalid vehicle position."
            );
        }

        this.row = newRow;
        this.column = newColumn;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "id='" + id + '\'' +
                ", row=" + row +
                ", column=" + column +
                ", length=" + length +
                ", horizontal=" + horizontal +
                '}';
    }
}
