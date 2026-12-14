
package hu.nye.rushhour.service;

import hu.nye.rushhour.ai.AIPlayer;
import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Move;
import hu.nye.rushhour.model.Player;
import hu.nye.rushhour.persistence.FilePlayerRepository;
import hu.nye.rushhour.persistence.PlayerRecord;
import hu.nye.rushhour.persistence.PlayerRepository;
import hu.nye.rushhour.ui.ConsoleUI;
import hu.nye.rushhour.persistence.BoardLoader;

public class Game {

    private final Board board;
    private final Player human;
    private final Player computer;
    private final GameService gameService;
    private final AIPlayer aiPlayer;
    private final ConsoleUI consoleUI;
    private final PlayerRepository playerRepository;

    public Game(String humanName, ConsoleUI consoleUI) {
        this(humanName, consoleUI, new AIPlayer());
    }

    public Game(
            String humanName,
            ConsoleUI consoleUI,
            AIPlayer aiPlayer) {
        this(
                humanName,
                consoleUI,
                aiPlayer,
                new FilePlayerRepository()
        );
    }

    public Game(
            String humanName,
            ConsoleUI consoleUI,
            AIPlayer aiPlayer,
            PlayerRepository playerRepository) {

        if (consoleUI == null) {
            throw new IllegalArgumentException(
                    "ConsoleUI cannot be null."
            );
        }

        if (aiPlayer == null) {
            throw new IllegalArgumentException(
                    "AIPlayer cannot be null."
            );
        }

        if (playerRepository == null) {
            throw new IllegalArgumentException(
                    "PlayerRepository cannot be null."
            );
        }

        this.consoleUI = consoleUI;
        this.aiPlayer = aiPlayer;
        this.playerRepository = playerRepository;

        this.board = new BoardLoader().load();

        this.human = new Player(humanName, "A");
        this.computer = new Player("Computer", "B");

        this.gameService = new GameService(board);
    }



    public void start() {

        consoleUI.displayMessage("Welcome to Rush Hour NxM!");
        consoleUI.displayMessage("Your target vehicle is A.");
        consoleUI.displayMessage("The computer's target vehicle is B.");

        while (!gameService.hasWinner()) {

            consoleUI.displayBoard(board);

            humanTurn();

            if (gameService.hasWinner()) {
                break;
            }

            computerTurn();
        }

        finishGame();
    }

    private void humanTurn() {

        boolean successful = false;

        while (!successful && !gameService.hasWinner()) {

            try {

                consoleUI.displayMessage("Your turn.");

                Move move = consoleUI.readMove();

                successful = gameService.executeMove(move);

                if (!successful) {
                    consoleUI.displayMessage(
                            "Invalid move. Try again.");
                } else if (board.isVehicleAAtExit()) {
                    gameService.exitVehicle("A");
                }

            } catch (IllegalArgumentException exception) {

                consoleUI.displayMessage(
                        "Invalid input. Please try again.");
            }
        }
    }

    private void computerTurn() {

        if (board.isVehicleBAtExit()) {
            gameService.exitVehicle("B");
            return;
        }

        consoleUI.displayMessage("Computer's turn...");

        Move move = aiPlayer.chooseMove(board, computer);

        if (move == null) {
            consoleUI.displayMessage(
                    "The computer has no available moves.");
            return;
        }

        consoleUI.displayMessage("Computer chooses: " + move);

        boolean successful = gameService.executeMove(move);

        if (successful && board.isVehicleBAtExit()) {
            gameService.exitVehicle("B");
        }
    }

    private void finishGame() {

        Player winner = gameService.getWinner(human, computer);

        if (winner != null) {
            consoleUI.displayWinner(winner.getName());

            if (winner == human) {
                saveHumanVictory();
            }
        }
    }

    private void saveHumanVictory() {

        PlayerRecord record =
                playerRepository.findByName(human.getName());

        if (record == null) {
            record = new PlayerRecord(human.getName(), 1);
        } else {
            record.addWin();
        }

        playerRepository.save(record);

        consoleUI.displayMessage(
                "Your victory has been saved!"
        );
    }
}
