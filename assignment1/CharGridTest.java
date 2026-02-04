
// Test cases for CharGrid -- a few basic tests are provided.

import junit.framework.TestCase;

public class CharGridTest extends TestCase {
	
	public void testCharArea1() {
		char[][] grid = new char[][] {
				{'a', 'y', ' '},
				{'x', 'a', 'z'},
			};
		
		
		CharGrid cg = new CharGrid(grid);
				
		assertEquals(4, cg.charArea('a'));
		assertEquals(1, cg.charArea('z'));
	}
	
	
	public void testCharArea2() {
		char[][] grid = new char[][] {
				{'c', 'a', ' '},
				{'b', ' ', 'b'},
				{' ', ' ', 'a'}
			};
		
		CharGrid cg = new CharGrid(grid);
		
		assertEquals(6, cg.charArea('a'));
		assertEquals(3, cg.charArea('b'));
		assertEquals(1, cg.charArea('c'));
		assertEquals(0, cg.charArea('z'));
	}
	public void testCharArea3() {
		char[][] grid = new char[0][0] ;

		CharGrid cg = new CharGrid(grid);

		assertEquals(0, cg.charArea('a'));

	}
	public void testCharArea4() {
		char[][] grid = new char[][]{{'a', 'b', 'c'}} ;

		CharGrid cg = new CharGrid(grid);

		assertEquals(1, cg.charArea('a'));
		assertEquals(0, cg.charArea(' '));

	}





	public void testCountPlus1() {

		char[][] grid = new char[][] {
				{'a', 'y', ' '},
				{'x', 'a', 'z'},
				{'x', 'a', 'z'},
				{'x', 'a', 'z'},
				{'x', 'a', 'z'},
				{'x', 'a', 'z'},
				{'x', 'a', 'z'},
				{'x', 'a', 'z'},
				{'x', 'a', 'z'},
				{'x', 'a', 'z'}
		};
		CharGrid cg = new CharGrid(grid);
		assertEquals(0,cg.countPlus() );
		assertEquals(9, cg.charArea('z'));
		assertEquals(1, cg.charArea(' '));

	}
	public void testCountPlus2() {

		char[][] grid = new char[][] {
				{'a', 'y', ' '},
				{'x', 'a', 'z'}

		};
		CharGrid cg = new CharGrid(grid);
		assertEquals(0,cg.countPlus() );
	}
	public void testCountPlus3() {
		char[][] grid = new char[0][0];
		CharGrid cg = new CharGrid(grid);
		assertEquals(0,cg.countPlus() );
	}
	public void testCountPlus4() {
		char[][] grid = new char[1][5];
		CharGrid cg = new CharGrid(grid);
		assertEquals(0,cg.countPlus() );
	}
	public void testCountPlus5() {
		char[][] grid = { {'p', 'p', 'p'},
							{'p', 'p', 'p'},
							{'p', 'p', 'p'} };
		CharGrid charGrid = new CharGrid(grid);
		assertEquals(1, charGrid.countPlus());

	}
	public void testCountPlus6() {
		char[][] grid = {   {'p', 'p', 'p'},
							{'p', 'p', 'p'},
							{'p', 'p', 'p'},
							{'p', 'p', 'p'}
		};
		CharGrid charGrid = new CharGrid(grid);
		assertEquals(0, charGrid.countPlus());

	}

	public void testCountPlus7() {
		char[][] grid = {   {'p', 'p', 'p'},
							{'p', 'p', 'p'},
							{'p', 'p', 'p'},
							{'p', 'i', 'p'}
		};
		CharGrid charGrid = new CharGrid(grid);
		assertEquals(1, charGrid.countPlus());
		assertEquals(1, charGrid.charArea('i'));

	}
	public void testCountPlus8() {
		char[][] grid = {   {'p', '[', 'p'},
							{'p', 'p', 'o'},
							{'p', 'p', 'p'},
							{'p', 'p', 'p'},
							{'p', 'k', 'p'},
							{'p', 'p', 'p'},
							{'p', 'p', 'p'}
		};
		CharGrid charGrid = new CharGrid(grid);
		assertEquals(1, charGrid.countPlus());
		assertEquals(21, charGrid.charArea('p'));

	}
	public void testCountPlus9() {
		char[][] grid = {   {' ', ' ', 'p', ' ', ' ', 'p', ' ', ' ', ' '},
							{' ', ' ', 'p', ' ', 'p', 'p', 'p', 'x', ' '},
							{'p', 'p', 'p', 'p', 'p', 'p', 'x', 'x', 'x'},
							{' ', ' ', 'p', ' ', ' ', 'y', ' ', 'x', ' '},
							{' ', ' ', 'p', 'z', 'y', 'y', 'y', ' ', ' '},
							{'z', 'z', 'z', 'z', 'z', 'y', 'z', 'z', 'z'},
							{' ', ' ', 'x', 'z', ' ', 'y', ' ', ' ', ' '}
		};
		CharGrid charGrid = new CharGrid(grid);
		assertEquals(2, charGrid.countPlus());



	}
	
	
	
	
}
