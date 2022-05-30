import java.io.IOException;

/**
 * Sudoku solver - loads from file or uses built-in puzzle.
 * Author: Bisman Singh <bismanmadaan1@gmail.com>
 */
public class Main {
    public static void main(String[] args) {
        int[][] grid;
        if (args.length > 0) {
            try {
                grid = SudokuSolver.loadFromFile(args[0]);
            } catch (IOException e) {
                System.err.println("Error: " + e.getMessage());
                return;
            }
        } else {
            grid = SudokuSolver.getBuiltIn();
        }

        System.out.println("Puzzle:");
        SudokuSolver.print(grid);
        System.out.println();

        if (SudokuSolver.solve(grid)) {
            System.out.println("Solved:");
            SudokuSolver.print(grid);
        } else {
            System.out.println("No solution.");
        }
    }
}
