// The checks for lab06-arrays/Ex4_CountVotes.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 6.4
public class Ex4_CountVotes_Test extends Ex4_CountVotes {

    static void tests() {
        check("tally({0,2,1,2,2}, 3)", java.util.Arrays.toString(tally(new int[]{0, 2, 1, 2, 2}, 3)), "[1, 1, 3]");
        check("tally({}, 2)", java.util.Arrays.toString(tally(new int[]{}, 2)), "[0, 0]");
        check("tally({1,1,1}, 4)", java.util.Arrays.toString(tally(new int[]{1, 1, 1}, 4)), "[0, 3, 0, 0]");
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L06E4";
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
        System.out.println("L06E4  Count votes with an array");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L06E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
