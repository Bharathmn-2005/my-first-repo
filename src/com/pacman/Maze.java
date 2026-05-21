package com.pacman;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

class Maze {
    enum ItemType {
        NONE,
        PELLET,
        POWER_UP
    }

    private static final char WALL = '#';
    private static final char PATH = ' ';
    private static final char PELLET = '.';
    private static final char POWER_UP = '*';

    private final int rows;
    private final int cols;
    private final char[][] grid;
    private int pelletsRemaining;

    Maze(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new char[rows][cols];
        this.pelletsRemaining = 0;
    }

    void generate(LevelConfig config, Random random) {
        fillWithWalls();
        openInterior();
        carveGuaranteedPaths(config);
        addRandomWalls(config, random);
        carveGuaranteedPaths(config);

        List<int[]> reachableCells = getReachableCells(config.getPlayerStartRow(), config.getPlayerStartCol());
        placeItems(config, random, reachableCells);
    }

    private void fillWithWalls() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                grid[row][col] = WALL;
            }
        }
    }

    private void openInterior() {
        for (int row = 1; row < rows - 1; row++) {
            for (int col = 1; col < cols - 1; col++) {
                grid[row][col] = PATH;
            }
        }
    }

    private void carveGuaranteedPaths(LevelConfig config) {
        openCell(config.getPlayerStartRow(), config.getPlayerStartCol());
        for (int[] spawnPoint : config.getGhostSpawnPoints()) {
            if (spawnPoint != null && spawnPoint.length == 2) {
                carvePath(config.getPlayerStartRow(), config.getPlayerStartCol(), spawnPoint[0], spawnPoint[1]);
            }
        }
    }

    private void carvePath(int startRow, int startCol, int endRow, int endCol) {
        int row = startRow;
        int col = startCol;
        while (row != endRow) {
            openCell(row, col);
            row += row < endRow ? 1 : -1;
        }
        while (col != endCol) {
            openCell(row, col);
            col += col < endCol ? 1 : -1;
        }
        openCell(endRow, endCol);
    }

    private void addRandomWalls(LevelConfig config, Random random) {
        double wallChance = config.getLevelNumber() == 1 ? 0.18 : 0.28;
        for (int row = 1; row < rows - 1; row++) {
            for (int col = 1; col < cols - 1; col++) {
                if (isReservedCell(row, col, config)) {
                    continue;
                }
                if (random.nextDouble() < wallChance) {
                    grid[row][col] = WALL;
                }
            }
        }
    }

    private boolean isReservedCell(int row, int col, LevelConfig config) {
        if (row == config.getPlayerStartRow() && col == config.getPlayerStartCol()) {
            return true;
        }
        for (int[] spawnPoint : config.getGhostSpawnPoints()) {
            if (spawnPoint != null && spawnPoint.length == 2 && row == spawnPoint[0] && col == spawnPoint[1]) {
                return true;
            }
        }
        return false;
    }

    private void placeItems(LevelConfig config, Random random, List<int[]> reachableCells) {
        List<int[]> candidates = new ArrayList<>();
        for (int[] cell : reachableCells) {
            if (cell[0] == config.getPlayerStartRow() && cell[1] == config.getPlayerStartCol()) {
                continue;
            }
            if (isSpawnCell(cell[0], cell[1], config)) {
                continue;
            }
            candidates.add(cell);
        }

        Collections.shuffle(candidates, random);
        pelletsRemaining = 0;

        int pelletsToPlace = Math.min(config.getPelletCount(), candidates.size());
        for (int index = 0; index < pelletsToPlace; index++) {
            int[] cell = candidates.get(index);
            grid[cell[0]][cell[1]] = PELLET;
            pelletsRemaining++;
        }

        if (candidates.size() > pelletsToPlace) {
            int[] powerUpCell = candidates.get(pelletsToPlace);
            if (grid[powerUpCell[0]][powerUpCell[1]] == PATH) {
                grid[powerUpCell[0]][powerUpCell[1]] = POWER_UP;
            }
        }
    }

    private boolean isSpawnCell(int row, int col, LevelConfig config) {
        for (int[] spawnPoint : config.getGhostSpawnPoints()) {
            if (spawnPoint != null && spawnPoint.length == 2 && row == spawnPoint[0] && col == spawnPoint[1]) {
                return true;
            }
        }
        return false;
    }

    private List<int[]> getReachableCells(int startRow, int startCol) {
        List<int[]> reachableCells = new ArrayList<>();
        boolean[][] visited = new boolean[rows][cols];
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{startRow, startCol});
        visited[startRow][startCol] = true;

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!queue.isEmpty()) {
            int[] currentCell = queue.removeFirst();
            reachableCells.add(currentCell);

            for (int[] direction : directions) {
                int nextRow = currentCell[0] + direction[0];
                int nextCol = currentCell[1] + direction[1];

                if (isWithinBounds(nextRow, nextCol) && !visited[nextRow][nextCol] && grid[nextRow][nextCol] != WALL) {
                    visited[nextRow][nextCol] = true;
                    queue.add(new int[]{nextRow, nextCol});
                }
            }
        }

        return reachableCells;
    }

    private void openCell(int row, int col) {
        if (isWithinBounds(row, col)) {
            grid[row][col] = PATH;
        }
    }

    boolean isWalkable(int row, int col) {
        return isWithinBounds(row, col) && grid[row][col] != WALL;
    }

    boolean isWithinBounds(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    ItemType collectItemAt(int row, int col) {
        if (!isWithinBounds(row, col)) {
            return ItemType.NONE;
        }
        if (grid[row][col] == PELLET) {
            grid[row][col] = PATH;
            pelletsRemaining--;
            return ItemType.PELLET;
        }
        if (grid[row][col] == POWER_UP) {
            grid[row][col] = PATH;
            return ItemType.POWER_UP;
        }
        return ItemType.NONE;
    }

    int getPelletsRemaining() {
        return pelletsRemaining;
    }

    void render(Player player, List<Ghost> ghosts, int levelNumber, int turnsLeft, int frozenTurnsLeft) {
        char[][] view = new char[rows][cols];
        for (int row = 0; row < rows; row++) {
            System.arraycopy(grid[row], 0, view[row], 0, cols);
        }

        for (Ghost ghost : ghosts) {
            if (isWithinBounds(ghost.getRow(), ghost.getCol())) {
                view[ghost.getRow()][ghost.getCol()] = 'G';
            }
        }

        if (isWithinBounds(player.getRow(), player.getCol())) {
            view[player.getRow()][player.getCol()] = 'P';
        }

        System.out.println();
        System.out.println("==================== PAC-MAN ====================");
        System.out.println("Level: " + levelNumber + " | Score: " + player.getScore()
                + " | Pellets Left: " + pelletsRemaining + " | Turns Left: " + turnsLeft
                + " | Ghost Freeze: " + frozenTurnsLeft);
        System.out.println("Controls: W=Up S=Down A=Left D=Right P=Pause R=Restart Q=Menu");
        for (int row = 0; row < rows; row++) {
            StringBuilder line = new StringBuilder();
            for (int col = 0; col < cols; col++) {
                line.append(view[row][col]).append(' ');
            }
            System.out.println(line);
        }
        System.out.println("=================================================");
    }
}
