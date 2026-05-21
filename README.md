# Pac-Man Console Game Using Core Java

A beginner-friendly console-based Pac-Man style game built only with Core Java concepts.

## Project Highlights

- Runs entirely in the terminal/console.
- Uses only Core Java.
- Includes a main menu, rules screen, high scores, and exit option.
- Supports 2 levels with bigger maze and faster ghosts in level 2.
- Uses file handling to store and display high scores.
- Includes pause, restart, power-up, countdown turns, and random ghost movement.
- Easy to explain in viva because the code is split into simple classes.

## Folder Structure

```text
java_mini/
├── data/
│   └── highscores.txt
├── src/
│   └── com/
│       └── pacman/
│           ├── Main.java
│           ├── Game.java
│           ├── Maze.java
│           ├── Player.java
│           ├── Ghost.java
│           ├── ScoreEntry.java
│           ├── ScoreManager.java
│           ├── InputHandler.java
│           ├── LevelConfig.java
│           └── LevelManager.java
└── README.md
```

## Class Overview

### 1. Main
Starts the game execution.

### 2. Game
Controls the menu, level flow, player actions, ghost movement, scoring, restart, pause, and win/lose logic.

### 3. Maze
Creates the maze using a 2D array, places walls, pellets, and power-up items, and displays the maze.

### 4. Player
Stores Pac-Man position and score, and handles movement.

### 5. Ghost
Stores ghost position and moves randomly.

### 6. ScoreManager
Loads and saves scores using file handling and displays the leaderboard.

### 7. InputHandler
Reads and validates console input.

### 8. LevelManager
Provides different settings for level 1 and level 2.

### 9. LevelConfig
Stores all values for one level such as maze size, ghost count, and turns.

### 10. ScoreEntry
Stores one leaderboard record.

## How the Game Works

1. The player opens the game and sees the main menu.
2. If the player starts the game, Pac-Man is placed in the maze.
3. The maze is shown in the console using symbols.
4. The player enters W, A, S, or D to move.
5. Ghosts move automatically after the player move.
6. Pac-Man collects pellets and gains score.
7. If Pac-Man collects the power-up, ghosts freeze for 3 turns.
8. If a ghost touches Pac-Man, the game ends.
9. If all pellets are collected, the level is cleared.
10. After level 1, the game continues to level 2.
11. After the game ends, the score is saved to a file.

## Symbols Used in Maze

- `P` = Pac-Man
- `G` = Ghost
- `#` = Wall
- `.` = Food pellet
- ` ` = Empty path
- `*` = Power-up

## Core Java Concepts Used

### Classes and Objects
Each part of the game is written as a separate class such as `Game`, `Maze`, `Player`, and `Ghost`.

### Constructors
Constructors are used to initialize objects such as `Player`, `Ghost`, `LevelConfig`, and `ScoreEntry`.

### Encapsulation
Fields are kept private and accessed through methods like `getScore()` and `getRow()`.

### Inheritance
`Player` and `Ghost` inherit from the common base class `GameEntity`.

### Polymorphism
The same base type `GameEntity` is used for different entities, and methods are overridden in child classes.

### Loops
Loops are used for menu display, maze rendering, ghost movement, BFS reachability checks, and score listing.

### Conditional Statements
Used for menu selection, collision detection, item collection, and game win/lose checks.

### Arrays and 2D Arrays
The maze is stored in a 2D `char` array.

### Methods
Every class contains methods to keep the code organized and reusable.

### Exception Handling
Used in input reading and file operations so the game does not crash on errors.

### Collections Framework
`ArrayList`, `List`, `ArrayDeque`, `Collections.shuffle`, and sorting are used.

### File Handling
High scores are stored in `data/highscores.txt`.

### Annotations
The `@Override` annotation is used in child classes to show overridden methods.

## Where Each Required Concept Is Used

### Where loops are used
- Main menu loop in `Game`.
- Maze printing loop in `Maze.render()`.
- Ghost movement loop in `Game.playLevel()`.
- BFS loop in `Maze.getReachableCells()`.
- High score display loop in `ScoreManager.displayHighScores()`.

### Where inheritance is used
- `Player extends GameEntity`
- `Ghost extends GameEntity`

### Where polymorphism is used
- `GameEntity` acts as the base type for entities.
- `getStatusText()` is overridden in `Player` and `Ghost`.
- `List<Ghost>` is used with shared ghost behavior.

### Where encapsulation is used
- Fields in `Player`, `Ghost`, `ScoreEntry`, `LevelConfig`, and `GameEntity` are private.
- Access is provided through getter methods and controlled methods like `addScore()` and `move()`.

### Where annotations are used
- `@Override` is used in `Player` and `Ghost`.

### Where exception handling is used
- `InputHandler` catches input-related errors.
- `ScoreManager` catches file I/O errors while loading and saving scores.

## Execution Flow

```text
Main -> Game.start()
     -> Main Menu
     -> Start Game
     -> Ask player name
     -> Level 1
     -> Level 2
     -> Save score
     -> Return to menu / Exit
```

## Scoring System

- Pellet collected: `+10`
- Power-up collected: `+50`
- High score is stored in a file.
- Leaderboard is sorted by highest score.

## Additional Features Included

- Pause feature using `P`
- Restart game using `R`
- Multiple ghosts
- Leaderboard / high score file
- Power-up item `*`
- Countdown turns shown on the screen
- Text-based sound effect messages like `SOUND: Nom nom!`

