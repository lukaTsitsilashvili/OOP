// Board.java

import java.util.Arrays;

/**
 Tetris Board.
 Represents a Tetris board -- essentially a 2-d grid
 of booleans. Supports tetris pieces and row clearing.
 Has an "undo" feature that allows clients to add and remove pieces efficiently.
 Does not do any drawing or have any idea of pixels. Instead,
 just represents the abstract 2-d board.
*/
public class Board	{
	private int width;
	private int height;
	private boolean[][] grid;
	private boolean DEBUG = true;
	private boolean committed;
    private int[] widths;
    private int[] heights;
    private int maxHeight;

	private boolean[][] BGrid;
    private int[] BWidths;
    private int[] BHeights;
    private int BMaxHeight;

	/**
	 Creates an empty board of the given width and height
	 measured in blocks.
	*/
	public Board(int width, int height) {
		this.width = width;
		this.height = height;
		grid = new boolean[width][height];
		committed = true;
		
		widths = new int[height];
        heights = new int[width];

        BGrid = new boolean[width][height];
        BWidths = new int[height];
        BHeights = new int[width];
	}
	

    private boolean inBounds(int x, int y){
        if(x>= 0 && y>= 0 && x < width && y < height){
            return true;
        }
        return false;
    }
	/**
	 Returns the width of the board in blocks.
	*/
	public int getWidth() {
		return width;
	}
	
	
	/**
	 Returns the height of the board in blocks.
	*/
	public int getHeight() {
		return height;
	}
	
	
	/**
	 Returns the max column height present in the board.
	 For an empty board this is 0.
	*/
	public int getMaxHeight() {	 
		return maxHeight;
	}
	
	
	/**
	 Checks the board for internal consistency -- used
	 for debugging.
	*/
	public void sanityCheck() {
		if (DEBUG) {

            int[] tempWidths = new int[height];
            int[] tempHeights = new int[width];
            int tempMaxHeight = 0;

            for(int i=0; i<width; i++){
                for(int j=0; j<height; j++){
                    if(grid[i][j]){
                        tempWidths[j]++;
                        if(tempHeights[i]< j+1){
                            tempHeights[i] = j+1;
                        }
                        if(tempHeights[i]>tempMaxHeight){
                            tempMaxHeight = tempHeights[i];
                        }
                    }
                }
            }

            if(!Arrays.equals(tempWidths, widths)||
               !Arrays.equals(tempHeights, heights)||
               tempMaxHeight!=maxHeight){
                throw new RuntimeException("Sanity check failed");
            }


		}
	}
	
	/**
	 Given a piece and an x, returns the y
	 value where the piece would come to rest
	 if it were dropped straight down at that x.
	 
	 <p>
	 Implementation: use the skirt and the col heights
	 to compute this fast -- O(skirt length).
	*/
	public int dropHeight(Piece piece, int x) {
        int Y = 0;
        for(int i = 0; i< piece.getWidth(); i++) {
            int curY = heights[x+i]-piece.getSkirt()[i];
            if(curY>Y) Y = curY;
        }
        return Y;
	}
	
	
	/**
	 Returns the height of the given column --
	 i.e. the y value of the highest block + 1.
	 The height is 0 if the column contains no blocks.
	*/
	public int getColumnHeight(int x) {
		return heights[x];
	}
	
	
	/**
	 Returns the number of filled blocks in
	 the given row.
	*/
	public int getRowWidth(int y) {
		 return widths[y];
	}
	
	
	/**
	 Returns true if the given block is filled in the board.
	 Blocks outside of the valid width/height area
	 always return true.
	*/
	public boolean getGrid(int x, int y) {
		return (!inBounds(x, y) || grid[x][y]);
	}
	
	
	public static final int PLACE_OK = 0;
	public static final int PLACE_ROW_FILLED = 1;
	public static final int PLACE_OUT_BOUNDS = 2;
	public static final int PLACE_BAD = 3;




