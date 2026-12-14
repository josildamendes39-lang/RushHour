
package hu.nye.rushhour;

import hu.nye.rushhour.ai.AIPlayer;
import hu.nye.rushhour.persistence.MySQLPlayerRepository;
import hu.nye.rushhour.service.Game;
import hu.nye.rushhour.ui.ConsoleUI;

public class Main {

    public static void main(String[] args) {

        ConsoleUI consoleUI = new ConsoleUI();

        consoleUI.displayWelcome();

        String playerName = consoleUI.readPlayerName();

        Game game = new Game(
                playerName,
                consoleUI,
                new AIPlayer(),
                new MySQLPlayerRepository()
        );

        game.start();
    }
}
