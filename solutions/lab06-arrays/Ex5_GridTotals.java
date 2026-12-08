// Lab 06 · Exercise 5 of 5 · Boss: row and column totals
//
// TASK: grid is a 2D array (rows of numbers, all rows the same length).
// TASK: rowSums(grid) returns the total of each row; colSums(grid) returns the total of each column.
// TASK: For {{1,2,3},{4,5,6}}: rowSums is {6, 15} and colSums is {5, 7, 9}.
// HINT: grid.length is the number of rows; grid[0].length is the number of columns. Use two nested loops.
//
// Check it:  python check.py 6.5      (from the java-hands-on folder)
public class Ex5_GridTotals {

    static int[] rowSums(int[][] grid) {
        int[] out = new int[grid.length];
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) out[r] += grid[r][c];
        }
        return out;
    }

    static int[] colSums(int[][] grid) {
        if (grid.length == 0) return new int[0];
        int[] out = new int[grid[0].length];
        for (int[] row : grid) {
            for (int c = 0; c < row.length; c++) out[c] += row[c];
        }
        return out;
    }
}
