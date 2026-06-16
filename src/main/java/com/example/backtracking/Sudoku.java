package com.example.backtracking;

import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;

public class Sudoku {

    public static boolean isSafe(int[][] grid, int row, int col, int num) {
        for (int i = 0; i < 9; i++) {
            if (grid[row][i] == num || grid[i][col] == num) {
                return false;
            }
        }
        int startRow = row - row % 3;
        int startCol = col - col % 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[startRow + i][startCol + j] == num) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isLegal(int[][] grid) {
        for (int i = 0; i < 9; i++) {
            if (!isUnique(grid[i])) {
                return false;
            }
            if (!isUnique(getColumn(grid, i))) {
                return false;
            }
        }

        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                if (!isUnique(getSubgrid(grid, i, j))) {
                    return false;
                }
            }
        }

        return true;
    }

    private static boolean isUnique(int[] values) {
        boolean[] seen = new boolean[10];
        for (int value : values) {
            if (value != 0) {
                if (seen[value]) {
                    return false;
                }
                seen[value] = true;
            }
        }
        return true;
    }

    private static int[] getColumn(int[][] grid, int col) {
        int[] column = new int[9];
        for (int i = 0; i < 9; i++) {
            column[i] = grid[i][col];
        }
        return column;
    }

    private static int[] getSubgrid(int[][] grid, int startRow, int startCol) {
        int[] subgrid = new int[9];
        int index = 0;
        for (int row = startRow; row < startRow + 3; row++) {
            for (int col = startCol; col < startCol + 3; col++) {
                subgrid[index++] = grid[row][col];
            }
        }
        return subgrid;
    }
    public static boolean solveSudoku(int[][] grid ) {
        if(!isLegal(grid)){
            return false;
        }
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (grid[i][j] == 0) {
                    for (int num = 1; num <= 9; num++) {
                        if (isSafe(grid, i, j, num)) {
                            grid[i][j] = num;
                            if (solveSudoku(grid)) {
                                return true;
                            }
                            grid[i][j] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public static void printGrid(int[][] grid) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                System.out.print(grid[row][col] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] grid = {
                {3, 0, 6, 5, 0, 8, 4, 0, 0},
                {5, 2, 0, 0, 0, 0, 0, 0, 0},
                {0, 8, 7, 0, 0, 0, 0, 3, 1},
                {0, 0, 3, 0, 1, 0, 0, 8, 0},
                {9, 0, 0, 8, 6, 3, 0, 0, 5},
                {0, 5, 0, 0, 9, 0, 6, 0, 0},
                {1, 3, 0, 0, 0, 0, 2, 5, 0},
                {0, 0, 0, 0, 0, 0, 0, 7, 4},
                {0, 0, 5, 2, 0, 6, 3, 0, 0}
        };
        int[][] g = {
                {0, 0, 0, 0, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 0, 9, 4, 0},
                {0, 0, 3, 0, 0, 0, 0, 0, 5},
                {0, 9, 2, 3, 0, 5, 0, 7, 4},
                {8, 4, 0, 0, 0, 0, 0, 0, 0},
                {0, 6, 7, 0, 9, 8, 0, 0, 0},
                {0, 0, 0, 7, 0, 6, 0, 0, 0},
                {0, 0, 0, 9, 0, 0, 0, 2, 0},
                {4, 0, 8, 5, 0, 0, 3, 6, 0}
        };
        if (solveSudoku(g)) {
            printGrid(g);
        } else {
            System.out.println("No solution exists.");
        }
    }
}
