import junit.framework.TestCase;

import java.util.Arrays;


public class BoardTest extends TestCase {
	Board b;
	Piece pyr1, pyr2, pyr3, pyr4, s, sRotated;

	private Board b1, b2,b3;
	private Piece[] pS;
	// This shows how to build things in setUp() to re-use
	// across tests.


	// In this case, setUp() makes shapes,
	// and also a 3X6 board, with pyr placed at the bottom,
	// ready to be used by tests.

	protected void setUp() throws Exception {
		b = new Board(3, 6);
		pyr1 = new Piece(Piece.PYRAMID_STR);
		pyr2 = pyr1.computeNextRotation();
		pyr3 = pyr2.computeNextRotation();
		pyr4 = pyr3.computeNextRotation();

		s = new Piece(Piece.S1_STR);
		sRotated = s.computeNextRotation();

		b.place(pyr1, 0, 0);
		b1 = new Board(9,10);
		b2 = new Board(10,20);
		pS = Piece.getPieces();
	}


	// Check the basic width/height/max after the one placement
	public void testSample1() {
		assertEquals(1, b.getColumnHeight(0));
		assertEquals(2, b.getColumnHeight(1));
		assertEquals(2, b.getMaxHeight());
		assertEquals(3, b.getRowWidth(0));
		assertEquals(1, b.getRowWidth(1));
		assertEquals(0, b.getRowWidth(2));
	}

	// Place sRotated into the board, then check some measures
	public void testSample2() {
		b.commit();
		int result = b.place(sRotated, 1, 1);

		assertEquals(Board.PLACE_OK, result);
		assertEquals(1, b.getColumnHeight(0));
		assertEquals(4, b.getColumnHeight(1));
		assertEquals(3, b.getColumnHeight(2));
		assertEquals(4, b.getMaxHeight());

	}

	// Makre  more tests, by putting together longer series of
	// place, clearRows, undo, place ... checking a few col/row/max
	// numbers that the board looks right after the operations.



	public void testBoard1(){
		b1.commit();
		b1.place(pS[Piece.STICK], 0,0);
		assertEquals(4, b1.getColumnHeight(0));
		b1.commit();
		b1.place(pS[Piece.L1], 1,0);
		b1.commit();
		b1.place(pS[Piece.S2], 2,0);
		assertEquals(2, b1.getColumnHeight(2));
		assertEquals(4, b1.getMaxHeight());
		assertEquals(5, b1.getRowWidth(0));
		b1.commit();
		int res = b1.place(pS[Piece.STICK], 4,0);
		assertEquals(Board.PLACE_BAD, res);
		b1.undo();
		int res2 = b1.place(pS[Piece.STICK], 5,0);
		assertEquals(Board.PLACE_OK, res2);
		assertEquals(3, b1.getRowWidth(2));
		b1.undo();
		assertEquals(1, b1.getRowWidth(3));
		int res3 = b1.place(pS[Piece.STICK], 5,0);
		assertEquals(Board.PLACE_OK, res3);
		b1.commit();
		b1.place(pS[Piece.SQUARE], 6,0);
		b1.commit();
		int res4 =b1.place(pS[Piece.SQUARE], 7,0);
		assertEquals(Board.PLACE_BAD, res4);
		b1.undo();
		int res5 = b1.place(pS[Piece.STICK], 8,0);
		assertEquals(Board.PLACE_ROW_FILLED, res5);
		b1.commit();
		b1.place(pS[Piece.PYRAMID].fastRotation(), 3,1);
		b1.commit();
		b1.clearRows();
		assertEquals(2, b1.getColumnHeight(0));
		assertEquals(2, b1.getMaxHeight());
		assertEquals(6, b1.getRowWidth(0));
		b1.undo();
		assertEquals(4, b1.getMaxHeight());
		assertEquals(3, b1.getColumnHeight(3));
		b1.undo();
		assertEquals(4, b1.getMaxHeight());
		assertEquals(3, b1.getColumnHeight(3));
		b1.clearRows();
		b1.commit();
	}

	public void testBoard2(){
		assertEquals(10, b2.getWidth());
		assertEquals(20, b2.getHeight());
		assertEquals(0, b2.dropHeight(pS[Piece.SQUARE], 0));
		assertEquals(0, b2.dropHeight(pS[Piece.PYRAMID], 2));
		assertEquals(0, b2.dropHeight(pS[Piece.S2], 5));
		b2.commit();
		b2.place(pS[Piece.SQUARE], 0, 0);
		b2.commit();
		b2.place(pS[Piece.STICK].fastRotation(), 2, 0);
		b2.commit();
		b2.place(pS[Piece.PYRAMID], 6, 0);

		b2.commit();
		assertEquals(9, b2.getRowWidth(0));
		assertEquals(1, b2.getColumnHeight(2));
		assertEquals(2, b2.getMaxHeight());

		int h2 = b2.dropHeight(pS[Piece.SQUARE], 0);
		assertEquals(2, h2);
		b2.place(pS[Piece.SQUARE], 0, h2);
		String beforUndo = b2.toString();
		b2.commit();


		int res = b2.place(pS[Piece.L2], 9, 0);
		assertEquals(Board.PLACE_OUT_BOUNDS, res);
		b2.undo();
		String AfterUndo = b2.toString();
		assertTrue(beforUndo.equals(AfterUndo));
		int h3 = b2.dropHeight(pS[Piece.PYRAMID].fastRotation(), 8);
		assertEquals(0,h3);
		b1.commit();
		b2.place(pS[Piece.PYRAMID].fastRotation(), 8, h3);

		assertEquals(10, b2.getRowWidth(0));
		b2.clearRows();
		b2.commit();
		assertEquals(5, b2.getRowWidth(0));
		assertEquals(1, b2.dropHeight(pS[Piece.PYRAMID].fastRotation().fastRotation().fastRotation(),8));
	}

}