## Running Instructions

### Required Java Version
- Java 11 or higher
- Recommended: Java 17

### How to Run in VS Code

1. Open the `java_mini` folder in VS Code.
2. Make sure a JDK is installed.
3. Open the terminal in VS Code.
4. Compile the files:

```bash
javac -d out src/com/pacman/*.java
```

5. Run the game:

```bash
java -cp out com.pacman.Main
```

### How to Run in IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Select **Open** and choose the `java_mini` folder.
3. Mark `src` as the source root if needed.
4. Create a run configuration for `com.pacman.Main`.
5. Run the program.

### Windows PowerShell Commands

```powershell
javac -d out src\com\pacman\*.java
java -cp out com.pacman.Main
```

## Sample Console Output

```text
================ MAIN MENU ================
1. Start Game
2. Game Rules
3. High Scores
4. Exit
===========================================
Enter your choice: 1
Enter your name: Rahul

==================== PAC-MAN ====================
Level: 1 | Score: 0 | Pellets Left: 18 | Turns Left: 80 | Ghost Freeze: 0
Controls: W=Up S=Down A=Left D=Right P=Pause R=Restart Q=Menu
# # # # # # # # # # # # # # # # # # #
# P .   #   .   .   .   #   .   G   #
#   #   #   #   .   #   .   #   .   #
#   .   .   .   .   .   .   .   .   #
#   #   #   .   #   .   #   .   #   #
#   .   G   .   .   *   .   .   .   #
#   .   .   #   .   .   #   .   .   #
#   .   .   .   .   .   .   .   .   #
# # # # # # # # # # # # # # # # # # #
=================================================
Command (W/A/S/D = move, P = pause, R = restart, Q = menu): D
SOUND: Nom nom! Pellet collected.
```

## UML-Style Class Explanation

### GameEntity
- Common base class for all moving game entities.
- Stores row, column, and name.

### Player
- Inherits from `GameEntity`.
- Handles Pac-Man movement and score.

### Ghost
- Inherits from `GameEntity`.
- Moves randomly inside the maze.

### Maze
- Stores the 2D maze grid.
- Generates the maze and checks valid movement.

### LevelConfig
- Stores settings for each level.

### LevelManager
- Returns settings for level 1 and level 2.

### ScoreEntry
- Represents one leaderboard record.

### ScoreManager
- Reads and writes high scores from a file.

### InputHandler
- Reads keyboard input safely.

### Game
- Main controller class for menu, gameplay, scoring, and level progression.

## Viva Preparation

### 20 Viva Questions with Answers

1. **What is the use of `char[][]` in this project?**
   - It stores the maze structure in a 2D grid.

2. **Why did you use classes in this project?**
   - Classes help separate game logic into small, manageable parts.

3. **What does inheritance do in this game?**
   - It lets `Player` and `Ghost` share common fields and behavior from `GameEntity`.

4. **What is encapsulation?**
   - Keeping data private and using methods to access or modify it.

5. **Where is polymorphism used?**
   - Overridden methods in `Player` and `Ghost` show polymorphism.

6. **Why is `@Override` used?**
   - To tell Java that a method is being redefined from the parent class.

7. **How are pellets collected?**
   - When Pac-Man moves onto a `.` cell, the pellet is removed and score increases.

8. **How do ghosts move?**
   - They choose a valid random direction and move automatically.

9. **How is the leaderboard stored?**
   - In a text file using file handling.

10. **What happens if a ghost touches Pac-Man?**
    - The game ends immediately.

11. **How is the maze generated?**
    - A 2D array is filled, random walls are added, and a reachable path is kept open.

12. **What is the purpose of `LevelManager`?**
    - It provides different settings for each game level.

13. **How is the game beginner-friendly?**
    - The logic is split into small classes and simple methods.

14. **What is the use of exception handling here?**
    - It prevents the program from crashing on input or file errors.

15. **How is score calculated?**
    - Pellets add 10 points and power-ups add 50 points.

16. **What does the pause feature do?**
    - It temporarily stops the game until the player presses Enter.

17. **Why did you use collections?**
    - To store ghosts and leaderboard entries dynamically.

18. **What is the use of a countdown timer?**
    - It limits the number of turns in each level.

19. **Can this game be improved further?**
    - Yes, by adding better graphics, smarter ghosts, and more levels.

20. **What Java version do you recommend?**
    - Java 17 is recommended, though Java 11 or above works.

### Important Interview Questions

1. Why is console-based Java still useful for learning?
2. How does 2D array representation help in maze games?
3. Why is BFS used in maze generation?
4. What is the difference between inheritance and composition?
5. How would you make ghost movement smarter?
6. How can you store scores permanently without a database?
7. Why is encapsulation important in game development?
8. How would you convert this into a GUI project later?
9. Why is exception handling necessary in file-based applications?
10. How can the project be expanded to include more levels?

### Future Enhancement Ideas

- Add a real-time timer using multi-threading.
- Add more levels and harder ghosts.
- Add a lives system for Pac-Man.
- Add sound effects using audio files.
- Add a map editor.
- Add smarter ghost AI using pathfinding.
- Add an animated ASCII title screen.

## Notes for Submission

- This project uses only Core Java.
- No database, Spring Boot, JavaFX, Maven, Gradle, or external library is used.
- The code is intentionally simple so it can be explained easily in viva.
