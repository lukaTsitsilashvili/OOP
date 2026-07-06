import java.awt.event.ActionListener;
import java.util.*;

/*
 * Encapsulates a Sudoku grid to be solved.
 */
public class Sudoku {
	// Provided grid data for main/testing
	// The instance variable strategy is up to you.
	
	// Provided easy 1 6 grid
	// (can paste this text into the GUI too)
	public static final int[][] easyGrid = Sudoku.stringsToGrid(
	"1 6 4 0 0 0 0 0 2",
	"2 0 0 4 0 3 9 1 0",
	"0 0 5 0 8 0 4 0 7",
	"0 9 0 0 0 6 5 0 0",
	"5 0 0 1 0 2 0 0 8",
	"0 0 8 9 0 0 0 3 0",
	"8 0 9 0 4 0 2 0 0",
	"0 7 3 5 0 9 0 0 1",
	"4 0 0 0 0 0 6 7 9");
	

	// Provided medium 5 3 grid
	public static final int[][] mediumGrid = Sudoku.stringsToGrid(
	 "530070000",
	 "600195000",
	 "098000060",
	 "800060003",
	 "400803001",
	 "700020006",
	 "060000280",
	 "000419005",
	 "000080079");
	
	// Provided hard 3 7 grid
	// 1 solution this way, 6 solutions if the 7 is changed to 0
	public static final int[][] hardGrid = Sudoku.stringsToGrid(
	"3 7 0 0 0 0 0 8 0",
	"0 0 1 0 9 3 0 0 0",
	"0 4 0 7 8 0 0 0 3",
	"0 9 3 8 0 0 0 1 2",
	"0 0 0 0 4 0 0 0 0",
	"5 2 0 0 0 6 7 9 0",
	"6 0 0 0 2 1 0 4 0",
	"0 0 0 5 3 0 9 0 0",
	"0 3 0 0 0 0 0 5 1");
	
	
	public static final int SIZE = 9;  // size of the whole 9x9 puzzle
	public static final int PART = 3;  // size of each 3x3 part
	public static final int MAX_SOLUTIONS = 100;
	
	// Provided various static utility methods to
	// convert data formats to int[][] grid.


    private int[][] board;


    /**
     * inner class of Sudoku.
     * represents one cell of the board.
     */
    public class Spot implements Comparable<Spot> {
        private int r;
        private int c;

        public Spot(int r, int c) {
            this.r = r;
            this.c = c;
        }


        public void set(int val){
            board[r][c] = val;
        }

        public int get(){
            return board[r][c];
        }

        /**
         * Returns all valid values that can be placed in the spot.
         * @return HashSet of valid integers
         */
        public HashSet<Integer> validValues(){
            HashSet<Integer> res = new HashSet<>();

            for(int i=1; i<10; i++){
                res.add(i);
            }

            for(int i = 0; i<SIZE; i++){
                res.remove(board[r][i]);
                res.remove(board[i][c]);
            }

            int startR = (r/PART)* PART;
            int startC = (c/PART)* PART;

            for(int i = startR; i < startR+PART; i++){
                for(int j = startC; j < startC+PART; j++){
                    res.remove(board[i][j]);
                }
            }

            return res;
        }

        /**
         * compares two spot based on their valid values.
         * @param o spot we are comparing to
         * @return integer that is 0, >0, <0 which tells us if it has same, more or less valid values
         */
        @Override
        public int compareTo(Spot o) {
            return this.validValues().size() - o.validValues().size();
        }
    }




