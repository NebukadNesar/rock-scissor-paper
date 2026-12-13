package org.game.players;

import org.game.Duels;

/**
 * Represents a participant that chooses the number of games and a duel per round.
 */
public interface Player {

    int selectNumberOfGames();

    Duels selectDuel();
}