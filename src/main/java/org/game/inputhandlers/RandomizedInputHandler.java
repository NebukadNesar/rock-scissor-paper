package org.game.inputhandlers;

import org.game.Duels;

import java.util.Objects;
import java.util.Random;

import static org.game.GameResources.MAX_GAME_COUNT;
import static org.game.GameResources.MIN_GAME_COUNT;

public class RandomizedInputHandler implements InputHandler {

    private final Random random;

    public RandomizedInputHandler() {
        this(new Random());
    }

    public RandomizedInputHandler(Random random) {
        this.random = Objects.requireNonNull(random, "random must not be null");
    }

    @Override
    public int readNumberOfGame() {
        int range = MAX_GAME_COUNT - MIN_GAME_COUNT + 1;
        return MIN_GAME_COUNT + random.nextInt(range);
    }

    @Override
    public Duels readDuelOfRound() {
        Duels[] duels = Duels.values();
        return duels[random.nextInt(duels.length)];
    }
}