	/**
	 Attempts to add the body of a piece to the board.
	 Copies the piece blocks into the board grid.
	 Returns PLACE_OK for a regular placement, or PLACE_ROW_FILLED
	 for a regular placement that causes at least one row to be filled.
	 
	 <p>Error cases:
	 A placement may fail in two ways. First, if part of the piece may falls out
	 of bounds of the board, PLACE_OUT_BOUNDS is returned.
	 Or the placement may collide with existing blocks in the grid
	 in which case PLACE_BAD is returned.
	 In both error cases, the board may be left in an invalid
	 state. The client can use undo(), to recover the valid, pre-place state.
	*/
	public int place(Piece piece, int x, int y) {
		// flag !committed problem
		if (!committed) throw new RuntimeException("place commit problem");
        BackUpGrid();
        committed = false;
		int result = PLACE_OK;
		
        for(int i=0; i< piece.getBody().length; i++) {
            TPoint curr = piece.getBody()[i];

            int X = curr.x + x;
            int Y = curr.y + y;

            if(!inBounds(X,Y)) { return PLACE_OUT_BOUNDS; }
            if(grid[X][Y]) { return PLACE_BAD; }
            grid[X][Y] = true;

            widths[Y]++;
            if(widths[Y]==width) { result = PLACE_ROW_FILLED; }

            if(heights[X] < Y+1){
                heights[X] = Y+1;
            }
            if(maxHeight < heights[X]){
                maxHeight = heights[X];
            }

        }

        sanityCheck();
		return result;
	}
	
	
	/**
	 Deletes rows that are filled all the way across, moving
	 things above down. Returns the number of rows cleared.
	*/
	public int clearRows() {
		int rowsCleared = 0;
        if (committed) {
            BackUpGrid();
        }

        committed = false;
        int to = 0;

        for(int i=0; i< width; i++) {heights[i] = 0;}
        int tempMaxHeight = 0;

        for(int from = 0; from < maxHeight; from++) {
            if(widths[from] == width) {
                rowsCleared++;
            }else {
                widths[to] = widths[from];
                for(int i=0; i< width; i++){
                    grid[i][to] = grid[i][from] ;

                    if(grid[i][to]){
                        heights[i] = to+1;
                    }

                    if(heights[i] > tempMaxHeight) {
                        tempMaxHeight = heights[i];
                    }

                }
                to++;
            }
        }

        for(int j = to; j < maxHeight; j++) {
            widths[j] = 0;
            for(int i=0; i< width; i++){
                grid[i][j] = false;
            }
        }
        maxHeight = tempMaxHeight;

		sanityCheck();
		return rowsCleared;
	}


    private void BackUpGrid() {
        System.arraycopy(widths, 0, BWidths, 0, widths.length);
        System.arraycopy(heights, 0, BHeights, 0, heights.length);

        for (int i = 0; i < width; i++) {
           System.arraycopy(grid[i], 0, BGrid[i], 0, height);
        }
        BMaxHeight = maxHeight;
    }
	/**
	 Reverts the board to its state before up to one place
	 and one clearRows();
	 If the conditions for undo() are not met, such as
	 calling undo() twice in a row, then the second undo() does nothing.
	 See the overview docs.
	*/
	public void undo() {
        if(committed) return;

        boolean[][] temp1 = grid;
        grid = BGrid;
        BGrid = temp1;

        int[] temp2 = widths;
        widths = BWidths;
        BWidths = temp2;

        int[] temp3 = heights;
        heights = BHeights;
        BHeights = temp3;

        int temp4 = maxHeight;
        maxHeight = BMaxHeight;
        BMaxHeight = temp4;
        commit();
	}
	
	
	/**
	 Puts the board in the committed state.
	*/
	public void commit() {
		committed = true;
	}


	
	/*
	 Renders the board state as a big String, suitable for printing.
	 This is the sort of print-obj-state utility that can help see complex
	 state change over time.
	 (provided debugging utility) 
	 */
	public String toString() {
		StringBuilder buff = new StringBuilder();
		for (int y = height-1; y>=0; y--) {
			buff.append('|');
			for (int x=0; x<width; x++) {
				if (getGrid(x,y)) buff.append('+');
				else buff.append(' ');
			}
			buff.append("|\n");
		}
		for (int x=0; x<width+2; x++) buff.append('-');
		return(buff.toString());
	}
}


