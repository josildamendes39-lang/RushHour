
package hu.nye.rushhour.persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

public class FilePlayerRepository implements PlayerRepository {

    private final Path filePath;

    public FilePlayerRepository() {
        this(Path.of("data", "players.txt"));
    }

    public FilePlayerRepository(Path filePath) {
        if (filePath == null) {
            throw new IllegalArgumentException("File path cannot be null.");
        }
        this.filePath = filePath;
    }

    @Override
    public void save(PlayerRecord playerRecord) {
        if (playerRecord == null) {
            throw new IllegalArgumentException("Player record cannot be null.");
        }

        List<PlayerRecord> players = new ArrayList<>(findAll());
        boolean updated = false;

        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getPlayerName()
                    .equalsIgnoreCase(playerRecord.getPlayerName())) {
                players.set(i, playerRecord);
                updated = true;
                break;
            }
        }

        if (!updated) {
            players.add(playerRecord);
        }

        writePlayers(players);
    }

    @Override
    public PlayerRecord findByName(String playerName) {
        if (playerName == null || playerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be empty.");
        }

        return findAll().stream()
                .filter(player -> player.getPlayerName()
                        .equalsIgnoreCase(playerName))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<PlayerRecord> findAll() {
        if (!Files.exists(filePath)) {
            return new ArrayList<>();
        }

        try {
            List<PlayerRecord> players = new ArrayList<>();

            for (String line : Files.readAllLines(
                    filePath, StandardCharsets.UTF_8)) {
                String[] parts = line.split("\t");

                String name = new String(
                        Base64.getDecoder().decode(parts[0]),
                        StandardCharsets.UTF_8
                );

                int wins = Integer.parseInt(parts[1]);
                players.add(new PlayerRecord(name, wins));
            }

            return players;
        } catch (IOException | RuntimeException exception) {
            throw new IllegalStateException(
                    "Could not read player records.", exception);
        }
    }

    private void writePlayers(List<PlayerRecord> players) {
        try {
            Path parent = filePath.getParent();

            if (parent != null) {
                Files.createDirectories(parent);
            }

            List<String> lines = new ArrayList<>();

            for (PlayerRecord player : players) {
                String encodedName = Base64.getEncoder().encodeToString(
                        player.getPlayerName().getBytes(StandardCharsets.UTF_8)
                );

                lines.add(encodedName + "\t" + player.getWins());
            }

            Files.write(filePath, lines, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Could not save player records.", exception);
        }
    }
}
