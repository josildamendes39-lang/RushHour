
package hu.nye.rushhour.model;

public class Player {

    private final String name;
    private final String vehicleId;
    private int wins;

    public Player(String name, String vehicleId) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Player name cannot be empty."
            );
        }

        if (!"A".equals(vehicleId) && !"B".equals(vehicleId)) {
            throw new IllegalArgumentException(
                    "Player must control vehicle A or B."
            );
        }

        this.name = name;
        this.vehicleId = vehicleId;
        this.wins = 0;
    }

    public String getName() {
        return name;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public int getWins() {
        return wins;
    }

    public void addWin() {
        wins++;
    }

    @Override
    public String toString() {
        return "Player{" +
                "name='" + name + '\'' +
                ", vehicleId='" + vehicleId + '\'' +
                ", wins=" + wins +
                '}';
    }
}

