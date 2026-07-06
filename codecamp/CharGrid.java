// 2-d array grid utility
// CharGrid encapsulates a 2-d grid of chars and supports
// a few operations on the grid.

public class CharGrid {
	private char[][] grid;

	/**
	 * Constructs a new CharGrid with the given grid.
	 * @param grid
	 */
	public CharGrid(char[][] grid) {
		this.grid = new char[grid.length][];
		for (int i = 0; i < grid.length; i++) {
			this.grid[i] = grid[i].clone();
		}
	}
	
	/**
	 * Returns the area for the given char in the grid.
	 * @param ch char to look for
	 * @return area for given char
	 */
	public int charArea(char ch) {
        if (grid.length == 0 || grid[0].length == 0) return 0;

        int minX = grid[0].length;
        int maxX = -1;
        int minY = grid.length;
        int maxY = -1;

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == ch){
                    if(i < minX) minX = i;
                    if(j < minY) minY = j;
                    if(i > maxX) maxX = i;
                    if(j > maxY) maxY = j;
                }
            }
        }

       if(maxY == -1) return 0;
       return (maxX - minX+1) * (maxY - minY+1);
    }

    private int count_length(int i, int j, int dx, int dy){
        char curr = grid[i][j];
        int cnt = 0;

        while(i>=0 && i<grid.length && j>=0 && j<grid[0].length && curr == grid[i][j]){
            cnt++;
            i+= dx;
            j+= dy;
        }
        return cnt;

    }

	/**
	 * Returns the count of '+' figures in the grid.
	 * @return number of + in grid
	 */
	public int countPlus() {

        int cnt = 0;
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                char curr = grid[i][j];
                if(curr == ' ') continue;
                int up = count_length(i, j, -1, 0);
                int down = count_length(i, j, 1, 0);
                int left = count_length(i, j, 0, -1);
                int right = count_length(i, j, 0, 1);

                if(up>=2 && up ==down && up == left && up == right) cnt++;
            }
        }


        return cnt;
	}



	
}
