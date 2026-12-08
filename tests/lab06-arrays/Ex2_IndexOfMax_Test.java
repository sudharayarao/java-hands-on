// The checks for lab06-arrays/Ex2_IndexOfMax.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 6.2
public class Ex2_IndexOfMax_Test extends Ex2_IndexOfMax {

    static void tests() {
        check("indexOfMax({3, 9, 2})", indexOfMax(new int[]{3, 9, 2}), 1);
        check("indexOfMax({7, 1, 7})", indexOfMax(new int[]{7, 1, 7}), 0);
        check("indexOfMax({-3, -1})", indexOfMax(new int[]{-3, -1}), 1);
        check("indexOfMax({})", indexOfMax(new int[]{}), -1);
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L06E2";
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
        System.out.println("L06E2  Where is the biggest?");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L06E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
