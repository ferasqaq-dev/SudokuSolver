# Sudoku Puzzle Solver

A desktop application built in Java using JavaFX that allows users to play and solve Sudoku puzzles. The core solver utilizes a Backtracking algorithm to validate inputs and find solutions for any valid Sudoku grid configuration.

---

## Technical Overview

- **Algorithm:** Backtracking (with look-ahead validation) to efficiently explore branches and find solutions or prove illegality.
- **GUI Framework:** JavaFX for managing interactive fields, text formatting filters, and dynamic CSS styling transitions.
- **Data Ingestion:** Automatically parses standard multidimensional text-based array mappings out of structured local data files (`SudokuData.txt`).

---

## Features

- **Interactive Grid:** A responsive 9x9 grid layout separated visually into standard 3x3 colored blocks.
- **Input Restrictions:** Live text formatting restricts input boxes to accept integers between 1 and 9 only.
- **Instant Solver:** Evaluates rows, columns, and 3x3 sub-grids dynamically to either visualize the completed puzzle or flag an illegal board.
- **State Controls:** Includes options to restart the current puzzle state, revert individual steps, or check user answers against the algorithmic solution.

---

## Project Structure

- **`SudokuPuzzle.java`**: Configures the primary JavaFX stage window, application lifecycle, and resource assets.
- **`SudokuController.java`**: Links view elements, formats user input values, streams data configuration files, and manages action events.
- **`Sudoku.java`**: Implements the backtracking solver mechanics, safety evaluation boundaries, and validity checks.

---

## Setup and Requirements

1. Ensure Java Development Kit (JDK 11 or higher) and JavaFX dependencies are included in your runtime path environment.
2. Verify that `SudokuData.txt` is located in the appropriate path specified by your controller or adjust the file parsing string:
   ```java
   File f = new File("YOUR_LOCAL_PATH_TO\\SudokuData.txt");
   ```
