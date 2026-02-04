
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;
public class SudokuTest {

    @Test
    public  void testEasyPuzzle() {
        Sudoku s = new Sudoku(Sudoku.easyGrid);
        int n =s.solve();
        assertEquals(1,n);


        assertEquals( "1 6 4 7 9 5 3 8 2 \n" +
                                "2 8 7 4 6 3 9 1 5 \n" +
                                "9 3 5 2 8 1 4 6 7 \n" +
                                "3 9 1 8 7 6 5 2 4 \n" +
                                "5 4 6 1 3 2 7 9 8 \n" +
                                "7 2 8 9 5 4 1 3 6 \n" +
                                "8 1 9 6 4 7 2 5 3 \n" +
                                "6 7 3 5 2 9 8 4 1 \n" +
                                "4 5 2 3 1 8 6 7 9 \n",
                s.getSolutionText());
    }

    @Test
    public  void testMediumPuzzleAsString() {
        Sudoku s = new Sudoku("530070000600195000 098000060 800060003 400803001 700020006 060000280 000419005 000080079");
        int n =s.solve();
        assertEquals(1,n);
        assertNotEquals("",s.getSolutionText());

    }

    @Test
    public  void testHardPuzzle() {

        Sudoku s = new Sudoku(Sudoku.hardGrid);
        int n = s.solve();
        assertEquals(1,n);
        assertNotEquals("",s.getSolutionText());
        String ChangedHardGrid  = "3 0 0 0 0 0 0 8 0"+
        "0 0 1 0 9 3 0 0 0"+
                "0 4 0 7 8 0 0 0 3"+
                "0 9 3 8 0 0 0 1 2"+
                "0 0 0 0 4 0 0 0 0"+
                "5 2 0 0 0 6 7 9 0"+
                "6 0 0 0 2 1 0 4 0"+
                "0 0 0 5 3 0 9 0 0"+
                "0 3 0 0 0 0 0 5 1";

        s = new Sudoku(ChangedHardGrid);
        n = s.solve();
        assertEquals(6,n);
        assertNotEquals("",s.getSolutionText());

    }
    @Test
    public  void testSolvedPuzzle() {
        String sudo = "1 6 4 7 9 5 3 8 2 \n" +
                "2 8 7 4 6 3 9 1 5 \n" +
                "9 3 5 2 8 1 4 6 7 \n" +
                "3 9 1 8 7 6 5 2 4 \n" +
                "5 4 6 1 3 2 7 9 8 \n" +
                "7 2 8 9 5 4 1 3 6 \n" +
                "8 1 9 6 4 7 2 5 3 \n" +
                "6 7 3 5 2 9 8 4 1 \n" +
                "4 5 2 3 1 8 6 7 9 \n";
        Sudoku s = new Sudoku(sudo);
        int n = s.solve();
        assertEquals(1,n);
        assertEquals(sudo,s.getSolutionText());


    }

    @Test
    public  void testEmptyPuzzle() {
        Sudoku s = new Sudoku("000000000000000000000000000000000000000000000000000000000000000000000000000000000");
        int n = s.solve();
        assertEquals(100,n);
        assertNotEquals("",s.getSolutionText());
    }
    @Test
    public  void testOtherPuzzle() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            sb.append(i);
            for (int j = 0; j< 8; j++) {
                sb.append("0");
            }
        }
        Sudoku s = new Sudoku(sb.toString());
        int n = s.solve();
        assertEquals(100,n);
        assertNotEquals("",s.getSolutionText());
        assertTrue(s.getElapsed()>0);
    }
    @Test(expected= RuntimeException.class)
    public  void testInvalidPuzzle() {
        Sudoku s = new Sudoku("011000000000000000000000000000000000000000000000000000000000000000000000000000000");
    }
}
