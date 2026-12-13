package org.game;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TestDuels {

    @Test
    void resolvesDuelsByOrdinalWithinBounds() {
        Duels[] values = Duels.values();
        assertEquals(3, values.length, "Expected exactly 3 duels");

        int[] ordinals = { 0, 1, 2, 1, 2 };
        boolean[] expectedResults = { true, true, true, true, true };
        boolean[] actualResults = new boolean[ordinals.length];

        for (int i = 0; i < ordinals.length; i++) {
            actualResults[i] = values[ordinals[i]] != null;
        }

        assertArrayEquals(expectedResults, actualResults,
                "Actual outcome and expected outcome do not match for Duels lookup by ordinal");
    }

    @Test
    void throwsWhenOrdinalIsOutOfBounds() {
        Duels[] values = Duels.values();
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            Duels ignored = values[-1];
        });
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            Duels ignored = values[values.length];
        });
    }

    @Test
    void resolvesDuelsByNameIgnoringCaseAndWhitespace() {
        String[] candidateNames = { "Rock", "Scissor", "P a p e r", "Paper", "  ROCK  ", "-1", null, "" };
        boolean[] expectedOutcomes = { true, true, false, true, true, false, false, false };
        boolean[] actualOutcomes = new boolean[candidateNames.length];

        for (int i = 0; i < candidateNames.length; i++) {
            Duels resolved = Duels.findDuelByName(candidateNames[i]);
            actualOutcomes[i] = resolved != null;
        }

        assertArrayEquals(expectedOutcomes, actualOutcomes,
                "Actual outcome and expected outcome do not match for Duels lookup by name");
    }
}