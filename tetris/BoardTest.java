import junit.framework.TestCase;
import org.junit.Test;


public class BoardTest extends TestCase {
	Board b, b1, b2;
	Piece pyr1, pyr2, pyr3, pyr4, s, sRotated;


    private Piece mirrorS1, mirrorS2;
    private Piece stick1, stick2;
    private Piece L1, L2, L3, L4, L5;
    private Piece mirrorL1, mirrorL2, mirrorL3, mirrorL4;
    private Piece square;

	
	protected void setUp() throws Exception {
		b = new Board(3, 6);
		b1 = new Board(10, 20);
        b2 = new Board(5, 15);
		pyr1 = new Piece(Piece.PYRAMID_STR);
		pyr2 = pyr1.computeNextRotation();
		pyr3 = pyr2.computeNextRotation();
		pyr4 = pyr3.computeNextRotation();

        s = new Piece(Piece.S1_STR);
        sRotated = s.computeNextRotation();

        mirrorS1 =  new Piece(Piece.S2_STR);
        mirrorS2 = mirrorS1.computeNextRotation();

        stick1 = new Piece(Piece.STICK_STR);
        stick2 = stick1.computeNextRotation();

        L1 = new Piece(Piece.L1_STR);
        L2 = L1.computeNextRotation();
        L3 = L2.computeNextRotation();
        L4 = L3.computeNextRotation();

        mirrorL1 = new Piece(Piece.L2_STR);
        mirrorL2 = mirrorL1.computeNextRotation();
        mirrorL3 = mirrorL2.computeNextRotation();
        mirrorL4 = mirrorL3.computeNextRotation();

        square = new Piece(Piece.SQUARE_STR);


		b.place(pyr1, 0, 0);
	}
	
	public void testSample1() {
		assertEquals(1, b.getColumnHeight(0));
		assertEquals(2, b.getColumnHeight(1));
		assertEquals(2, b.getMaxHeight());
		assertEquals(3, b.getRowWidth(0));
		assertEquals(1, b.getRowWidth(1));
		assertEquals(0, b.getRowWidth(2));
	}
	
	public void testSample2() {
		b.commit();
		int result = b.place(sRotated, 1, 1);
		assertEquals(Board.PLACE_OK, result);
		assertEquals(1, b.getColumnHeight(0));
		assertEquals(4, b.getColumnHeight(1));
		assertEquals(3, b.getColumnHeight(2));
		assertEquals(4, b.getMaxHeight());
	}
	



    public void test1(){
        assertEquals(3, b.getWidth());
        assertEquals(6, b.getHeight());
        assertEquals(10, b1.getWidth());
        assertEquals(20, b1.getHeight());
        assertEquals(0, b1.getMaxHeight());
        assertEquals(2, b.getMaxHeight());
        b.undo();
        assertEquals(0, b.getMaxHeight());

        b1.place(stick1, 0, 0);
        assertEquals(4, b1.getMaxHeight());
        b1.undo();
        assertEquals(0, b1.getMaxHeight());
        b1.place(stick2, 0, 0);
        assertEquals(1, b1.getMaxHeight());
        b1.commit();
        b1.place(stick1, 5, 0);
        assertEquals(4, b1.getMaxHeight());
        b1.commit();
        b1.place(square, 5, 4);
        assertEquals(6, b1.getMaxHeight());
        b1.commit();
    }

    public void test2(){
        assertEquals(0, b1.dropHeight(pyr1, 0));
        assertEquals(0, b1.dropHeight(pyr1, 7));

        b.commit();
        assertEquals(2, b.dropHeight(pyr1, 0));
        assertEquals(2, b.dropHeight(pyr3, 0));
        assertEquals(2, b.dropHeight(square, 0));
        assertEquals(2, b.dropHeight(square, 1));

        b1.place(stick1, 0, 2);
        b1.commit();
        assertEquals(6, b1.dropHeight(stick2, 0));
        assertEquals(6, b1.dropHeight(pyr1, 0));

        b2.place(stick1, 0, 0);
        b2.commit();
        assertEquals(4, b2.dropHeight(stick2, 0));
        assertEquals(0, b2.dropHeight(stick2, 1));

        assertEquals(2, b2.dropHeight(L3, 0));
        assertEquals(4, b2.dropHeight(L1, 0));

        b2.place(s, 2, 0);
        b2.commit();
        assertEquals(3, b2.dropHeight(sRotated, 0));
        assertEquals(1, b2.dropHeight(sRotated, 1));
        assertEquals(2, b2.dropHeight(sRotated, 2));
        assertEquals(4, b2.dropHeight(square, 0));


    }

    public void test3(){
        b1.place(stick1, 0, 0);
        assertEquals(4, b1.getColumnHeight(0));
        assertEquals(0, b1.getColumnHeight(1));
        assertEquals(1, b1.getRowWidth(0));
        assertEquals(1, b1.getRowWidth(3));
        assertTrue(b1.getGrid(0, 0));
        assertTrue(b1.getGrid(0, 3));
        assertFalse(b1.getGrid(1, 0));
        b1.undo();
        assertEquals(0, b1.getColumnHeight(0));
        assertEquals(0, b1.getRowWidth(0));
        assertFalse(b1.getGrid(0, 0));

        b.undo();
        assertEquals(0, b.getColumnHeight(0));
        assertEquals(0, b.getRowWidth(0));
        assertFalse(b.getGrid(1, 1));

    }


