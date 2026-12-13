package org.game.inputhandlers;

import org.game.Duels;

/**
 * Reads game configuration and round choices from an input source.
 */
public interface InputHandler {

    /**
     * Reads the number of games/rounds to play.
     */
    int readNumberOfGame();

    /**
     * Reads the duel selection for the current round, or {@code null} if invalid/unavailable.
     */
    Duels readDuelOfRound();
}