package com.pacman;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Game {
    private enum LevelOutcome {
        WON,
        LOST,
        MENU,
        RESTART
    }

    private static class LevelResult {
        private final LevelOutcome outcome;
        private final int movesUsed;

        LevelResult(LevelOutcome outcome, int movesUsed) {
            this.outcome = outcome;
            this.movesUsed = movesUsed;
        }
    }

    private final InputHandler inputHandler;
    private final ScoreManager scoreManager;
    private final LevelManager levelManager;
    private final Random random;

    Game() {
        this.inputHandler = new InputHandler();
        this.scoreManager = new ScoreManager();
        this.levelManager = new LevelManager();
        this.random = new Random();
    }

    void start() {
        scoreManager.loadScores();

        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = inputHandler.readMenuChoice();

            switch (choice) {
                case "1":
                    startNewGame();
                    break;
                case "2":
                    printRules();
                    break;
                case "3":
                    scoreManager.displayHighScores();
                    inputHandler.readLine("Press Enter to return to the menu...");
                    break;
                case "4":
                    running = false;
                    System.out.println("Thanks for playing Pac-Man Console Edition!");
                    break;
                default:
                    System.out.println("Please choose a valid option from the menu.");
                    break;
            }
        }
    }

    private void printMainMenu() {
        System.out.println();
        System.out.println("================ MAIN MENU ================");
        System.out.println("1. Start Game");
        System.out.println("2. Game Rules");
        System.out.println("3. High Scores");
        System.out.println("4. Exit");
        System.out.println("===========================================");
    }

    private void printRules() {
        System.out.println();
        System.out.println("================ GAME RULES ================");
        System.out.println("1. Move Pac-Man using W, A, S, D.");
        System.out.println("2. Eat all pellets '.' to clear the level.");
        System.out.println("3. Ghosts move automatically and randomly.");
        System.out.println("4. If a ghost touches Pac-Man, the game ends.");
        System.out.println("5. '*' gives a power-up that freezes ghosts for 3 turns.");
        System.out.println("6. Score increases when Pac-Man eats pellets.");
        System.out.println("7. You win after clearing both levels.");
        System.out.println("8. R restarts the game, P pauses it, and Q returns to the menu.");
        System.out.println("===========================================");
        inputHandler.readLine("Press Enter to return to the menu...");
    }

    private void startNewGame() {
        String playerName = inputHandler.readLine("Enter your name: ");
        if (playerName.isBlank()) {
            playerName = "Player";
        }

        boolean restartGame;
        do {
            restartGame = false;
            Player player = new Player(1, 1);
            int totalMoves = 0;
            int highestLevelReached = 0;
            boolean wonAllLevels = true;
            String finalResult = "LOSE";

            for (int levelNumber = 1; levelNumber <= 2; levelNumber++) {
                LevelConfig config = levelManager.getLevelConfig(levelNumber);
                LevelResult result = playLevel(player, config, levelNumber);
                totalMoves += result.movesUsed;

                if (result.outcome == LevelOutcome.WON) {
                    highestLevelReached = levelNumber;
                    continue;
                }

                highestLevelReached = levelNumber;
                wonAllLevels = false;

                if (result.outcome == LevelOutcome.RESTART) {
                    restartGame = true;
                    break;
                }

                if (result.outcome == LevelOutcome.MENU) {
                    return;
                }

                finalResult = "LOSE";
                break;
            }

            if (restartGame) {
                System.out.println("Restarting the game from Level 1...");
                continue;
            }

            if (wonAllLevels) {
                finalResult = "WIN";
                highestLevelReached = 2;
                System.out.println();
                System.out.println("*** Congratulations! Pac-Man cleared all levels. ***");
            } else {
                System.out.println();
                System.out.println("*** Game Over! Pac-Man was caught by a ghost or ran out of turns. ***");
            }

            scoreManager.saveScore(new ScoreEntry(
                    playerName,
                    player.getScore(),
                    highestLevelReached,
                    totalMoves,
                    finalResult
            ));

            System.out.println("Final Score: " + player.getScore());
            inputHandler.readLine("Press Enter to return to the menu...");
        } while (restartGame);
    }

    private LevelResult playLevel(Player player, LevelConfig config, int levelNumber) {
        Maze maze = new Maze(config.getRows(), config.getCols());
        maze.generate(config, random);

        List<Ghost> ghosts = createGhosts(config);
        int turnsLeft = config.getMaxTurns();
        int frozenTurnsLeft = 0;
        int movesUsed = 0;

        while (turnsLeft > 0) {
            maze.render(player, ghosts, levelNumber, turnsLeft, frozenTurnsLeft);
            System.out.println("Current Score: " + player.getScore() + " | Move Count: " + movesUsed);

            char command = inputHandler.readGameCommand();

            if (command == 'P') {
                System.out.println("Game paused. Press Enter to continue...");
                inputHandler.readLine("");
                continue;
            }

            if (command == 'Q') {
                return new LevelResult(LevelOutcome.MENU, movesUsed);
            }

            if (command == 'R') {
                return new LevelResult(LevelOutcome.RESTART, movesUsed);
            }

            player.move(command, maze);
            movesUsed++;
            turnsLeft--;

            Maze.ItemType itemType = maze.collectItemAt(player.getRow(), player.getCol());
            if (itemType == Maze.ItemType.PELLET) {
                player.addScore(10);
                System.out.println("SOUND: Nom nom! Pellet collected.");
            } else if (itemType == Maze.ItemType.POWER_UP) {
                player.addScore(50);
                frozenTurnsLeft = 3;
                System.out.println("SOUND: Power-up activated! Ghosts are frozen.");
            }

            if (maze.getPelletsRemaining() == 0) {
                maze.render(player, ghosts, levelNumber, turnsLeft, frozenTurnsLeft);
                System.out.println("Level " + levelNumber + " cleared!");
                return new LevelResult(LevelOutcome.WON, movesUsed);
            }

            if (frozenTurnsLeft > 0) {
                frozenTurnsLeft--;
            } else {
                for (int step = 0; step < config.getGhostMovesPerTurn(); step++) {
                    for (Ghost ghost : ghosts) {
                        ghost.moveRandomly(maze, random);
                        if (ghost.getRow() == player.getRow() && ghost.getCol() == player.getCol()) {
                            maze.render(player, ghosts, levelNumber, turnsLeft, frozenTurnsLeft);
                            System.out.println("A ghost caught Pac-Man!");
                            return new LevelResult(LevelOutcome.LOST, movesUsed);
                        }
                    }
                }
            }

            for (Ghost ghost : ghosts) {
                if (ghost.getRow() == player.getRow() && ghost.getCol() == player.getCol()) {
                    maze.render(player, ghosts, levelNumber, turnsLeft, frozenTurnsLeft);
                    System.out.println("A ghost caught Pac-Man!");
                    return new LevelResult(LevelOutcome.LOST, movesUsed);
                }
            }
        }

        maze.render(player, ghosts, levelNumber, 0, frozenTurnsLeft);
        System.out.println("Out of turns for Level " + levelNumber + ".");
        return new LevelResult(LevelOutcome.LOST, movesUsed);
    }

    private List<Ghost> createGhosts(LevelConfig config) {
        List<Ghost> ghosts = new ArrayList<>();
        int[][] spawnPoints = config.getGhostSpawnPoints();
        int ghostCount = Math.min(config.getGhostCount(), spawnPoints.length);

        for (int index = 0; index < ghostCount; index++) {
            int[] spawnPoint = spawnPoints[index];
            ghosts.add(new Ghost("Ghost-" + (index + 1), spawnPoint[0], spawnPoint[1]));
        }

        return ghosts;
    }
}
