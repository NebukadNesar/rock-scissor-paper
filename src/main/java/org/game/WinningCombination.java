package org.game;

import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class WinningCombination {

    private static final Map<Duels, Set<Duels>> WINNING_COMBINATIONS = Map.of(
            Duels.ROCK, Set.of(Duels.SCISSOR),
            Duels.SCISSOR, Set.of(Duels.PAPER),
            Duels.PAPER, Set.of(Duels.ROCK)
    );

    private WinningCombination() {
    }

    /**
     * Evaluates a round between player1 and player2.
     */
    public static RoundOutcome evaluateRound(Duels player1Duel, Duels player2Duel) {
        Objects.requireNonNull(player1Duel, "player1Duel must not be null");
        Objects.requireNonNull(player2Duel, "player2Duel must not be null");

        if (player1Duel == player2Duel) {
            return RoundOutcome.TIE;
        }

        Set<Duels> defeatedByPlayer1 = WINNING_COMBINATIONS.get(player1Duel);
        if (defeatedByPlayer1 != null && defeatedByPlayer1.contains(player2Duel)) {
            return RoundOutcome.PLAYER1_WIN;
        }

        return RoundOutcome.PLAYER2_WIN;
    }
}