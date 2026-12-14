
package hu.nye.rushhour.persistence;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Vehicle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BoardLoaderTest {

    @Test
    void loadShouldReadBoardDimensions() {
        BoardLoader loader = new BoardLoader();

        Board board = loader.load();

        assertEquals(6, board.getRows());
        assertEquals(12, board.getColumns());
    }

    @Test
    void loadShouldReadExitPositions() {
        BoardLoader loader = new BoardLoader();

        Board board = loader.load();

        assertEquals(2, board.getExitARow());
        assertEquals(4, board.getExitBRow());
    }

    @Test
    void loadShouldReadAllFiveVehicles() {
        BoardLoader loader = new BoardLoader();

        Board board = loader.load();

        assertEquals(5, board.getVehicles().size());
    }

    @Test
    void loadShouldReadVehicleA() {
        BoardLoader loader = new BoardLoader();

        Board board = loader.load();

        Vehicle vehicle = board.getVehicleById("A");

        assertNotNull(vehicle);
        assertEquals(2, vehicle.getRow());
        assertEquals(0, vehicle.getColumn());
        assertEquals(2, vehicle.getLength());
        assertTrue(vehicle.isHorizontal());
    }

    @Test
    void loadShouldReadVerticalVehicleC() {
        BoardLoader loader = new BoardLoader();

        Board board = loader.load();

        Vehicle vehicle = board.getVehicleById("C");

        assertNotNull(vehicle);
        assertEquals(0, vehicle.getRow());
        assertEquals(3, vehicle.getColumn());
        assertEquals(3, vehicle.getLength());
        assertTrue(!vehicle.isHorizontal());
    }
}
