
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
	}


    public void testCharArea3() {
        char[][] test3 = {
                {' ', 'y', ' ', 'k', 'x', 'ჭ', 'z'},
                {'y', 'y', 'y', ' ', 'x', ' ', ' '},
                {' ', 'y', ' ', 'x', 'x', 'x', 'x'},
                {'ჟ', ' ', 'პ', ' ', 'x', ' ', ' '},
                {'ჭ', 'a', 'b', ' ', 'x', 'ლ', 'd'}

        };
        CharGrid cg = new CharGrid(test3);
        assertEquals(1, cg.charArea('a'));
        assertEquals(1, cg.charArea('b'));
        assertEquals(20, cg.charArea('x'));
        assertEquals(30, cg.charArea('ჭ'));
    }

    public void testPlus1() {
       char[][] test1 = {{' ', ' ', 'p', ' ', ' '},
                        {' ', ' ', 'p', ' ', ' '},
                        {'p', 'p', 'p', 'p', 'p'}, // Center is at [2][2]
                        {' ', ' ', 'p', ' ', ' '},
                        {' ', ' ', 'p', ' ', ' '} } ;
       CharGrid cg = new CharGrid(test1);
       assertEquals(1, cg.countPlus());
    }

    public void testPlus2() {
        char[][] test2 = {
                {' ', 'y', ' ', ' ', 'p', ' ', ' '},
                {'y', 'y', 'y', ' ', 'x', ' ', ' '},
                {' ', 'y', 'k', 'x', 'x', 'x', 'p'},
                {'k', 'k', 'k', 'k', 'x', ' ', ' '},
                {' ', ' ', 'k', ' ', ' ', ' ', ' '}
        };
        CharGrid cg = new CharGrid(test2);
        assertEquals(2, cg.countPlus());
    }

    public void testPlus3() {
        char[][] test3 = {
                {' ', 'y', ' ', 'k', 'x', 'ჭ', 'z'},
                {'y', 'y', 'y', ' ', 'x', ' ', ' '},
                {' ', 'y', ' ', 'x', 'x', 'x', 'x'},
                {'ჟ', ' ', 'პ', ' ', 'x', ' ', ' '},
                {' ', 'a', 'b', ' ', 'x', 'ლ', 'd'}
        };
        CharGrid cg = new CharGrid(test3);
        assertEquals(1, cg.countPlus());
    }


    public void testPlus4(){
        char[][] test3 = {
                {'a', ' ', ' ', ' ', ' ', 'p', ' ', ' ', ' ', 'b'},
                {' ', ' ', ' ', 'p', 'p', 'p', 'p', 'p', 'b', 'b'},
                {' ', ' ', 'x', ' ', ' ', 'p', ' ', 'b', 'b', 'b'},
                {' ', 'x', 'x', 'x', ' ', 'p', ' ', ' ', 'b', 'b'},
                {' ', ' ', 'x', ' ', ' ', 'y', ' ', ' ', ' ', 'b'},
                {' ', ' ', ' ', ' ', 'y', 'y', 'y', ' ', ' ', ' '},
                {' ', ' ', ' ', ' ', ' ', 'y', ' ', 'p', ' ', ' '},
                {' ', ' ', ' ', ' ', ' ', ' ', 'p', 'p', 'p', ' '},
                {' ', ' ', ' ', ' ', ' ', ' ', ' ', 'p', ' ', ' '},
                {'z', 'z', 'z', 'z', 'z', 'z', 'z', 'z', 'z', 'z'}
        };
        CharGrid cg = new CharGrid(test3);
        assertEquals(4, cg.countPlus());
    }
	
	
}
