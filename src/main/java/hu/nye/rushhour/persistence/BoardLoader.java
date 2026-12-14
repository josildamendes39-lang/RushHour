
package hu.nye.rushhour.persistence;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Vehicle;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class BoardLoader {

    public Board load() {
        InputStream input = getClass()
                .getResourceAsStream("/board.txt");

        if (input == null) {
            throw new IllegalStateException(
                    "Board file not found."
            );
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        input, StandardCharsets.UTF_8))) {

            String[] dimensions = reader.readLine()
                    .trim().split("\\s+");

            int rows = Integer.parseInt(dimensions[0]);
            int columns = Integer.parseInt(dimensions[1]);
            int exitRowA = Integer.parseInt(dimensions[2]);
            int exitRowB = Integer.parseInt(dimensions[3]);

            Board board = new Board(
                    rows, columns, exitRowA, exitRowB
            );

            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.trim().split("\\s+");

                String id = data[0];
                int row = Integer.parseInt(data[1]);
                int column = Integer.parseInt(data[2]);
                int length = Integer.parseInt(data[3]);
                boolean horizontal = data[4].equals("H");

                board.addVehicle(new Vehicle(
                        id, row, column, length, horizontal
                ));
            }

            return board;

        } catch (IOException | RuntimeException exception) {
            throw new IllegalStateException(
                    "Could not load board.", exception
            );
        }
    }
}
