package com.pacman;

class ScoreEntry {
    private final String playerName;
    private final int score;
    private final int levelReached;
    private final int movesTaken;
    private final String result;

    ScoreEntry(String playerName, int score, int levelReached, int movesTaken, String result) {
        this.playerName = playerName;
        this.score = score;
        this.levelReached = levelReached;
        this.movesTaken = movesTaken;
        this.result = result;
    }

    String getPlayerName() {
        return playerName;
    }

    int getScore() {
        return score;
    }

    int getLevelReached() {
        return levelReached;
    }

    int getMovesTaken() {
        return movesTaken;
    }

    String getResult() {
        return result;
    }

    String toFileString() {
        return playerName + "|" + score + "|" + levelReached + "|" + movesTaken + "|" + result;
    }

    static ScoreEntry fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 5) {
            return null;
        }

        try {
            return new ScoreEntry(
                    parts[0],
                    Integer.parseInt(parts[1]),
                    Integer.parseInt(parts[2]),
                    Integer.parseInt(parts[3]),
                    parts[4]
            );
        } catch (NumberFormatException exception) {
            return null;
        }
    }
}
