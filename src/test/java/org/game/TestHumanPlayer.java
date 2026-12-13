package org.game;

import org.game.inputhandlers.InputHandler;
import org.game.players.Participant;
import org.game.players.Player;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TestHumanPlayer {

    @Test
    void selectsConfiguredNumberOfGames() {
        int expectedGames = 1;
        InputHandler inputHandler = new InputHandler() {
            @Override
            public int readNumberOfGame() {
                return expectedGames;
            }

            @Override
            public Duels readDuelOfRound() {
                return null;
            }
        };

        Player humanPlayer = new Participant(inputHandler);
        int actualGames = humanPlayer.selectNumberOfGames();

        assertEquals(expectedGames, actualGames, "Human player did not select number of game correctly!");
    }

    @Test
    void evaluatesValidAndInvalidDuelSelections() {
        String[] duelSelections = { "Rock", "Paper", "Paper", null, "Scissor", "Random" };
        boolean[] expectedOutcomes = { true, true, true, false, true, false };

        Player humanPlayer = createScriptedHumanPlayer(duelSelections);
        boolean[] actualOutcomes = new boolean[duelSelections.length];

        for (int i = 0; i < duelSelections.length; i++) {
            Duels selection = humanPlayer.selectDuel();
            actualOutcomes[i] = selection != null;
        }

        assertArrayEquals(expectedOutcomes, actualOutcomes, "Human player selection is not evaluated correctly!");
    }

    private static Player createScriptedHumanPlayer(String[] duelSelections) {
        AtomicInteger inputIndex = new AtomicInteger(0);
        InputHandler inputHandler = new InputHandler() {
            @Override
            public int readNumberOfGame() {
                return duelSelections.length;
            }

            @Override
            public Duels readDuelOfRound() {
                int current = inputIndex.getAndIncrement();
                if (current >= duelSelections.length) {
                    throw new IllegalStateException("No more duel selections configured (index " + current + ")");
                }
                return Duels.findDuelByName(duelSelections[current]);
            }
        };

        return new Participant(inputHandler);
    }
}