package com.pacman;

import java.util.NoSuchElementException;
import java.util.Scanner;

class InputHandler {
    private final Scanner scanner;

    InputHandler() {
        this.scanner = new Scanner(System.in);
    }

    String readLine(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return input;
            } catch (IllegalStateException | NoSuchElementException exception) {
                System.out.println("Input error. Please try again.");
            }
        }
    }

    String readMenuChoice() {
        return readLine("Enter your choice: ").toUpperCase();
    }

    char readGameCommand() {
        while (true) {
            String input = readLine("Command (W/A/S/D = move, P = pause, R = restart, Q = menu): ").toUpperCase();
            if (input.length() == 1) {
                char command = input.charAt(0);
                if (command == 'W' || command == 'A' || command == 'S' || command == 'D'
                        || command == 'P' || command == 'R' || command == 'Q') {
                    return command;
                }
            }
            System.out.println("Invalid command. Please enter W, A, S, D, P, R, or Q.");
        }
    }
}
