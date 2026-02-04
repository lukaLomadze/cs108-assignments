import junit.framework.TestCase;

import java.util.*;

/*
  Unit test for Piece class -- starter shell.
 */
public class PieceTest extends TestCase {
	// You can create data to be used in the your
	// test cases like this. For each run of a test method,
	// a new PieceTest object is created and setUp() is called
	// automatically by JUnit.
	// For example, the code below sets up some
	// pyramid and s pieces in instance variables
	// that can be used in tests.
	private Piece pyr1, pyr2, pyr3, pyr4;
	private Piece s, sRotated;
	private Piece pL1;
	private Piece pL2;
	private Piece pS1;
	private Piece pS2;
	private Piece[] pS;
	protected void setUp() throws Exception {
		super.setUp();
		
		pyr1 = new Piece(Piece.PYRAMID_STR);
		pyr2 = pyr1.computeNextRotation();
		pyr3 = pyr2.computeNextRotation();
		pyr4 = pyr3.computeNextRotation();

		s = new Piece(Piece.S1_STR);
		sRotated = s.computeNextRotation();


		pL1=new Piece(Piece.L1_STR);
		pL2=new Piece(Piece.L2_STR);
		pS1=new Piece(Piece.S1_STR);
		pS2=new Piece(Piece.S2_STR);

		pS = Piece.getPieces();
	}
	
	// Here are some sample tests to get you started

	public void testSampleSize() {
		// Check size of pyr piece
		assertEquals(3, pyr1.getWidth());
		assertEquals(2, pyr1.getHeight());

		// Now try after rotation
		// Effectively we're testing size and rotation code here
		assertEquals(2, pyr2.getWidth());
		assertEquals(3, pyr2.getHeight());

		// Now try with some other piece, made a different way
		Piece l = new Piece(Piece.STICK_STR);
		assertEquals(1, l.getWidth());
		assertEquals(4, l.getHeight());
	}


	// Test the skirt returned by a few pieces
	public void testSampleSkirt() {
		// Note must use assertTrue(Arrays.equals(... as plain .equals does not work
		// right for arrays.
		assertTrue(Arrays.equals(new int[] {0, 0, 0}, pyr1.getSkirt()));
		//System.out.println(Arrays.toString(pyr3.getSkirt()));
		assertTrue(Arrays.equals(new int[] {1, 0, 1}, pyr3.getSkirt()));

		assertTrue(Arrays.equals(new int[] {0, 0, 1}, s.getSkirt()));
		assertTrue(Arrays.equals(new int[] {1, 0}, sRotated.getSkirt()));
	}







	public void  testSizes() {

		assertEquals(2, pL1.getWidth());
		assertEquals(3, pL1.getHeight());
		assertEquals(3, pS1.getWidth());
		assertEquals(2, pS1.getHeight());
	}
	public void  testSkirts() {
		assertTrue(Arrays.equals(new int[] {0, 0}, pL1.getSkirt()));
		assertTrue(Arrays.equals(new int[] {0, 0}, pL2.getSkirt()));
		assertTrue(Arrays.equals(new int[] {0, 0,1}, pS1.getSkirt()));
		assertTrue(Arrays.equals(new int[] {1, 0,0}, pS2.getSkirt()));
		//assertTrue(Arrays.equals(new int[] { 0,0}, pS[Piece.SQUARE].getSkirt()));
	}

	public void  testRotatedPieces() {
		Piece p1= pS[Piece.L1].fastRotation();
		Piece p2= pS[Piece.L1].computeNextRotation();
		assertEquals(p1, p2);
		assertTrue(Arrays.equals(new int[] {0, 0,0}, p1.getSkirt()));
		p1 = p1.fastRotation();
		p1 = p1.fastRotation();
		p1 = p1.fastRotation();
		assertEquals(p1, pS[Piece.L1]);
		assertTrue(Arrays.equals(p1.getBody(), pL1.getBody()));

		Piece p3= pS[Piece.S2].fastRotation();
		Piece p4= pS2.computeNextRotation();
		assertEquals(p3, p4);
		assertTrue(Arrays.equals(new int[] {0, 1},p3.getSkirt()));
		p4 = p3.fastRotation();
		assertEquals(p4, pS2);
		assertFalse(Arrays.equals(p3.getBody(), pS2.getBody()));
		Piece p5= pS[Piece.SQUARE].fastRotation();
		assertEquals(p5, pS[Piece.SQUARE] );
		assertTrue(Arrays.equals( p5.getSkirt(), pS[Piece.SQUARE] .getSkirt()));



	}

	public void  testEquals() {
		assertFalse(pL1.equals(null));
		assertFalse(pL1.equals(pyr1));
		assertFalse(pS[Piece.S2].equals(pS[Piece.S2].fastRotation()));
		assertTrue(pS[Piece.SQUARE].equals(pS[Piece.SQUARE].fastRotation()));
		assertFalse(pS1.equals(new ArrayList<Piece>()));
		assertFalse(pS[Piece.STICK].equals(new Piece("1 1")));
		assertFalse(pL1.equals(new Piece("0 0 1 0 2 0 0 1 1 1")));
		assertFalse(new Piece("0 0 0 1 1 0").equals(new Piece("0 1 1 0 2 0")));


	}



	
	
}
