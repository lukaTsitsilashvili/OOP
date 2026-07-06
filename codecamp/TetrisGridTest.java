import junit.framework.TestCase;
import java.util.*;

public class TetrisGridTest extends TestCase {
	
	// Provided simple clearRows() test
	// width 2, height 3 grid
	public void testClear1() {
		boolean[][] before =
		{	
			{true, true, false, },
			{false, true, true, }
		};
		
		boolean[][] after =
		{	
			{true, false, false},
			{false, true, false}
		};
		
		TetrisGrid tetris = new TetrisGrid(before);
		tetris.clearRows();

		assertTrue( Arrays.deepEquals(after, tetris.getGrid()) );
	}

    public void testClear2() {
        boolean[][] before = {
                {true, true, true},
                {true, true, false},
                {true, true, false}
        };
        TetrisGrid tetris = new TetrisGrid(before);
        tetris.clearRows();

        boolean[][] after = {
                {true, false, false}, // Only the top-most partial block remains at the bottom
                {false, false, false},
                {false, false, false}
        };
        assertTrue( Arrays.deepEquals(after, tetris.getGrid()));
    }

    public void testClear3() {
        boolean[][] before = new boolean[10][20];
        for(int i = 0; i < 10; i++){
            before[i][0]=true;
            before[i][5]=true;
        }
        before[0][6] = true;

        TetrisGrid tetris = new TetrisGrid(before);
        tetris.clearRows();

        boolean[][] result = tetris.getGrid();
        assertTrue(result[0][4]);
        assertFalse(result[1][0]);
        assertFalse(result[1][5]);
    }
}
