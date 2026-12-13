package org.game.inputhandlers;

import org.game.Duels;
import org.game.GameOutput;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Objects;

import static org.game.GameResources.MAX_GAME_COUNT;
import static org.game.GameResources.MIN_GAME_COUNT;

/**
 * Reads user input interactively from a {@link BufferedReader} and writes prompts/messages via {@link GameOutput}.
 */
public class InteractiveInputHandler implements InputHandler {

    private final BufferedReader userInputReader;
    private final GameOutput output;

    public InteractiveInputHandler(BufferedReader userInputReader, GameOutput output) {
        this.userInputReader = Objects.requireNonNull(userInputReader, "userInputReader must not be null");
        this.output = Objects.requireNonNull(output, "output must not be null");
    }

    @Override
    public int readNumberOfGame() {
        try {
            while (true) {
                output.printPrompt("Please enter the number of game you want to play:");
                String input = userInputReader.readLine();
                if (input == null) {
                    output.printLine("No input received. Default selected minimum number of games=" + MIN_GAME_COUNT);
                    return MIN_GAME_COUNT;
                }
                int numberOfGames = parseInputToNumber(input);
                if (numberOfGames < MIN_GAME_COUNT || numberOfGames > MAX_GAME_COUNT) {
                    output.printLine(String.format(
                            "You did not enter a valid number of game (%d-%d)!",
                            MIN_GAME_COUNT,
                            MAX_GAME_COUNT
                    ));
                } else {
                    output.printLine("Selected number of games is " + numberOfGames);
                    return numberOfGames;
                }
            }
        } catch (IOException e) {
            output.printLine("Error reading game round. " + e.getMessage());
            output.printLine("Default selected minimum number of games=" + MIN_GAME_COUNT);
            return MIN_GAME_COUNT;
        }
    }

    @Override
    public Duels readDuelOfRound() {
        try {
            String yourDuelSelection = userInputReader.readLine();
            if (yourDuelSelection == null) {
                return null;
            }
            return Duels.findDuelByName(yourDuelSelection);
        } catch (IOException e) {
            output.printLine("Error reading round input. " + e.getMessage());
            return null;
        }
    }

    private static int parseInputToNumber(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}