// The checks for lab14-arraylist/Ex4_MergeSorted.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 14.4
import java.util.*;
public class Ex4_MergeSorted_Test extends Ex4_MergeSorted {

    static void tests() {
        check("[1,4,9] + [2,3,10]", merge(List.of(1, 4, 9), List.of(2, 3, 10)), "[1, 2, 3, 4, 9, 10]");
        check("[] + [5]", merge(List.of(), List.of(5)), "[5]");
        check("[1,1] + [1]", merge(List.of(1, 1), List.of(1)), "[1, 1, 1]");
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L14E4";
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
        System.out.println("L14E4  Merge two sorted lists");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L14E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