	/**
	 * Returns a 2-d grid parsed from strings, one string per row.
	 * The "..." is a Java 5 feature that essentially
	 * makes "rows" a String[] array.
	 * (provided utility)
	 * @param rows array of row strings
	 * @return grid
	 */
	public static int[][] stringsToGrid(String... rows) {
		int[][] result = new int[rows.length][];
		for (int row = 0; row<rows.length; row++) {
			result[row] = stringToInts(rows[row]);
		}
		return result;
	}
	
	
	/**
	 * Given a single string containing 81 numbers, returns a 9x9 grid.
	 * Skips all the non-numbers in the text.
	 * (provided utility)
	 * @param text string of 81 numbers
	 * @return grid
	 */
	public static int[][] textToGrid(String text) {
		int[] nums = stringToInts(text);
		if (nums.length != SIZE*SIZE) {
			throw new RuntimeException("Needed 81 numbers, but got:" + nums.length);
		}
		
		int[][] result = new int[SIZE][SIZE];
		int count = 0;
		for (int row = 0; row<SIZE; row++) {
			for (int col=0; col<SIZE; col++) {
				result[row][col] = nums[count];
				count++;
			}
		}
		return result;
	}
	
	
	/**
	 * Given a string containing digits, like "1 23 4",
	 * returns an int[] of those digits {1 2 3 4}.
	 * (provided utility)
	 * @param string string containing ints
	 * @return array of ints
	 */
	public static int[] stringToInts(String string) {
		int[] a = new int[string.length()];
		int found = 0;
		for (int i=0; i<string.length(); i++) {
			if (Character.isDigit(string.charAt(i))) {
				a[found] = Integer.parseInt(string.substring(i, i+1));
				found++;
			}
		}
		int[] result = new int[found];
		System.arraycopy(a, 0, result, 0, found);
		return result;
	}


	// Provided -- the deliverable main().
	// You can edit to do easier cases, but turn in
	// solving hardGrid.
	public static void main(String[] args) {
		Sudoku sudoku;
		sudoku = new Sudoku(hardGrid);
		
		System.out.println(sudoku); // print the raw problem
		int count = sudoku.solve();
		System.out.println("solutions:" + count);
		System.out.println("elapsed:" + sudoku.getElapsed() + "ms");
		System.out.println(sudoku.getSolutionText());
	}
	
	
	


    private List<Spot> emptySpots;
    private String firstSol;
    private int numSol;
    private long timeElapsed;


	/**
	 * Sets up based on the given ints.
	 */
	public Sudoku(int[][] ints) {
        copyBoard(ints);
        addEmptySpots();
    }

    private void copyBoard(int[][] ints){
        this.board = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            System.arraycopy(ints[i], 0, board[i], 0, SIZE);
        }
    }


    private void addEmptySpots(){
        emptySpots = new ArrayList<>();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (board[r][c] == 0) {
                    emptySpots.add(new Spot(r, c));
                }
            }
        }
    }



    public String gridToString(int[][] grid){
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                sb.append(grid[r][c]);
                if(c != SIZE-1){
                    sb.append(" ");
                }else {
                    sb.append("");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }
	
	/**
	 * Solves the puzzle, invoking the underlying recursive search.
	 */
	public int solve() {
        long startTime = System.currentTimeMillis();
        Collections.sort(emptySpots);
        firstSol = "";
        numSol = 0;
        backtrack(0);
        timeElapsed = System.currentTimeMillis() - startTime;
        return numSol; // YOUR CODE HERE
	}

    private void backtrack(int index){
        if(numSol >=  MAX_SOLUTIONS) return;

        if(index == emptySpots.size()){
            if(numSol == 0) firstSol = gridToString(board);
            numSol++;
            return;
        }

        Spot curr = emptySpots.get(index);
        HashSet<Integer> validValues = curr.validValues();

        for(int val: validValues){
            curr.set(val);
            backtrack(index+1);
            curr.set(0);
        }
    }

    /**
     *
     * @return a converted string of the soltuion.
     *
     */
	public String getSolutionText() {
		return firstSol; // YOUR CODE HERE
	}


    /**
     * returns the time taken to find the solution.
     * @return time
     */
	public long getElapsed() {
		return timeElapsed; // YOUR CODE HERE
	}


    /**
     * converts grid to String.
     * @return string of the converted grid
     */
    @Override
    public String toString() {
        return gridToString(board);
    }

}
