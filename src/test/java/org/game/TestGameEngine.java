package org.game;

import org.game.players.Player;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static org.game.GameResources.PLAYER1;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests {@link GameEngine} workflow with scripted duels for two players.
 */
class TestGameEngine {

    @Test
    void evaluatesFiveRoundGameAndDeclaresExpectedWinner() {
        int numberOfGames = 5;
        List<Duels> player1Duels = List.of(
                Duels.ROCK,
                Duels.SCISSOR,
                Duels.PAPER,
                Duels.ROCK,
                Duels.ROCK
        );
        List<Duels> player2Duels = List.of(
                Duels.SCISSOR,
                Duels.SCISSOR,
                Duels.ROCK,
                Duels.PAPER,
                Duels.SCISSOR
        );

        Player player1 = scriptedPlayer(numberOfGames, player1Duels);
        Player player2 = scriptedPlayer(numberOfGames, player2Duels);

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        GameOutput testOutput = new ConsoleGameOutput() {
            private final PrintStream out = new PrintStream(buffer);

            @Override
            public void printLine(String message) {
                out.println(message);
            }

            @Override
            public void printPrompt(String message) {
                out.print(message);
            }
        };

        GameEngine gameEngine = new GameEngine(player1, player2, testOutput);
        String actualWinner = gameEngine.playGame();

        assertEquals(PLAYER1, actualWinner, "Winner is not correctly evaluated!");
    }

    private static Player scriptedPlayer(int numberOfGames, List<Duels> duels) {
        AtomicInteger index = new AtomicInteger(0);
        return new Player() {
            @Override
            public int selectNumberOfGames() {
                return numberOfGames;
            }

            @Override
            public Duels selectDuel() {
                int current = index.getAndIncrement();
                if (current >= duels.size()) {
                    throw new IllegalStateException("No more scripted duels configured (requested index " + current + ")");
                }
                return duels.get(current);
            }
        };
    }
}