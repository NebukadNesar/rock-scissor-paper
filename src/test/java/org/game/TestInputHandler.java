package org.game;

import org.game.inputhandlers.InputHandler;
import org.game.inputhandlers.InteractiveInputHandler;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TestInputHandler {

    @Test
    void retriesUntilValidNumberOfGamesIsEntered() {
        int validNumberOfGames = 5;
        String[] userInputs = {
                "-1",
                "t e s t",
                "ROCK",
                "SCISSOR",
                "PAper",
                "0",
                String.valueOf(validNumberOfGames)
        };

        InputHandler inputHandler = createInputHandlerWithScriptedLines(userInputs);
        int selectedNumberOfGames = inputHandler.readNumberOfGame();

        assertEquals(
                validNumberOfGames,
                selectedNumberOfGames,
                "Console input reader cannot handle user inputs correctly!"
        );
    }

    @Test
    void evaluatesDuelSelectionsAcrossValidAndInvalidInputs() {
        String[] userInputs = { "", "t e s t", "ROCK", "SCISSOR", "PAper", "0", null };
        boolean[] expectedOutcomes = { false, false, true, true, true, false, false };

        InputHandler inputHandler = createInputHandlerWithScriptedLines(userInputs);
        boolean[] actualOutcomes = new boolean[userInputs.length];

        for (int i = 0; i < userInputs.length; i++) {
            Duels duelOfRound = inputHandler.readDuelOfRound();
            actualOutcomes[i] = duelOfRound != null;
        }

        assertArrayEquals(
                expectedOutcomes,
                actualOutcomes,
                "Console input reader cannot handle user inputs correctly!"
        );
    }

    private static InputHandler createInputHandlerWithScriptedLines(String[] lines) {
        AtomicInteger index = new AtomicInteger(0);
        BufferedReader reader = new BufferedReader(new StringReader("")) {
            @Override
            public String readLine() {
                int current = index.getAndIncrement();
                if (current >= lines.length) {
                    throw new IllegalStateException("No more scripted lines available (index " + current + ")");
                }
                return lines[current];
            }
        };

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        GameOutput silentOutput = new ConsoleGameOutput() {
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

        return new InteractiveInputHandler(reader, silentOutput);
    }
}