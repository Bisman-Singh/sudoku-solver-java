/**
 * 9x9 Sudoku solver using backtracking.
 * Author: Bisman Singh <bismanmadaan1@gmail.com>
 */
public class SudokuSolver {
    private static final int N = 9;

    public static boolean solve(int[][] grid) {
        int[] pos = findEmpty(grid);
        if (pos == null) return true;

        int r = pos[0], c = pos[1];
        for (int num = 1; num <= 9; num++) {
            if (isValid(grid, r, c, num)) {
                grid[r][c] = num;
                if (solve(grid)) return true;
                grid[r][c] = 0;
            }
        }
        return false;
    }

    private static int[] findEmpty(int[][] grid) {
        for (int r = 0; r < N; r++)
            for (int c = 0; c < N; c++)
                if (grid[r][c] == 0) return new int[]{r, c};
        return null;
    }

    private static boolean isValid(int[][] grid, int row, int col, int num) {
        for (int c = 0; c < N; c++) if (grid[row][c] == num) return false;
        for (int r = 0; r < N; r++) if (grid[r][col] == num) return false;
        int br = (row / 3) * 3, bc = (col / 3) * 3;
        for (int r = br; r < br + 3; r++)
            for (int c = bc; c < bc + 3; c++)
                if (grid[r][c] == num) return false;
        return true;
    }

    public static void print(int[][] grid) {
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                System.out.print(grid[r][c] == 0 ? "." : grid[r][c]);
                System.out.print((c + 1) % 3 == 0 && c < 8 ? " | " : " ");
            }
            System.out.println();
            if ((r + 1) % 3 == 0 && r < 8) System.out.println("------+-------+------");
        }
    }

    public static int[][] loadFromFile(String path) throws java.io.IOException {
        int[][] grid = new int[N][N];
        java.util.List<String> lines = java.nio.file.Files.readAllLines(java.nio.file.Paths.get(path));
        for (int r = 0; r < Math.min(N, lines.size()); r++) {
            String s = lines.get(r).replaceAll("\\s", "");
            for (int c = 0; c < Math.min(N, s.length()); c++) {
                char ch = s.charAt(c);
                grid[r][c] = (ch >= '1' && ch <= '9') ? ch - '0' : 0;
            }
        }
        return grid;
    }

    public static int[][] getBuiltIn() {
        return new int[][]{
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };
    }
}
