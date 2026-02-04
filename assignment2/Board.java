// Board.java

import java.util.Arrays;

/**
 * CS108 Tetris Board.
 * Represents a Tetris board -- essentially a 2-d grid
 * of booleans. Supports tetris pieces and row clearing.
 * Has an "undo" feature that allows clients to add and remove pieces efficiently.
 * Does not do any drawing or have any idea of pixels. Instead,
 * just represents the abstract 2-d board.
 */
public class Board {
    // Some ivars are stubbed out for you:
    private int width;
    private int height;
    private boolean[][] grid;
    private boolean DEBUG = true;
    boolean committed;
    private int[] maxHeights;
    private int[] maxWidths;
    private int totalHeight;

    private boolean[][] backUpGrid;
    private int[] backUpMaxHeights;
    private int[] backUpMaxWidths;
    private int backUpTotalHeight;


    // Here a few trivial methods are provided:

    /**
     * Creates an empty board of the given width and height
     * measured in blocks.
     */
    public Board(int width, int height) {
        this.width = width;
        this.height = height;
        grid = new boolean[width][height];
        committed = true;
        maxHeights = new int[width];
        maxWidths = new int[height];
        totalHeight = 0;
        backUpGrid = new boolean[width][height];
        backUpMaxHeights = new int[width];
        backUpMaxWidths = new int[height];
        backUpTotalHeight = 0;

    }


    /**
     * Returns the width of the board in blocks.
     */
    public int getWidth() {
        return width;
    }


    /**
     * Returns the height of the board in blocks.
     */
    public int getHeight() {
        return height;
    }


    /**
     * Returns the max column height present in the board.
     * For an empty board this is 0.
     */
    public int getMaxHeight() {
        return totalHeight; // YOUR CODE HERE
    }


    /**
     * Checks the board for internal consistency -- used
     * for debugging.
     */
    public void sanityCheck() {
        if (DEBUG) {
            StringBuilder s = new StringBuilder();
            s.append("Sanity Check: ");
            int maxHeight = 0;
            int[] cntX = new int[height];
            for (int i = 0; i < width; i++) {
                int cntY = 0;
                for (int j = 0; j < height; j++) {
                    if (grid[i][j]) {
                        cntX[j]++;
                        cntY = Math.max(cntY, j+1);
                    }
                }
                if (cntY != maxHeights[i]) s.append("heights are incorrect in cloumn " + i + "  "+ cntY +"  " + maxHeights[i]+" , ");
                maxHeight = Math.max(maxHeight, cntY);
            }
            for (int i = 0; i < height; i++) {
                if (maxWidths[i] != cntX[i]) {
                    s.append("widths are incorrect in row " + i + " , ");
                }
            }
            if (totalHeight != maxHeight) s.append("total height is incorrect" + totalHeight + " , " + maxHeight);

            if (!s.toString().equals("Sanity Check: ")) throw new RuntimeException(s.toString());
        }
    }

    /**
     * Given a piece and an x, returns the y
     * value where the piece would come to rest
     * if it were dropped straight down at that x.
     *
     * <p>
     * Implementation: use the skirt and the col heights
     * to compute this fast -- O(skirt length).
     */
    public int dropHeight(Piece piece, int x) {
        if (!inBounds(x, 0)) throw new IllegalArgumentException();
        //if(!inBounds(x + piece.getWidth(),0)) throw new IllegalArgumentException("x  + piece.getWidth() out of bounds");

        int maxY = -1;
        int[] skirt = piece.getSkirt();
        for (int i = 0; i < skirt.length; i++) {
            maxY = Math.max(maxY, maxHeights[x + i] - skirt[i]);
        }
        return maxY;
    }


    /**
     * Returns the height of the given column --
     * i.e. the y value of the highest block + 1.
     * The height is 0 if the column contains no blocks.
     */
    public int getColumnHeight(int x) {
        if (!inBounds(x, 0)) throw new IllegalArgumentException();
        return maxHeights[x]; // YOUR CODE HERE
    }



    /**
     * Returns the number of filled blocks in
     * the given row.
     */
    public int getRowWidth(int y) {
        if (!inBounds(0, y)) throw new IllegalArgumentException();
        return maxWidths[y]; // YOUR CODE HERE
    }


    /**
     * Returns true if the given block is filled in the board.
     * Blocks outside of the valid width/height area
     * always return true.
     */
    public boolean getGrid(int x, int y) {
        if (!inBounds(x, y)) throw new IllegalArgumentException();
        return grid[x][y]; // YOUR CODE HERE
    }


    public static final int PLACE_OK = 0;
    public static final int PLACE_ROW_FILLED = 1;
    public static final int PLACE_OUT_BOUNDS = 2;
    public static final int PLACE_BAD = 3;

