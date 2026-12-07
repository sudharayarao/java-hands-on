// Lab 06 · Exercise 5 of 5 · Boss
// TITLE: Boss: row and column totals
// TASK: grid is a 2D array (rows of numbers, all rows the same length).
// TASK: rowSums(grid) returns the total of each row; colSums(grid) returns the total of each column.
// TASK: For {{1,2,3},{4,5,6}}: rowSums is {6, 15} and colSums is {5, 7, 9}.
// HINT: grid.length is the number of rows; grid[0].length is the number of columns. Use two nested loops.
// RUN:  java solutions/lab06-arrays/Ex5_GridTotals.java      (from the java-hands-on folder)
// Or:   python check.py 6.5   (runs it and records your progress)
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

    static void tests() {
        int[][] g = {{1, 2, 3}, {4, 5, 6}};
        check("rowSums", java.util.Arrays.toString(rowSums(g)), "[6, 15]");
        check("colSums", java.util.Arrays.toString(colSums(g)), "[5, 7, 9]");
        int[][] one = {{7}};
        check("rowSums {{7}}", java.util.Arrays.toString(rowSums(one)), "[7]");
        check("colSums {{7}}", java.util.Arrays.toString(colSums(one)), "[7]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L06E5";
    static int passed = 0, failed = 0;

    static void check(String what, Object got, Object want) {
        String g = String.valueOf(got), w = String.valueOf(want);
        if (g.equals(w)) {
            passed++;
            System.out.println("  PASS  " + what);
        } else {
            failed++;
            System.out.println("  FAIL  " + what);
            System.out.println("          expected: " + w.replace("\n", "\n                    "));
            System.out.println("          got:      " + g.replace("\n", "\n                    "));
        }
    }

    /** Runs the code and returns what it printed. */
    static String captureOut(Runnable r) {
        java.io.PrintStream old = System.out;
        java.io.ByteArrayOutputStream buf = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(buf, true));
        try { r.run(); } finally { System.setOut(old); }
        return buf.toString().replace("\r\n", "\n");
    }

    /** Runs the code and returns its value, or "ExceptionName: message" if it threw. */
    static String outcome(java.util.concurrent.Callable<?> c) {
        try { return String.valueOf(c.call()); }
        catch (Exception e) { return e.getClass().getSimpleName() + ": " + e.getMessage(); }
    }

    public static void main(String[] args) {
        System.out.println("L06E5  Boss: row and column totals");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L06E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
