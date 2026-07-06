import static org.junit.Assert.*;
import org.junit.Test;

import java.util.Arrays;
import java.util.HashSet;

public class SudokuTests {

    @Test
    public void test1(){
        Sudoku sudoku = new Sudoku(Sudoku.easyGrid);
        assertEquals(1, sudoku.solve());
        assertEquals("1 6 4 7 9 5 3 8 2\n" +
                "2 8 7 4 6 3 9 1 5\n" +
                "9 3 5 2 8 1 4 6 7\n" +
                "3 9 1 8 7 6 5 2 4\n" +
                "5 4 6 1 3 2 7 9 8\n" +
                "7 2 8 9 5 4 1 3 6\n" +
                "8 1 9 6 4 7 2 5 3\n" +
                "6 7 3 5 2 9 8 4 1\n" +
                "4 5 2 3 1 8 6 7 9\n", sudoku.getSolutionText());
    }

    @Test
    public void test2(){
        Sudoku sudoku = new Sudoku(Sudoku.hardGrid);
        assertEquals(1, sudoku.solve());
        assertEquals("3 7 5 1 6 2 4 8 9\n" +
                "8 6 1 4 9 3 5 2 7\n" +
                "2 4 9 7 8 5 1 6 3\n" +
                "4 9 3 8 5 7 6 1 2\n" +
                "7 1 6 2 4 9 8 3 5\n" +
                "5 2 8 3 1 6 7 9 4\n" +
                "6 5 7 9 2 1 3 4 8\n" +
                "1 8 2 5 3 4 9 7 6\n" +
                "9 3 4 6 7 8 2 5 1\n", sudoku.getSolutionText());
    }
    @Test
    public void test3(){
        Sudoku sudoku = new Sudoku(Sudoku.hardGrid);
        assertEquals(1, sudoku.solve());
        assertEquals("3 7 5 1 6 2 4 8 9\n" +
                "8 6 1 4 9 3 5 2 7\n" +
                "2 4 9 7 8 5 1 6 3\n" +
                "4 9 3 8 5 7 6 1 2\n" +
                "7 1 6 2 4 9 8 3 5\n" +
                "5 2 8 3 1 6 7 9 4\n" +
                "6 5 7 9 2 1 3 4 8\n" +
                "1 8 2 5 3 4 9 7 6\n" +
                "9 3 4 6 7 8 2 5 1\n", sudoku.getSolutionText());

    }

    @Test
    public void test4() {
        int[][] grid1 = Sudoku.stringsToGrid(
                "0 0 0 7 0 6 0 9 0",
                "0 6 3 5 0 2 0 0 0",
                "1 7 0 0 0 0 0 5 0",
                "0 0 0 0 0 5 0 8 0",
                "0 2 0 0 7 1 9 6 5",
                "0 0 0 6 0 4 3 0 0",
                "0 8 1 0 0 9 2 0 0",
                "2 5 0 0 0 0 8 0 0",
                "3 0 0 0 0 0 5 0 0");
        assertEquals(9, grid1.length);
        assertEquals(9, grid1[0].length);
        assertEquals(7, grid1[0][3]);
        assertEquals(6, grid1[1][1]);
        assertEquals(0, grid1[0][0]);

        int[][] grid2 = Sudoku.stringsToGrid(
                "0 5 8 1 0 7 6 0 9",
                "0 0 1 0 2 0 0 4 7",
                "6 0 4 0 9 5 0 0 0",
                "0 0 0 0 6 0 0 0 0",
                "7 6 9 2 0 3 0 1 0",
                "4 8 2 0 0 9 3 7 0",
                "0 2 0 0 0 0 7 5 4",
                "0 0 7 0 0 2 1 6 0",
                "0 4 3 0 7 0 9 0 2");
        int[][] expected2 = {
                {0, 5, 8, 1, 0, 7, 6, 0, 9},
                {0, 0, 1, 0, 2, 0, 0, 4, 7},
                {6, 0, 4, 0, 9, 5, 0, 0, 0}
        };
        assertArrayEquals(expected2[0], grid2[0]);
        assertArrayEquals(expected2[1], grid2[1]);
        assertArrayEquals(expected2[2], grid2[2]);
    }

    @Test
    public void test5(){
        String str1 = "";
        for(int i = 0; i < 81; i++) str1 += "0";
        int[][] expected1 = new int[9][9];
        assertTrue(Arrays.deepEquals(Sudoku.textToGrid(str1), expected1));

        String str2 = "014";
        for(int i = 0; i < 78; i++) str2 += "0";
        int[][] expected2 = new int[9][9];
        expected2[0][1] = 1;
        expected2[0][2] = 4;
        assertTrue(Arrays.deepEquals(Sudoku.textToGrid(str2), expected2));

        String str3 = "";
        for(int i = 0; i < 80; i++) str3 += "0";
        str3 += "7";
        int[][] expected3 = new int[9][9];
        for(int[] row : expected3) Arrays.fill(row, 0);
        expected3[8][8] = 7;
        assertTrue(Arrays.deepEquals(Sudoku.textToGrid(str3), expected3));
    }


    @Test
    public void test6(){
        int[] expected1 = {0, 1, 2, 3, 4, 5, 7, 5, 3};
        assertArrayEquals(expected1, Sudoku.stringToInts("0 1 2 3 4 5 7 5 3"));

        int[] expected2 = {1, 2, 3};
        assertArrayEquals(expected2, Sudoku.stringToInts("1bla2blu3"));

        int[] expected3 = {1, 2, 4, 8};
        assertArrayEquals(expected3, Sudoku.stringToInts("12 4bla     8"));

        assertEquals(0, Sudoku.stringToInts("").length);
        assertEquals(0, Sudoku.stringToInts("blabluble").length);
    }

    @Test
    public void test7(){
        int[][] grid1 = Sudoku.stringsToGrid(
                "0 0 0 0 0 0 2 4 0",
                "0 0 1 0 0 0 0 0 8",
                "0 0 8 0 0 0 0 0 0",
                "9 0 0 0 7 0 0 0 5",
                "0 1 4 6 0 0 7 0 0",
                "2 0 0 8 1 0 0 0 0",
                "0 0 0 7 0 0 9 0 0",
                "0 0 7 0 0 2 0 6 0",
                "0 6 0 0 8 9 0 1 0");
        Sudoku temp1 = new Sudoku(grid1);
        assertEquals(1, temp1.solve());
        assertTrue(temp1.getElapsed() < 100);
        assertNotNull(temp1.getSolutionText());

        int[][] grid2 = Sudoku.stringsToGrid(
                "5 1 8 0 2 0 0 9 0",
                "0 6 7 0 0 0 0 0 1",
                "9 0 0 0 0 0 0 5 0",
                "0 0 0 2 0 0 0 1 0",
                "7 0 0 8 0 0 0 0 0",
                "0 0 0 5 0 3 0 0 7",
                "0 0 9 0 0 0 6 0 0",
                "2 7 0 0 0 0 0 8 0",
                "0 0 0 0 4 6 0 0 3");
        Sudoku temp2 = new Sudoku(grid2);
        assertEquals(1, temp2.solve());
        assertTrue(temp2.getElapsed() < 100);
        assertNotNull(temp2.getSolutionText());
    }

    @Test
    public void test8(){
        String [] temp = new String[3];
        Sudoku.main(temp);
    }
}
