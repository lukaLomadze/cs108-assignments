// HW1 2-d array Problems
// CharGrid encapsulates a 2-d grid of chars and supports
// a few operations on the grid.

public class CharGrid {
	private char[][] grid;

	/**
	 * Constructs a new CharGrid with the given grid.
	 * Does not make a copy.
	 * @param grid
	 */
	public CharGrid(char[][] grid) {
		this.grid = grid;
	}
	
	/**
	 * Returns the area for the given char in the grid. (see handout).
	 * @param ch char to look for
	 * @return area for given char
	 */
	public int charArea(char ch) {
		int minX=Integer.MAX_VALUE, minY= Integer.MAX_VALUE, maxX=Integer.MIN_VALUE, maxY=Integer.MIN_VALUE;
		boolean f = false;
		int area = 0;
		for(int i=0;i<grid.length;i++) {
			for(int j=0;j<grid[0].length;j++) {

				if(grid[i][j] == ch) {
					f=true;
					minX= Math.min(minX, i);
					minY= Math.min(minY, j);
					maxX= Math.max(maxX, i);
					maxY= Math.max(maxY, j);

				}
			}
		}
		if(f) {
			area = (maxX-minX +1) * (maxY-minY+1);
		}

		return area;
	}
	
	/**
	 * Returns the count of '+' figures in the grid (see handout).
	 * @return number of + in grid
	 */
	public int countPlus()
	{
		int count = 0;
		for(int i=0;i<grid.length;i++) {
			for(int j=0;j<grid[0].length;j++) {
				if(isPlus(i,j))count++;

			}
		}



		return count;
	}

	private boolean isPlus(int x, int y) {
		boolean b = true;
		int len = armLen(x,y,1 ,0 );
		if(len <2)return false;
		b &= len == armLen(x,y,0 ,1 );
		b &= len == armLen(x,y,0 ,-1 );
		b &= len == armLen(x,y,-1 ,0 );
		return b;

	}
	private int armLen(int x, int y, int dx, int dy) {
		int count = 0;
		char c = grid[x][y];
		while(inBounds(x,y) && grid[x][y] == c) {
			count++;
			x+=dx;
			y+=dy;
		}
		return count ;

	}

	private boolean inBounds(int x, int y) {

		return x >= 0 && x < grid.length && y >= 0 && y < grid[0].length;
	}

	
}
