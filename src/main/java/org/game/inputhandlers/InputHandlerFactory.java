package org.game.inputhandlers;

import org.game.ConsoleGameOutput;
import org.game.GameOutput;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Random;

public class InputHandlerFactory {

    private InputHandlerFactory() {
    }

    public static InputHandler createInteractiveInputHandler() {
        return createInteractiveInputHandler(
                new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8)), new ConsoleGameOutput());
    }

    public static InputHandler createInteractiveInputHandler(BufferedReader reader, GameOutput output) {
        Objects.requireNonNull(reader, "reader must not be null");
        Objects.requireNonNull(output, "output must not be null");
        return new InteractiveInputHandler(reader, output);
    }

    public static InputHandler createRandomizedInputHandler() {
        return createRandomizedInputHandler(new Random());
    }

    public static InputHandler createRandomizedInputHandler(Random random) {
        return new RandomizedInputHandler(random);
    }
}