
package hu.nye.rushhour.persistence;

public class PlayerRecord {

    private final String playerName;
    private int wins;

    public PlayerRecord(String playerName, int wins) {
        if (playerName == null || playerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be empty.");
        }

        if (wins < 0) {
            throw new IllegalArgumentException("Wins cannot be negative.");
        }

        this.playerName = playerName;
        this.wins = wins;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getWins() {
        return wins;
    }

    public void addWin() {
        wins++;
    }
}
