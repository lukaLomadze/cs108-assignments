import com.sun.org.apache.xpath.internal.operations.Bool;

import javax.swing.*;
import java.util.*;

/*
 * Encapsulates a Sudoku grid to be solved.
 * CS108 Stanford.
 */
public class Sudoku {
    // Provided grid data for main/testing
    // The instance variable strategy is up to you.

    // Provided easy 1 6 grid
    // (can paste this text into the GUI too)
    public static final int[][] easyGrid = Sudoku.stringsToGrid(
            "1 6 4 0 0 0 0 0 2",
            "2 0 0 4 0 3 9 1 0",
            "0 0 5 0 8 0 4 0 7",
            "0 9 0 0 0 6 5 0 0",
            "5 0 0 1 0 2 0 0 8",
            "0 0 8 9 0 0 0 3 0",
            "8 0 9 0 4 0 2 0 0",
            "0 7 3 5 0 9 0 0 1",
            "4 0 0 0 0 0 6 7 9");


    // Provided medium 5 3 grid
    public static final int[][] mediumGrid = Sudoku.stringsToGrid(
            "530070000",
            "600195000",
            "098000060",
            "800060003",
            "400803001",
            "700020006",
            "060000280",
            "000419005",
            "000080079");

    // Provided hard 3 7 grid
    // 1 solution this way, 6 solutions if the 7 is changed to 0
    public static final int[][] hardGrid = Sudoku.stringsToGrid(
            "3 7 0 0 0 0 0 8 0",
            "0 0 1 0 9 3 0 0 0",
            "0 4 0 7 8 0 0 0 3",
            "0 9 3 8 0 0 0 1 2",
            "0 0 0 0 4 0 0 0 0",
            "5 2 0 0 0 6 7 9 0",
            "6 0 0 0 2 1 0 4 0",
            "0 0 0 5 3 0 9 0 0",
            "0 3 0 0 0 0 0 5 1");


    public static final int SIZE = 9;  // size of the whole 9x9 puzzle
    public static final int PART = 3;  // size of each 3x3 part
    public static final int MAX_SOLUTIONS = 100;

    // Provided various static utility methods to
    // convert data formats to int[][] grid.

    /**
     * Returns a 2-d grid parsed from strings, one string per row.
     * The "..." is a Java 5 feature that essentially
     * makes "rows" a String[] array.
     * (provided utility)
     *
     * @param rows array of row strings
     * @return grid
     */
    public static int[][] stringsToGrid(String... rows) {
        int[][] result = new int[rows.length][];
        for (int row = 0; row < rows.length; row++) {
            result[row] = stringToInts(rows[row]);
        }
        return result;
    }


