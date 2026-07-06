//
// TetrisGrid encapsulates a tetris board and has
// a clearRows() capability.

public class TetrisGrid {
	private boolean grid[][];
	/**
	 * Constructs a new instance with the given grid.
	 * @param grid
	 */
	public TetrisGrid(boolean[][] grid) {
        this.grid = new boolean[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            this.grid[i] = grid[i].clone();
        }
	}
	


    private boolean isFull(int i){

        for(int j = 0; j< grid.length; j++){
            if(!grid[j][i]) return false;
        }

        return true;
    }

    private void clearRow(int x){
        if (grid.length == 0 || grid[0].length == 0) return;

        for(int i = x; i< grid[0].length - 1; i++){
            for(int j=0; j < grid.length; j++){
                    grid[j][i] = grid[j][i+1];
            }
        }
        for(int j = 0; j< grid.length ; j++){
            grid[j][grid[0].length-1] =false;
        }

    }

	/**
	 * Does row-clearing on the grid
	 */
	public void clearRows() {
        for(int i = 0; i< grid[0].length; i++){
            if(isFull(i)){
                clearRow(i);
                i--;
            }
        }
	}
	
	/**
	 * Returns a copy of the internal 2d grid array.
	 * @return 2d grid array
	 */
	boolean[][] getGrid() {
		boolean[][] copy = new boolean[grid.length][];
		for (int i = 0; i < grid.length; i++) {
			copy[i] = grid[i].clone();
		}
		return copy;
	}
}
