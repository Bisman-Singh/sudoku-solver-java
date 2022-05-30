public class SudokuBoard {
    public static final int SIZE = 9;
    public static final int BOX = 3;
    public static final int EMPTY = 0;

    private final int[][] grid;
    private final boolean[][] given;

    public SudokuBoard() {
        grid = new int[SIZE][SIZE];
        given = new boolean[SIZE][SIZE];
    }

    public SudokuBoard(int[][] initial) {
        this();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                grid[r][c] = initial[r][c];
                given[r][c] = initial[r][c] != EMPTY;
            }
        }
    }

    public SudokuBoard copy() {
        SudokuBoard b = new SudokuBoard();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                b.grid[r][c] = grid[r][c];
                b.given[r][c] = given[r][c];
            }
        }
        return b;
    }

    public int get(int row, int col) { return grid[row][col]; }
    public void set(int row, int col, int val) { grid[row][col] = val; }
    public boolean isGiven(int row, int col) { return given[row][col]; }
    public void markGiven(int row, int col) { given[row][col] = true; }

    public boolean isValid(int row, int col, int num) {
        for (int c = 0; c < SIZE; c++) {
            if (grid[row][c] == num) return false;
        }
        for (int r = 0; r < SIZE; r++) {
            if (grid[r][col] == num) return false;
        }
        int boxR = (row / BOX) * BOX, boxC = (col / BOX) * BOX;
        for (int r = boxR; r < boxR + BOX; r++) {
            for (int c = boxC; c < boxC + BOX; c++) {
                if (grid[r][c] == num) return false;
            }
        }
        return true;
    }

    public boolean isBoardValid() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (grid[r][c] != EMPTY) {
                    int val = grid[r][c];
                    grid[r][c] = EMPTY;
                    if (!isValid(r, c, val)) {
                        grid[r][c] = val;
                        return false;
                    }
                    grid[r][c] = val;
                }
            }
        }
        return true;
    }

    public boolean isSolved() {
        for (int r = 0; r < SIZE; r++)
            for (int c = 0; c < SIZE; c++)
                if (grid[r][c] == EMPTY) return false;
        return isBoardValid();
    }

    public int countEmpty() {
        int count = 0;
        for (int r = 0; r < SIZE; r++)
            for (int c = 0; c < SIZE; c++)
                if (grid[r][c] == EMPTY) count++;
        return count;
    }

    private static final String RESET = "\u001B[0m";
    private static final String CYAN = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String DIM = "\u001B[2m";

    public String prettyPrint() {
        var sb = new StringBuilder();
        sb.append(DIM).append("    1 2 3   4 5 6   7 8 9").append(RESET).append('\n');
        sb.append(DIM).append("  ┌───────┬───────┬───────┐").append(RESET).append('\n');

        for (int r = 0; r < SIZE; r++) {
            if (r > 0 && r % BOX == 0) {
                sb.append(DIM).append("  ├───────┼───────┼───────┤").append(RESET).append('\n');
            }
            sb.append(DIM).append((r + 1) + " │").append(RESET);
            for (int c = 0; c < SIZE; c++) {
                if (c > 0 && c % BOX == 0) {
                    sb.append(DIM).append(" │").append(RESET);
                }
                sb.append(' ');
                if (grid[r][c] == EMPTY) {
                    sb.append(DIM).append('.').append(RESET);
                } else if (given[r][c]) {
                    sb.append(CYAN).append(grid[r][c]).append(RESET);
                } else {
                    sb.append(YELLOW).append(grid[r][c]).append(RESET);
                }
            }
            sb.append(DIM).append(" │").append(RESET).append('\n');
        }
        sb.append(DIM).append("  └───────┴───────┴───────┘").append(RESET);
        return sb.toString();
    }

    public String toPlainString() {
        var sb = new StringBuilder();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                sb.append(grid[r][c]);
                if (c < SIZE - 1) sb.append(' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public static SudokuBoard parse(String input) {
        int[][] grid = new int[SIZE][SIZE];
        String[] tokens = input.trim().split("[\\s,;]+");
        if (tokens.length < SIZE * SIZE) {
            throw new IllegalArgumentException("Need 81 numbers, got " + tokens.length);
        }
        for (int i = 0; i < SIZE * SIZE; i++) {
            int val = Integer.parseInt(tokens[i]);
            if (val < 0 || val > 9) throw new IllegalArgumentException("Values must be 0-9, got " + val);
            grid[i / SIZE][i % SIZE] = val;
        }
        return new SudokuBoard(grid);
    }
}
