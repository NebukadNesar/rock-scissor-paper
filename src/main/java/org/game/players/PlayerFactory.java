package org.game.players;

import org.game.GameOutput;
import org.game.inputhandlers.InputHandlerFactory;

import java.io.BufferedReader;
import java.util.Objects;
import java.util.Random;

public class PlayerFactory {

    private PlayerFactory() {
    }

    public static Player createHumanPlayer() {
        return new Participant(InputHandlerFactory.createInteractiveInputHandler());
    }

    public static Player createHumanPlayer(BufferedReader reader, GameOutput output) {
        Objects.requireNonNull(reader, "reader must not be null");
        Objects.requireNonNull(output, "output must not be null");
        return new Participant(InputHandlerFactory.createInteractiveInputHandler(reader, output));
    }

    public static Player createComputerPlayer() {
        return new Participant(InputHandlerFactory.createRandomizedInputHandler());
    }

    public static Player createComputerPlayer(Random random) {
        Objects.requireNonNull(random, "random must not be null");
        return new Participant(InputHandlerFactory.createRandomizedInputHandler(random));
    }
}