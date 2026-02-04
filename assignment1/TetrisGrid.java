//
// TetrisGrid encapsulates a tetris board and has
// a clearRows() capability.

public class TetrisGrid {
	boolean[][] grid ;

	/**
	 * Constructs a new instance with the given grid.
	 * Does not make a copy.
	 * @param grid
	 */
	public TetrisGrid(boolean[][] grid) {
		this.grid = grid;
	}
	
	
	/**
	 * Does row-clearing on the grid (see handout).
	 */
	public void clearRows() {
		boolean[][] newGrid = new boolean[grid.length][grid[0].length];

		int h =0;

		for (int i = 0; i < grid[0].length; i++) {
			boolean isfull=true;
			for (int j = 0; j < grid.length; j++) {
				newGrid[j][h]=grid[j][i];
				isfull &= grid[j][i];
			}
			if(isfull){
				for (int j = 0; j < grid.length; j++) {
					newGrid[j][h]=false;
				}

			}else h++;
		}
		grid = newGrid;


	}
	
	/**
	 * Returns the internal 2d grid array.
	 * @return 2d grid array
	 */
	boolean[][] getGrid() {
		return grid; // YOUR CODE HERE
	}
}
