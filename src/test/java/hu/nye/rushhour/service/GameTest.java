
package hu.nye.rushhour.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import hu.nye.rushhour.ai.AIPlayer;
import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Move;
import hu.nye.rushhour.model.Player;
import hu.nye.rushhour.persistence.PlayerRecord;
import hu.nye.rushhour.persistence.PlayerRepository;
import hu.nye.rushhour.ui.ConsoleUI;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    @Test
    void constructorShouldRejectNullConsoleUI() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Game("Player", null)
        );
    }

    @Test
    void constructorShouldCreateGameSuccessfully() {
        ConsoleUI consoleUI = new ConsoleUI();

        assertDoesNotThrow(
                () -> new Game("Player", consoleUI)
        );
    }

    @Test
    void constructorShouldRejectNullHumanName() {
        ConsoleUI consoleUI = new ConsoleUI();

        assertThrows(
                IllegalArgumentException.class,
                () -> new Game(null, consoleUI)
        );
    }

    @Test
    void constructorShouldRejectEmptyHumanName() {
        ConsoleUI consoleUI = new ConsoleUI();

        assertThrows(
                IllegalArgumentException.class,
                () -> new Game("", consoleUI)
        );
    }

    @Test
    void consoleUIShouldRejectNullInput() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ConsoleUI(null)
        );
    }

    @Test
    void startShouldFinishWhenHumanWins() {
        String input = "B\n4\n4\nC\n3\n3\nA\n2\n10\n";

        ConsoleUI consoleUI = new ConsoleUI(
                new ByteArrayInputStream(
                        input.getBytes(StandardCharsets.UTF_8)
                )
        );

        AIPlayer controlledAI = new AIPlayer() {
            @Override
            public Move chooseMove(Board board, Player computer) {
                return null;
            }
        };

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));

            Game game = new Game("Player", consoleUI, controlledAI);
            game.start();

        } finally {
            System.setOut(originalOut);
        }

        assertTrue(output.toString().contains("Winner: Player"));
    }

    @Test
    void startShouldExecuteComputerMove() {
        String input = "B\n4\n4\nC\n3\n3\nA\n2\n10\n";

        ConsoleUI consoleUI = new ConsoleUI(
                new ByteArrayInputStream(
                        input.getBytes(StandardCharsets.UTF_8)
                )
        );

        AIPlayer controlledAI = new AIPlayer() {
            private boolean firstMove = true;

            @Override
            public Move chooseMove(Board board, Player computer) {
                if (firstMove) {
                    firstMove = false;
                    return new Move("E", 3, 7);
                }
                return null;
            }
        };

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));

            Game game = new Game("Player", consoleUI, controlledAI);
            game.start();

        } finally {
            System.setOut(originalOut);
        }

        assertTrue(output.toString().contains("Computer chooses:"));
    }

    @Test
    void startShouldContinueWhenComputerMoveIsInvalid() {
        String input = "B\n4\n4\nC\n3\n3\nA\n2\n10\n";

        ConsoleUI consoleUI = new ConsoleUI(
                new ByteArrayInputStream(
                        input.getBytes(StandardCharsets.UTF_8)
                )
        );

        AIPlayer controlledAI = new AIPlayer() {
            private boolean firstMove = true;

            @Override
            public Move chooseMove(Board board, Player computer) {
                if (firstMove) {
                    firstMove = false;
                    return new Move("Z", 0, 0);
                }
                return null;
            }
        };

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));

            Game game = new Game("Player", consoleUI, controlledAI);
            game.start();

        } finally {
            System.setOut(originalOut);
        }

        assertTrue(output.toString().contains("Computer chooses:"));
        assertTrue(output.toString().contains("Winner: Player"));
    }

    @Test
    void startShouldFinishWhenComputerTargetIsAlreadyAtExit() {
        String input = "B\n4\n0\n";

        ConsoleUI consoleUI = new ConsoleUI(
                new ByteArrayInputStream(
                        input.getBytes(StandardCharsets.UTF_8)
                )
        );

        AIPlayer controlledAI = new AIPlayer() {
            @Override
            public Move chooseMove(Board board, Player computer) {
                return null;
            }
        };

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));

            Game game = new Game("Player", consoleUI, controlledAI);
            game.start();

        } finally {
            System.setOut(originalOut);
        }

        assertTrue(output.toString().contains("Winner: Computer"));
    }

    @Test
    void startShouldRetryWhenHumanMoveIsInvalid() {
        String input = "A\n2\n11\nB\n4\n4\nC\n3\n3\nA\n2\n10\n";

        ConsoleUI consoleUI = new ConsoleUI(
                new ByteArrayInputStream(
                        input.getBytes(StandardCharsets.UTF_8)
                )
        );

        AIPlayer controlledAI = new AIPlayer() {
            @Override
            public Move chooseMove(Board board, Player computer) {
                return null;
            }
        };

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));

            Game game = new Game("Player", consoleUI, controlledAI);
            game.start();

        } finally {
            System.setOut(originalOut);
        }

        assertTrue(output.toString().contains("Invalid move. Try again."));
        assertTrue(output.toString().contains("Winner: Player"));
    }

    @Test
    void startShouldContinueAfterInvalidMoveAndAnotherValidMove() {
        String input = "A\n2\n11\nB\n4\n1\nC\n3\n3\nA\n2\n10\n";

        ConsoleUI consoleUI = new ConsoleUI(
                new ByteArrayInputStream(
                        input.getBytes(StandardCharsets.UTF_8)
                )
        );

        AIPlayer controlledAI = new AIPlayer() {
            @Override
            public Move chooseMove(Board board, Player computer) {
                return null;
            }
        };

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));

            Game game = new Game("Player", consoleUI, controlledAI);
            game.start();

        } finally {
            System.setOut(originalOut);
        }

        assertTrue(output.toString().contains("Invalid move. Try again."));
        assertTrue(output.toString().contains("Winner: Player"));
    }

    @Test
    void startShouldSaveHumanVictory() {
        InMemoryPlayerRepository repository =
                new InMemoryPlayerRepository();

        Game game = createHumanWinningGame(repository);
        game.start();

        PlayerRecord record = repository.findByName("Player");

        assertNotNull(record);
        assertEquals(1, record.getWins());
    }

    @Test
    void startShouldIncreaseExistingPlayerWins() {
        InMemoryPlayerRepository repository =
                new InMemoryPlayerRepository();

        repository.save(new PlayerRecord("Player", 1));

        Game game = createHumanWinningGame(repository);
        game.start();

        PlayerRecord record = repository.findByName("Player");

        assertNotNull(record);
        assertEquals(2, record.getWins());
    }

    @Test
    void startShouldNotSaveComputerVictoryAsHumanWin() {
        InMemoryPlayerRepository repository =
                new InMemoryPlayerRepository();

        String input = "B\n4\n0\n";

        ConsoleUI consoleUI = new ConsoleUI(
                new ByteArrayInputStream(
                        input.getBytes(StandardCharsets.UTF_8)
                )
        );

        AIPlayer controlledAI = new AIPlayer() {
            @Override
            public Move chooseMove(Board board, Player computer) {
                return null;
            }
        };

        Game game = new Game(
                "Player",
                consoleUI,
                controlledAI,
                repository
        );

        game.start();

        assertNull(repository.findByName("Player"));
    }

    private Game createHumanWinningGame(
            PlayerRepository repository) {

        String input = "B\n4\n4\nC\n3\n3\nA\n2\n10\n";

        ConsoleUI consoleUI = new ConsoleUI(
                new ByteArrayInputStream(
                        input.getBytes(StandardCharsets.UTF_8)
                )
        );

        AIPlayer controlledAI = new AIPlayer() {
            @Override
            public Move chooseMove(Board board, Player computer) {
                return null;
            }
        };

        return new Game(
                "Player",
                consoleUI,
                controlledAI,
                repository
        );
    }

    private static class InMemoryPlayerRepository
            implements PlayerRepository {

        private final List<PlayerRecord> players =
                new ArrayList<>();

        @Override
        public void save(PlayerRecord playerRecord) {
            for (int i = 0; i < players.size(); i++) {
                if (players.get(i).getPlayerName()
                        .equalsIgnoreCase(
                                playerRecord.getPlayerName())) {
                    players.set(i, playerRecord);
                    return;
                }
            }

            players.add(playerRecord);
        }

        @Override
        public PlayerRecord findByName(String playerName) {
            return players.stream()
                    .filter(player -> player.getPlayerName()
                            .equalsIgnoreCase(playerName))
                    .findFirst()
                    .orElse(null);
        }

        @Override
        public List<PlayerRecord> findAll() {
            return new ArrayList<>(players);
        }
    }


}
