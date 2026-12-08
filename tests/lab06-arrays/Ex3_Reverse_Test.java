// The checks for lab06-arrays/Ex3_Reverse.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 6.3
public class Ex3_Reverse_Test extends Ex3_Reverse {

    static void tests() {
        int[] a = {1, 2, 3, 4};
        check("reversed({1, 2, 3, 4})", java.util.Arrays.toString(reversed(a)), "[4, 3, 2, 1]");
        check("original is unchanged", java.util.Arrays.toString(a), "[1, 2, 3, 4]");
        check("reversed({})", java.util.Arrays.toString(reversed(new int[]{})), "[]");
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L06E3";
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
        System.out.println("L06E3  Reverse into a new array");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L06E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