    /**
     * Given a single string containing 81 numbers, returns a 9x9 grid.
     * Skips all the non-numbers in the text.
     * (provided utility)
     *
     * @param text string of 81 numbers
     * @return grid
     */
    public static int[][] textToGrid(String text) {
        int[] nums = stringToInts(text);
        if (nums.length != SIZE * SIZE) throw new RuntimeException("Needed 81 numbers, but got:" + nums.length);
        int[][] result = new int[SIZE][SIZE];
        int count = 0;
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                result[row][col] = nums[count];
                count++;
            }
        }
        return result;
    }


    /**
     * Given a string containing digits, like "1 23 4",
     * returns an int[] of those digits {1 2 3 4}.
     * (provided utility)
     *
     * @param string string containing ints
     * @return array of ints
     */
    public static int[] stringToInts(String string) {
        int[] a = new int[string.length()];
        int found = 0;
        for (int i = 0; i < string.length(); i++) {
            if (Character.isDigit(string.charAt(i))) {
                a[found] = Integer.parseInt(string.substring(i, i + 1));
                found++;
            }
        }
        int[] result = new int[found];
        System.arraycopy(a, 0, result, 0, found);
        return result;
    }


    // Provided -- the deliverable main().
    // You can edit to do easier cases, but turn in
    // solving hardGrid.
    public static void main(String[] args) {
        Sudoku sudoku = new Sudoku(hardGrid);
        System.out.println(sudoku); // print the raw problem
        int count = sudoku.solve();
        System.out.println("solutions:" + count);
        System.out.println("elapsed:" + sudoku.getElapsed() + "ms");
        System.out.println(sudoku.getSolutionText());
    }


    private class Spot {
        private int row;
        private int col;
        private int value;
        private Spot[][] board;
        private HashSet<Integer> possibles;

        public Spot(int row, int col, int value, Spot[][] board) {
            this.row = row;
            this.col = col;
            this.value = value;
            this.board = board;
            this.possibles = new HashSet<>();
        }


        public void set(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }

        public int getPossiblesSize() {
            return possibles.size();
        }

        public HashSet<Integer> getPossibles() {
            possibles.clear();
            if (value != 0) {
                return possibles;
            }
            boolean[] poss = new boolean[SIZE + 1];

            for (int r = 0; r < SIZE; r++) {
                poss[board[r][col].getValue()] = true;
            }
            for (int c = 0; c < SIZE; c++) {
                poss[board[row][c].getValue()] = true;
            }

            int startRow = (row / PART) * PART;
            int startCol = (col / PART) * PART;
            for (int r = startRow; r < startRow + 3; r++) {
                for (int c = startCol; c < startCol + 3; c++) {
                    poss[board[r][c].getValue()] = true;
                }
            }
            for (int i = 1; i < poss.length; i++) {
                if (!poss[i]) {
                    possibles.add(i);
                }
            }
            return possibles;
        }
    }


    /**
     * Sets up based on the given ints.
     */
    private Spot[][] board;
    //private int[][] possSize;
    private ArrayList<Spot> freeSpots;
    private long startTime;
    private long endTime;
    //private ArrayList<int[][]> solutions;
    private int solutionCount = MAX_SOLUTIONS;
    private StringBuilder sb;
    private String solution;

    public Sudoku(int[][] ints) {
        board = new Spot[SIZE][SIZE];
        freeSpots = new ArrayList<>();
        sb = new StringBuilder();
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {

                board[row][col] = new Spot(row, col, ints[row][col], board);
                if (ints[row][col] == 0) freeSpots.add(board[row][col]);
            }
        }
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                board[row][col].getPossibles();
            }
        }
        if (!isValid()) throw new RuntimeException("Something went wrong");

    }

    public Sudoku(String text) {
        this(textToGrid(text));
    }


    /**
     * Solves the puzzle, invoking the underlying recursive search.
     */
    public int solve() {
        startTime = System.currentTimeMillis();
        freeSpots.sort((a, b) -> a.getPossiblesSize() - b.getPossiblesSize());
        solveRec(0);
        endTime = System.currentTimeMillis();
        return MAX_SOLUTIONS - solutionCount; // YOUR CODE HERE
    }


    private void solveRec(int ind) {
        if (ind == freeSpots.size()) {
            if (solutionCount == MAX_SOLUTIONS) {
                solution = toString();
            }
            solutionCount--;
            return;
        }
        if (solutionCount == 0) {
            return;
        }
        Spot spot = freeSpots.get(ind);
        HashSet<Integer> poss = spot.getPossibles();
        for (int i : poss) {
            spot.set(i);
            solveRec(ind + 1);
            spot.set(0);
        }
    }


    public String getSolutionText() {
        return solution;
    }


    public long getElapsed() {
        return endTime - startTime; // YOUR CODE HERE
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                sb.append(board[row][col].getValue() + " ");
            }
            sb.append("\n");
        }

        return sb.toString();
    }


    private boolean isValid() {
        for (int i = 0; i < SIZE; i++) {
            boolean[] foundRow = new boolean[SIZE + 1];
            boolean[] foundCol = new boolean[SIZE + 1];
            for (int j = 0; j < SIZE; j++) {
                int rowVal = board[i][j].getValue();
                int colVal = board[j][i].getValue();
                if (rowVal != 0) {
                    if (foundRow[rowVal]) {
                        return false;
                    }
                    foundRow[rowVal] = true;

                }
                if (colVal != 0) {
                    if (foundCol[colVal]) {
                        return false;
                    }
                    foundCol[colVal] = true;
                }
            }
        }

        for (int br = 0; br < SIZE; br += 3) {
            for (int bc = 0; bc < SIZE; bc += 3) {
                boolean[] found = new boolean[SIZE + 1];
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        int val = board[br + i][bc + j].getValue();
                        if (val != 0) {
                            if (found[val]) return false;
                            found[val] = true;
                        }
                    }
                }
            }
        }


        return true;
    }


}
