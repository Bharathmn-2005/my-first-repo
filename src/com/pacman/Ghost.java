package com.pacman;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Ghost extends GameEntity {
    Ghost(String name, int row, int col) {
        super(name, row, col);
    }

    void moveRandomly(Maze maze, Random random) {
        List<int[]> validMoves = new ArrayList<>();
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        for (int[] direction : directions) {
            int nextRow = getRow() + direction[0];
            int nextCol = getCol() + direction[1];
            if (maze.isWalkable(nextRow, nextCol)) {
                validMoves.add(direction);
            }
        }

        if (validMoves.isEmpty()) {
            return;
        }

        int[] chosenMove = validMoves.get(random.nextInt(validMoves.size()));
        setPosition(getRow() + chosenMove[0], getCol() + chosenMove[1]);
    }

    @Override
    String getStatusText() {
        return getName() + " is roaming the maze.";
    }
}
