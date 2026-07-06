import junit.framework.TestCase;
import junit.framework.TestResult;

import java.util.*;
import org.junit.jupiter.api.Assertions;

/*
  Unit test for Piece class -- starter shell.
 */
public class PieceTest extends TestCase {

	private Piece pyr1, pyr2, pyr3, pyr4;
	private Piece s, sRotated;

    private Piece mirrorS1, mirrorS2;
    private Piece stick1, stick2;
    private Piece L1, L2, L3, L4, L5;
    private Piece mirrorL1, mirrorL2, mirrorL3, mirrorL4;
    private Piece square;


    private Piece[] pieces;


	protected void setUp() throws Exception {
		super.setUp();
		pieces = Piece.getPieces();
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
	}
	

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
	
	
	public void testSampleSkirt() {

		assertTrue(Arrays.equals(new int[] {0, 0, 0}, pyr1.getSkirt()));
		assertTrue(Arrays.equals(new int[] {1, 0, 1}, pyr3.getSkirt()));
		
		assertTrue(Arrays.equals(new int[] {0, 0, 1}, s.getSkirt()));
		assertTrue(Arrays.equals(new int[] {1, 0}, sRotated.getSkirt()));
	}


   public void test1(){
       assertEquals(3, pyr1.getWidth());
       assertEquals(2, pyr2.getWidth());
       assertEquals(3, pyr3.getWidth());
       assertEquals(2, pyr4.getWidth());
       assertEquals(3, pyr4.computeNextRotation().getWidth());


       assertEquals(3, s.getWidth());
       assertEquals(2, sRotated.getWidth());
       assertEquals(3, sRotated.computeNextRotation().getWidth());


       assertEquals(3, mirrorS1.getWidth());
       assertEquals(2, mirrorS2.getWidth());
       assertEquals(3, mirrorS2.computeNextRotation().getWidth());


       assertEquals(1, stick1.getWidth());
       assertEquals(4, stick2.getWidth());
       assertEquals(1, stick2.computeNextRotation().getWidth());


       assertEquals(2, L1.getWidth());
       assertEquals(3, L2.getWidth());
       assertEquals(2, L3.getWidth());
       assertEquals(3, L4.getWidth());
       assertEquals(2, L4.computeNextRotation().getWidth());

       assertEquals(2, mirrorL1.getWidth());
       assertEquals(3, mirrorL2.getWidth());
       assertEquals(2, mirrorL3.getWidth());
       assertEquals(3, mirrorL4.getWidth());
       assertEquals(2, mirrorL4.computeNextRotation().getWidth());

       assertEquals(2, square.getWidth());
       assertEquals(2, square.computeNextRotation().getWidth());

   }

   public void test2(){
       assertEquals(2, pyr1.getHeight());
       assertEquals(3, pyr2.getHeight());
       assertEquals(2, pyr3.getHeight());
       assertEquals(3, pyr4.getHeight());
       assertEquals(2, pyr4.computeNextRotation().getHeight());

       assertEquals(2, s.getHeight());
       assertEquals(3, sRotated.getHeight());
       assertEquals(2, sRotated.computeNextRotation().getHeight());

       assertEquals(2, mirrorS1.getHeight());
       assertEquals(3, mirrorS2.getHeight());
       assertEquals(2, mirrorS2.computeNextRotation().getHeight());

       assertEquals(4, stick1.getHeight());
       assertEquals(1, stick2.getHeight());
       assertEquals(4, stick2.computeNextRotation().getHeight());

       assertEquals(3, L1.getHeight());
       assertEquals(2, L2.getHeight());
       assertEquals(3, L3.getHeight());
       assertEquals(2, L4.getHeight());
       assertEquals(3, L4.computeNextRotation().getHeight());

       assertEquals(3, mirrorL1.getHeight());
       assertEquals(2, mirrorL2.getHeight());
       assertEquals(3, mirrorL3.getHeight());
       assertEquals(2, mirrorL4.getHeight());
       assertEquals(3, mirrorL4.computeNextRotation().getHeight());

       assertEquals(2, square.getHeight());
       assertEquals(2, square.computeNextRotation().getHeight());
   }
   public void test3(){
       Assertions.assertArrayEquals(new int[]{0, 0, 0}, pyr1.getSkirt());
       Assertions.assertArrayEquals(new int[]{1, 0}, pyr2.getSkirt());
       Assertions.assertArrayEquals(new int[]{1, 0, 1}, pyr3.getSkirt());
       Assertions.assertArrayEquals(new int[]{0, 1}, pyr4.getSkirt());
       Assertions.assertArrayEquals(new int[]{0, 0, 0}, pyr4.computeNextRotation().getSkirt());

       Assertions.assertArrayEquals(new int[]{0, 0, 1}, s.getSkirt());
       Assertions.assertArrayEquals(new int[]{1, 0}, sRotated.getSkirt());
       Assertions.assertArrayEquals(new int[]{0, 0, 1}, sRotated.computeNextRotation().getSkirt());

       Assertions.assertArrayEquals(new int[]{1, 0, 0}, mirrorS1.getSkirt());
       Assertions.assertArrayEquals(new int[]{0, 1}, mirrorS2.getSkirt());
       Assertions.assertArrayEquals(new int[]{1, 0, 0}, mirrorS2.computeNextRotation().getSkirt());

       Assertions.assertArrayEquals(new int[]{0}, stick1.getSkirt());
       Assertions.assertArrayEquals(new int[]{0, 0, 0, 0}, stick2.getSkirt());
       Assertions.assertArrayEquals(new int[]{0}, stick2.computeNextRotation().getSkirt());

       Assertions.assertArrayEquals(new int[]{0, 0}, L1.getSkirt());
       Assertions.assertArrayEquals(new int[]{0, 0, 0}, L2.getSkirt());
       Assertions.assertArrayEquals(new int[]{2, 0}, L3.getSkirt());
       Assertions.assertArrayEquals(new int[]{0, 1, 1}, L4.getSkirt());
       Assertions.assertArrayEquals(new int[]{0, 0}, L4.computeNextRotation().getSkirt());

       Assertions.assertArrayEquals(new int[]{0, 0}, mirrorL1.getSkirt());
       Assertions.assertArrayEquals(new int[]{1, 1, 0}, mirrorL2.getSkirt());
       Assertions.assertArrayEquals(new int[]{0, 2}, mirrorL3.getSkirt());
       Assertions.assertArrayEquals(new int[]{0, 0, 0}, mirrorL4.getSkirt());
       Assertions.assertArrayEquals(new int[]{0, 0}, mirrorL4.computeNextRotation().getSkirt());

       Assertions.assertArrayEquals(new int[]{0, 0}, square.getSkirt());
       Assertions.assertArrayEquals(new int[]{0, 0}, square.computeNextRotation().getSkirt());
   }

