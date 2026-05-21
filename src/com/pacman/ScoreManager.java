package com.pacman;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class ScoreManager {
    private final Path scoreFilePath;
    private final List<ScoreEntry> scoreEntries;

    ScoreManager() {
        this.scoreFilePath = Paths.get("data", "highscores.txt");
        this.scoreEntries = new ArrayList<>();
    }

    void loadScores() {
        scoreEntries.clear();
        try {
            if (!Files.exists(scoreFilePath)) {
                if (scoreFilePath.getParent() != null) {
                    Files.createDirectories(scoreFilePath.getParent());
                }
                Files.createFile(scoreFilePath);
                return;
            }

            List<String> lines = Files.readAllLines(scoreFilePath, StandardCharsets.UTF_8);
            for (String line : lines) {
                ScoreEntry entry = ScoreEntry.fromFileString(line.trim());
                if (entry != null) {
                    scoreEntries.add(entry);
                }
            }
        } catch (IOException exception) {
            System.out.println("Unable to load high scores. Starting with an empty leaderboard.");
        }
    }

    void saveScore(ScoreEntry scoreEntry) {
        scoreEntries.add(scoreEntry);
        Collections.sort(scoreEntries, Comparator.comparingInt(ScoreEntry::getScore).reversed());

        List<String> lines = new ArrayList<>();
        for (ScoreEntry entry : scoreEntries) {
            lines.add(entry.toFileString());
        }

        try {
            if (scoreFilePath.getParent() != null) {
                Files.createDirectories(scoreFilePath.getParent());
            }
            Files.write(scoreFilePath, lines, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            System.out.println("Unable to save score to file.");
        }
    }

    void displayHighScores() {
        if (scoreEntries.isEmpty()) {
            System.out.println("No high scores available yet.");
            return;
        }

        System.out.println("================ HIGH SCORES ================");
        System.out.printf("%-4s %-15s %-8s %-8s %-8s %-10s%n", "#", "Name", "Score", "Level", "Moves", "Result");

        List<ScoreEntry> topScores = getTopScores(10);
        for (int index = 0; index < topScores.size(); index++) {
            ScoreEntry entry = topScores.get(index);
            System.out.printf("%-4d %-15s %-8d %-8d %-8d %-10s%n",
                    index + 1,
                    entry.getPlayerName(),
                    entry.getScore(),
                    entry.getLevelReached(),
                    entry.getMovesTaken(),
                    entry.getResult());
        }
        System.out.println("=============================================");
    }

    List<ScoreEntry> getTopScores(int limit) {
        List<ScoreEntry> copy = new ArrayList<>(scoreEntries);
        copy.sort(Comparator.comparingInt(ScoreEntry::getScore).reversed());
        if (copy.size() > limit) {
            return new ArrayList<>(copy.subList(0, limit));
        }
        return copy;
    }
}
