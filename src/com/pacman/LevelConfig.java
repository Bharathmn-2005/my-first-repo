package com.pacman;

class LevelConfig {
    private final int levelNumber;
    private final int rows;
    private final int cols;
    private final int playerStartRow;
    private final int playerStartCol;
    private final int ghostCount;
    private final int ghostMovesPerTurn;
    private final int maxTurns;
    private final int pelletCount;
    private final int[][] ghostSpawnPoints;

    LevelConfig(int levelNumber, int rows, int cols, int playerStartRow, int playerStartCol,
        int ghostCount, int ghostMovesPerTurn,
                int maxTurns, int pelletCount, int[][] ghostSpawnPoints) {
        this.levelNumber = levelNumber;
        this.rows = rows;
        this.cols = cols;
    this.playerStartRow = playerStartRow;
    this.playerStartCol = playerStartCol;
        this.ghostCount = ghostCount;
        this.ghostMovesPerTurn = ghostMovesPerTurn;
        this.maxTurns = maxTurns;
        this.pelletCount = pelletCount;
        this.ghostSpawnPoints = ghostSpawnPoints;
    }

    int getLevelNumber() {
        return levelNumber;
    }

    int getRows() {
        return rows;
    }

    int getCols() {
        return cols;
    }

    int getPlayerStartRow() {
        return playerStartRow;
    }

    int getPlayerStartCol() {
        return playerStartCol;
    }

    int getGhostCount() {
        return ghostCount;
    }

    int getGhostMovesPerTurn() {
        return ghostMovesPerTurn;
    }

    int getMaxTurns() {
        return maxTurns;
    }

    int getPelletCount() {
        return pelletCount;
    }

    int[][] getGhostSpawnPoints() {
        return ghostSpawnPoints;
    }
}
