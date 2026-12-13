package org.game;

public enum Duels {
    ROCK("rock"),
    SCISSOR("scissor"),
    PAPER("paper");

    private final String name;

    Duels(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static Duels findDuelByName(String name) {
        if (name == null) {
            return null;
        }
        String normalized = name.trim();
        for (Duels duel : values()) {
            if (duel.name.equalsIgnoreCase(normalized)) {
                return duel;
            }
        }
        return null;
    }
}