package com.pacman;

class Player extends GameEntity {
    private int score;

    Player(int row, int col) {
        super("Pac-Man", row, col);
        this.score = 0;
    }

    int getScore() {
        return score;
    }

    void addScore(int points) {
        score += points;
    }

    boolean move(char command, Maze maze) {
        int nextRow = getRow();
        int nextCol = getCol();

        switch (Character.toUpperCase(command)) {
            case 'W':
                nextRow--;
                break;
            case 'S':
                nextRow++;
                break;
            case 'A':
                nextCol--;
                break;
            case 'D':
                nextCol++;
                break;
            default:
                return false;
        }

        if (maze.isWalkable(nextRow, nextCol)) {
            setPosition(nextRow, nextCol);
            return true;
        }

        return false;
    }

    @Override
    String getStatusText() {
        return "Player: Pac-Man | Score: " + score;
    }
}
