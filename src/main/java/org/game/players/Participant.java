package org.game.players;

import org.game.Duels;
import org.game.inputhandlers.InputHandler;

import java.util.Objects;

public class Participant implements Player {

    private final InputHandler inputHandler;

    public Participant(InputHandler inputHandler) {
        this.inputHandler = Objects.requireNonNull(inputHandler, "inputHandler must not be null");
    }

    @Override
    public int selectNumberOfGames() {
        return inputHandler.readNumberOfGame();
    }

    @Override
    public Duels selectDuel() {
        return inputHandler.readDuelOfRound();
    }
}