   public void test4(){
       assertTrue(pyr1.equals(new Piece("0 0  1 0  1 1  2 0")));
       assertTrue(square.equals(new Piece("0 0  0 1  1 0  1 1")));
       assertTrue(stick1.equals(new Piece("0 3  0 2  0 1  0 0")));
       assertTrue(s.equals(new Piece("2 1  1 1  1 0  0 0")));
       assertFalse(pyr1.equals(new Piece("0 0  1 0  2 0  3 0")));
       assertFalse(square.equals(new Piece("0 0  0 1  1 0  1 2")));
       assertFalse(L1.equals(new Piece("0 0  0 1  0 2  1 1")));
       assertFalse(stick1.equals(new Piece("0 0  0 1  0 2")));
       assertFalse(pyr1.equals(new Piece("0 0  1 0  1 1")));
       assertFalse(pyr2.equals(new Piece("0 0  1 1  2 7  0 0")));
       assertFalse(stick2.equals(new Piece("0 0  1 0  2 0  3 0  4 0")));
       assertFalse(pyr1.equals(pyr2));
       assertFalse(L1.equals(L2));
   }
   public void test5(){
       Piece tempPyr = pieces[Piece.PYRAMID];
       assertTrue(pyr2.equals(tempPyr.fastRotation()));
       assertTrue(pyr3.equals(tempPyr.fastRotation().fastRotation()));
       assertTrue(pyr4.equals(tempPyr.fastRotation().fastRotation().fastRotation()));
       assertTrue(pyr1.equals(tempPyr.fastRotation().fastRotation().fastRotation().fastRotation()));

       Piece tempStick = pieces[Piece.STICK];
       assertTrue(stick2.equals(tempStick.fastRotation()));
       assertTrue(stick1.equals(tempStick.fastRotation().fastRotation()));

       Piece tempL1 = pieces[Piece.L1];
       assertTrue(L2.equals(tempL1.fastRotation()));
       assertTrue(L3.equals(tempL1.fastRotation().fastRotation()));
       assertTrue(L4.equals(tempL1.fastRotation().fastRotation().fastRotation()));
       assertTrue(L1.equals(tempL1.fastRotation().fastRotation().fastRotation().fastRotation()));

       Piece tempL2 = pieces[Piece.L2];
       assertTrue(mirrorL2.equals(tempL2.fastRotation()));
       assertTrue(mirrorL3.equals(tempL2.fastRotation().fastRotation()));
       assertTrue(mirrorL4.equals(tempL2.fastRotation().fastRotation().fastRotation()));
       assertTrue(mirrorL1.equals(tempL2.fastRotation().fastRotation().fastRotation().fastRotation()));

       Piece tempS1 = pieces[Piece.S1];
       assertTrue(sRotated.equals(tempS1.fastRotation()));
       assertTrue(s.equals(tempS1.fastRotation().fastRotation()));

       Piece tempS2 = pieces[Piece.S2];
       assertTrue(mirrorS2.equals(tempS2.fastRotation()));
       assertTrue(mirrorS1.equals(tempS2.fastRotation().fastRotation()));

       Piece tempSquare = pieces[Piece.SQUARE];
       assertTrue(square.equals(tempSquare.fastRotation()));
   }
}
