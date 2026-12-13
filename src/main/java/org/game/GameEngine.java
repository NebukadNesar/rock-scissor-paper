package org.game;

import org.game.players.Player;

import java.util.Objects;

import static org.game.GameResources.NO_WINNER;
import static org.game.GameResources.PLAYER1;
import static org.game.GameResources.PLAYER2;

/**
 * Coordinates game rounds, evaluates duels, tracks scores, and declares the winner.
 */
public class GameEngine {

    private final Player player1;
    private final Player player2;
    private final GameOutput output;

    public GameEngine(Player player1, Player player2, GameOutput output) {
        this.player1 = Objects.requireNonNull(player1, "player1 must not be null");
        this.player2 = Objects.requireNonNull(player2, "player2 must not be null");
        this.output = Objects.requireNonNull(output, "output must not be null");
    }

    public String playGame() {
        int gameCount = player1.selectNumberOfGames();
        int scoreDiff = play(gameCount);
        String winner = declareWinner(scoreDiff);
        output.printLine("Game over! The winner is: " + winner);
        return winner;
    }

    private int play(int gameCount) {
        int player1Wins = 0;
        int player2Wins = 0;
        output.printLine("Game started! Please select your duel(Rock, Scissor, Paper)");

        int playedRounds = 1;
        while (playedRounds <= gameCount) {
            output.printPrompt("Player1 selection:");
            Duels player1Selection = player1.selectDuel();
            Duels player2Selection = player2.selectDuel();

            output.printLine("Player2 selection:" + (player2Selection != null ? player2Selection.getName() : "No Duel!"));

            if (player1Selection == null || player2Selection == null) {
                output.printLine("Players didn't select a Duel!");
                continue;
            }

            RoundOutcome outcome = WinningCombination.evaluateRound(player1Selection, player2Selection);
            if (outcome == RoundOutcome.PLAYER1_WIN) {
                player1Wins++;
            } else if (outcome == RoundOutcome.PLAYER2_WIN) {
                player2Wins++;
            }

            output.printLine(String.format(
                    "Round (%d of %d) winner is = %s",
                    playedRounds,
                    gameCount,
                    declareOutcomeWinner(outcome)
            ));
            playedRounds++;
        }

        return player1Wins - player2Wins;
    }

    private String declareOutcomeWinner(RoundOutcome outcome) {
        return switch (outcome) {
            case PLAYER1_WIN -> PLAYER1;
            case PLAYER2_WIN -> PLAYER2;
            case TIE -> NO_WINNER;
        };
    }

    private String declareWinner(int scoreDiff) {
        if (scoreDiff > 0) {
            return PLAYER1;
        } else if (scoreDiff < 0) {
            return PLAYER2;
        }
        return NO_WINNER;
    }
}