    /**
     * Attempts to add the body of a piece to the board.
     * Copies the piece blocks into the board grid.
     * Returns PLACE_OK for a regular placement, or PLACE_ROW_FILLED
     * for a regular placement that causes at least one row to be filled.
     *
     * <p>Error cases:
     * A placement may fail in two ways. First, if part of the piece may falls out
     * of bounds of the board, PLACE_OUT_BOUNDS is returned.
     * Or the placement may collide with existing blocks in the grid
     * in which case PLACE_BAD is returned.
     * In both error cases, the board may be left in an invalid
     * state. The client can use undo(), to recover the valid, pre-place state.
     */
    public int place(Piece piece, int x, int y) {;

        if(!committed) throw new RuntimeException("commit board");
        backUpBoard();
        committed = false;
        int result = PLACE_OK;
        for (TPoint p : piece.getBody()) {
            if (!inBounds(x + p.x, y + p.y)) return PLACE_OUT_BOUNDS;
            if (grid[p.x + x][p.y + y]) return PLACE_BAD;
            grid[p.x + x][p.y + y] = true;
            maxHeights[x + p.x] = Math.max(maxHeights[x + p.x], p.y + y + 1);
            maxWidths[y + p.y]++;
            totalHeight = Math.max(totalHeight, maxHeights[x + p.x]);
            if (maxWidths[y + p.y] == width) result = PLACE_ROW_FILLED;
        }

        return result;
    }


    /**
     * Deletes rows that are filled all the way across, moving
     * things above down. Returns the number of rows cleared.
     */
    public int clearRows() {
        int rowsCleared = 0;
        if (committed) {
            committed = false;
            backUpBoard();
        }


        for(int i=0;i<width;i++) {
            maxHeights[i] = 0;
        }

        for (int i = 0; i < totalHeight; i++) {
            if (maxWidths[i] == width) {
                rowsCleared++;
            }
            else copyline(i, i - rowsCleared);
        }

        for (int i = totalHeight - rowsCleared; i < totalHeight; i++) {
            for (int j = 0; j < width; j++) {
                grid[j][i] = false;
            }
            maxWidths[i] = 0;
        }

        totalHeight -= rowsCleared;
        sanityCheck();
        return rowsCleared;
    }


    /**
     * Reverts the board to its state before up to one place
     * and one clearRows();
     * If the conditions for undo() are not met, such as
     * calling undo() twice in a row, then the second undo() does nothing.
     * See the overview docs.
     */
    public void undo() {

        if (!committed) {
            swapBoard();
            commit();
        }
        sanityCheck();
    }

    /**
     * Puts the board in the committed state.
     */
    public void commit() {
        committed = true;
    }


    /*
     Renders the board state as a big String, suitable for printing.
     This is the sort of print-obj-state utility that can help see complex
     state change over time.
     (provided debugging utility)
     */
    public String toString() {
        StringBuilder buff = new StringBuilder();
        for (int y = height - 1; y >= 0; y--) {
            buff.append('|');
            for (int x = 0; x < width; x++) {
                if (getGrid(x, y)) buff.append('+');
                else buff.append(' ');
            }
            buff.append("|\n");
        }
        for (int x = 0; x < width + 2; x++) buff.append('-');
        return (buff.toString());
    }


    private boolean inBounds(int x, int y) {
        if (x < 0 || y < 0 || x >= width || y >= height) return false;
        return true;
    }

    private void backUpBoard() {
        backUpTotalHeight = totalHeight;
        System.arraycopy(maxHeights, 0, backUpMaxHeights, 0, width);
        System.arraycopy(maxWidths, 0, backUpMaxWidths, 0, height);
        for (int i = 0; i < width; i++) {
            System.arraycopy(grid[i], 0, backUpGrid[i], 0, grid[i].length);
        }


    }

    private void copyline(int from, int to) {
       // if (from == to) return;
        maxWidths[to] = maxWidths[from];
        for (int i = 0; i < width; i++) {

            grid[i][to] = grid[i][from];
            if(grid[i][to]) maxHeights[i] = Math.max(maxHeights[i], to+1);
        }
    }

    private void swapBoard() {
        int totalHeightTmp = totalHeight;
        totalHeight = backUpTotalHeight;
        backUpTotalHeight = totalHeightTmp;

        int[] widthsTmp = maxWidths;
        maxWidths = backUpMaxWidths;
        backUpMaxWidths = widthsTmp;

        int[] heightsTmp = maxHeights;
        maxHeights = backUpMaxHeights;
        backUpMaxHeights = heightsTmp;

        boolean[][] gridTmp = grid;
        grid = backUpGrid;
        backUpGrid = gridTmp;
    }


}


