package org.game;

import org.game.players.Player;
import org.game.players.PlayerFactory;

import java.util.Objects;

/**
 * Entry point that initializes game resources, creates players, and runs {@link GameEngine}.
 */
public class RockScissorPaperGame {

    private final GameOutput output;

    public RockScissorPaperGame(GameOutput output) {
        this.output = Objects.requireNonNull(output, "output must not be null");
    }

    public static void main(String[] args) {
        RockScissorPaperGame game = new RockScissorPaperGame(new ConsoleGameOutput());
        game.startGame();
    }

    public void startGame() {
        output.printLine(GameResources.GAME_BANNER);
        output.printLine(GameResources.getGameRules());

        Player humanPlayer = PlayerFactory.createHumanPlayer();
        Player computerPlayer = PlayerFactory.createComputerPlayer();

        GameEngine engine = new GameEngine(humanPlayer, computerPlayer, output);
        engine.playGame();
    }
}