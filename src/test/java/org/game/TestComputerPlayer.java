package org.game;

import org.game.players.Player;
import org.game.players.PlayerFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TestComputerPlayer {

    private static final int SAMPLE_ATTEMPTS = 100;

    @Test
    void selectsNumberOfGamesWithinConfiguredBounds() {
        Player computer = PlayerFactory.createComputerPlayer();

        for (int i = 0; i < SAMPLE_ATTEMPTS; i++) {
            int selectedGames = computer.selectNumberOfGames();
            assertTrue(
                    selectedGames >= GameResources.MIN_GAME_COUNT && selectedGames <= GameResources.MAX_GAME_COUNT,
                    "Computer player cannot select valid number of games!"
            );
        }
    }

    @Test
    void selectsNonNullDuelAcrossAttempts() {
        Player computer = PlayerFactory.createComputerPlayer();

        for (int i = 0; i < SAMPLE_ATTEMPTS; i++) {
            Duels selectedDuel = computer.selectDuel();
            assertNotNull(selectedDuel, "Computer player cannot select valid duel!");
        }
    }
}