import java.util.*;

public class SudokuGenerator {

    public enum Difficulty {
        EASY(40),
        MEDIUM(32),
        HARD(25);

        final int clues;
        Difficulty(int clues) { this.clues = clues; }
    }

    private final Random random = new Random();

    public SudokuBoard generate(Difficulty difficulty) {
        SudokuBoard board = generateFull();
        removeClues(board, SudokuBoard.SIZE * SudokuBoard.SIZE - difficulty.clues);
        return board;
    }

    private SudokuBoard generateFull() {
        SudokuBoard board = new SudokuBoard();
        fillBoard(board);
        return board;
    }

    private boolean fillBoard(SudokuBoard board) {
        for (int r = 0; r < SudokuBoard.SIZE; r++) {
            for (int c = 0; c < SudokuBoard.SIZE; c++) {
                if (board.get(r, c) == SudokuBoard.EMPTY) {
                    int[] nums = shuffledNumbers();
                    for (int num : nums) {
                        if (board.isValid(r, c, num)) {
                            board.set(r, c, num);
                            if (fillBoard(board)) return true;
                            board.set(r, c, SudokuBoard.EMPTY);
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private void removeClues(SudokuBoard board, int toRemove) {
        List<int[]> cells = new ArrayList<>();
        for (int r = 0; r < SudokuBoard.SIZE; r++)
            for (int c = 0; c < SudokuBoard.SIZE; c++)
                cells.add(new int[]{r, c});
        Collections.shuffle(cells, random);

        int removed = 0;
        for (int[] cell : cells) {
            if (removed >= toRemove) break;
            int r = cell[0], c = cell[1];
            int backup = board.get(r, c);
            board.set(r, c, SudokuBoard.EMPTY);

            if (hasUniqueSolution(board)) {
                removed++;
            } else {
                board.set(r, c, backup);
            }
        }

        for (int r = 0; r < SudokuBoard.SIZE; r++)
            for (int c = 0; c < SudokuBoard.SIZE; c++)
                if (board.get(r, c) != SudokuBoard.EMPTY)
                    board.markGiven(r, c);
    }

    private boolean hasUniqueSolution(SudokuBoard board) {
        int[] count = {0};
        SudokuBoard copy = board.copy();
        countSolutions(copy, count, 2);
        return count[0] == 1;
    }

    private void countSolutions(SudokuBoard board, int[] count, int limit) {
        if (count[0] >= limit) return;

        int[] cell = findEmpty(board);
        if (cell == null) {
            count[0]++;
            return;
        }

        int row = cell[0], col = cell[1];
        for (int num = 1; num <= SudokuBoard.SIZE; num++) {
            if (count[0] >= limit) return;
            if (board.isValid(row, col, num)) {
                board.set(row, col, num);
                countSolutions(board, count, limit);
                board.set(row, col, SudokuBoard.EMPTY);
            }
        }
    }

    private int[] findEmpty(SudokuBoard board) {
        for (int r = 0; r < SudokuBoard.SIZE; r++)
            for (int c = 0; c < SudokuBoard.SIZE; c++)
                if (board.get(r, c) == SudokuBoard.EMPTY)
                    return new int[]{r, c};
        return null;
    }

    private int[] shuffledNumbers() {
        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        for (int i = nums.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int tmp = nums[i];
            nums[i] = nums[j];
            nums[j] = tmp;
        }
        return nums;
    }
}
