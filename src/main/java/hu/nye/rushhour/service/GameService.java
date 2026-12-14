
package hu.nye.rushhour.service;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Move;
import hu.nye.rushhour.model.Player;

public class GameService {

    private final Board board;
    private boolean winnerCounted = false;

    public GameService(Board board) {

        if (board == null) {
            throw new IllegalArgumentException(
                    "Board cannot be null."
            );
        }

        this.board = board;
    }

    public boolean executeMove(Move move) {

        if (move == null || board.isGameOver()) {
            return false;
        }

        return board.executeMove(move);
    }

    public boolean exitVehicle(String vehicleId) {

        if (board.isGameOver()) {
            return false;
        }

        return board.exitVehicle(vehicleId);
    }

    public boolean hasWinner() {
        return board.isGameOver();
    }

    public Player getWinner(Player human, Player computer) {

        String winnerId = board.getWinnerId();

        if (winnerId == null || human == null || computer == null) {
            return null;
        }

        Player winner;

        if (human.getVehicleId().equals(winnerId)) {
            winner = human;
        } else if (computer.getVehicleId().equals(winnerId)) {
            winner = computer;
        } else {
            return null;
        }

        if (!winnerCounted) {
            winner.addWin();
            winnerCounted = true;
        }

        return winner;
    }

    public void displayBoard() {
        board.display();
    }

    public Board getBoard() {
        return board;
    }
}
