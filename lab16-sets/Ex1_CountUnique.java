// Lab 16 · Exercise 1 of 5 · Warm-up
// TITLE: How many different ones?
// TASK: countUnique(items) returns how many DIFFERENT items there are. ["a","b","a","c","b"] -> 3.
// HINT: A HashSet keeps only one copy of each item: new HashSet<>(items).size()
// RUN:  java lab16-sets/Ex1_CountUnique.java      (from the java-hands-on folder)
// Or:   python check.py 16.1   (runs it and records your progress)
import java.util.*;

public class Ex1_CountUnique {

    static int countUnique(List<String> items) {
        // TODO: write your code here
        return -1;
    }

    static void tests() {
        check("a,b,a,c,b", countUnique(List.of("a", "b", "a", "c", "b")), 3);
        check("x", countUnique(List.of("x")), 1);
        check("empty", countUnique(List.of()), 0);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L16E1";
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
        System.out.println("L16E1  How many different ones?");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L16E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
