// The checks for lab16-sets/Ex3_SetMath.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 16.3
import java.util.*;
public class Ex3_SetMath_Test extends Ex3_SetMath {

    static void tests() {
        Set<Integer> a = Set.of(1, 2, 3, 4), b = Set.of(3, 4, 5);
        check("both", both(a, b), "[3, 4]");
        check("either", either(a, b), "[1, 2, 3, 4, 5]");
        check("onlyInA", onlyInA(a, b), "[1, 2]");
        check("a unchanged", new TreeSet<>(a), "[1, 2, 3, 4]");
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L16E3";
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
        System.out.println("L16E3  Set math: both, either, only");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L16E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
