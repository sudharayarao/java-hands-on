// The checks for lab06-arrays/Ex5_GridTotals.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 6.5
public class Ex5_GridTotals_Test extends Ex5_GridTotals {

    static void tests() {
        int[][] g = {{1, 2, 3}, {4, 5, 6}};
        check("rowSums", java.util.Arrays.toString(rowSums(g)), "[6, 15]");
        check("colSums", java.util.Arrays.toString(colSums(g)), "[5, 7, 9]");
        int[][] one = {{7}};
        check("rowSums {{7}}", java.util.Arrays.toString(rowSums(one)), "[7]");
        check("colSums {{7}}", java.util.Arrays.toString(colSums(one)), "[7]");
    }

    // ------------------------------------------------------------------ checker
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