    public void test4(){
        b.commit();
        assertEquals(Board.PLACE_BAD, b.place(pyr1, 0, 0));
        b.undo();
        b.commit();
        assertEquals(Board.PLACE_OK, b.place(square, 0, 2));
        assertEquals(4, b.getMaxHeight());
        b.undo();

        b1.commit();
        assertEquals(Board.PLACE_OK, b1.place(stick1, 0, 0));
        assertEquals(4, b1.getMaxHeight());
        b1.commit();
        assertEquals(Board.PLACE_BAD, b1.place(square, 0, 2));
        b1.undo();
        assertEquals(Board.PLACE_OK, b1.place(square, 1, 0));
        assertEquals(4, b1.getMaxHeight());
        b1.commit();

        b2.commit();
        assertEquals(0, b2.getMaxHeight());
        assertEquals(Board.PLACE_OK, b2.place(pyr1, 0, 0));
        assertEquals(2, b2.getMaxHeight());
        assertEquals(3, b2.getRowWidth(0));
        b2.commit();
        assertEquals(Board.PLACE_ROW_FILLED, b2.place(mirrorS1, 2, 0));
        b2.undo();
        b2.commit();
        assertEquals(Board.PLACE_OUT_BOUNDS, b2.place(stick1, 5, 0));
        b2.commit();
        assertEquals(Board.PLACE_OUT_BOUNDS, b2.place(stick1, 0, 12));

    }

    public void test5(){
        b.commit();
        assertEquals(2, b.getMaxHeight());
        assertEquals(1, b.clearRows());
        assertEquals(1, b.getMaxHeight());

        b1.commit();
        b1.place(stick2, 0, 0);
        b1.commit();
        b1.place(stick2, 4, 0);
        b1.commit();
        b1.place(square, 8, 0);
        b1.commit();
        assertEquals(2, b1.getMaxHeight());
        assertEquals(1, b1.clearRows());
        assertEquals(1, b1.getMaxHeight());

        b2.commit();
        b2.place(stick1, 0, 0);
        b2.commit();
        b2.place(stick1, 1, 0);
        b2.commit();
        b2.place(stick1, 2, 0);
        b2.commit();
        b2.place(stick1, 3, 0);
        b2.commit();
        b2.place(stick1, 4, 0);
        b2.commit();
        assertEquals(5, b2.getRowWidth(0));
        assertEquals(5, b2.getRowWidth(3));
        assertEquals(4, b2.clearRows());
        assertEquals(0, b2.getMaxHeight());
        assertEquals(0, b2.getRowWidth(0));

        b.undo();
        b.commit();
        b.place(pyr1, 0, 0);
        b.commit();
        assertEquals(1, b.clearRows());
        assertEquals(1, b.getMaxHeight());
        assertEquals(1, b.getRowWidth(0));
        assertFalse(b.getGrid(0, 0));
        assertTrue(b.getGrid(1, 0));

        b2.commit();
        b2.place(square, 0, 0);
        b2.commit();
        b2.place(square, 2, 0);
        b2.commit();
        b2.place(stick1, 4, 0);
        b2.commit();
        assertEquals(2, b2.clearRows());
        assertEquals(2, b2.getMaxHeight());
        assertEquals(1, b2.getRowWidth(0));
    }
    public void test6(){
        b.commit();
        b.place(square, 0, 2);
        assertEquals(4, b.getMaxHeight());
        b.undo();
        assertEquals(2, b.getMaxHeight());
        assertFalse(b.getGrid(0, 2));
        b.commit();
        b.place(pyr1, 0, 0);
        b.undo();
        assertEquals(2, b.getMaxHeight());
        assertTrue(b.getGrid(1, 0));


        b1.commit();
        b1.place(stick1, 0, 0);
        assertEquals(4, b1.getMaxHeight());
        b1.undo();
        assertEquals(0, b1.getMaxHeight());
        assertEquals(0, b1.getRowWidth(0));
        b1.commit();
        b1.place(stick1, 0, 0);
        b1.undo();
        b1.undo();
        assertEquals(0, b1.getMaxHeight());


        b2.commit();
        b2.place(stick1, 0, 0);
        b2.commit();
        b2.place(stick1, 1, 0);
        b2.commit();
        b2.place(stick1, 2, 0);
        b2.commit();
        b2.place(stick1, 3, 0);
        b2.commit();
        b2.place(stick1, 4, 0);
        b2.commit();
        assertEquals(5, b2.getRowWidth(0));
        b2.clearRows();
        assertEquals(0, b2.getRowWidth(0));
        b2.undo();
        assertEquals(5, b2.getRowWidth(0));
        assertEquals(4, b2.getMaxHeight());
        b2.clearRows();
        assertEquals(0, b2.getRowWidth(0));

    }

    public void test7(){
        String str = b.toString();
        assertEquals('|', str.charAt(0));
        assertTrue(str.contains("+"));
        assertTrue(str.contains("|"));
        assertTrue(str.contains("-"));

        b2.commit();
        b2.place(stick1, 0, 0);
        String b2Stick = b2.toString();
        assertTrue(b2Stick.contains("+"));

        String lines[] = b2Stick.split("\n");
        assertEquals(16, lines.length);
        assertEquals("|     |", lines[0]);
        assertEquals("|+    |", lines[14]);
        assertEquals("-------", lines[15]);

        b.undo();
        String bEmpty = b.toString();
        assertFalse(bEmpty.contains("+"));

        b.commit();
        b.place(square, 0, 0);
        String bSquare = b.toString();
        assertTrue(bSquare.contains("|++ |"));
    }


}
