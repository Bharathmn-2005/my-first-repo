package com.pacman;

class LevelManager {
    LevelConfig getLevelConfig(int levelNumber) {
        if (levelNumber == 1) {
            return new LevelConfig(
                    1,
                    9,
                    19,
                    1,
                    1,
                    2,
                    1,
                    80,
                    18,
                    new int[][]{{3, 14}, {5, 15}}
            );
        }

        return new LevelConfig(
                2,
                13,
                25,
            1,
            1,
                3,
                2,
                110,
                35,
                new int[][]{{3, 18}, {8, 20}, {9, 14}}
        );
    }
}
