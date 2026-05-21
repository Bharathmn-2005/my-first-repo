package com.pacman;

abstract class GameEntity {
    private final String name;
    private int row;
    private int col;

    GameEntity(String name, int row, int col) {
        this.name = name;
        this.row = row;
        this.col = col;
    }

    String getName() {
        return name;
    }

    int getRow() {
        return row;
    }

    int getCol() {
        return col;
    }

    void setPosition(int row, int col) {
        this.row = row;
        this.col = col;
    }

    abstract String getStatusText();
}
