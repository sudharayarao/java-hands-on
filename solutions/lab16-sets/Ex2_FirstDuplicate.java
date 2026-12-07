// Lab 16 · Exercise 2 of 5 · Easy
// TITLE: Spot the first repeat
// TASK: firstDuplicate(items) returns the first item that shows up a second time, or null if none do.
// TASK: ["tea","coffee","juice","coffee","tea"] -> "coffee"
// HINT: seen.add(x) returns false when x was already in the set. That's your signal.
// RUN:  java solutions/lab16-sets/Ex2_FirstDuplicate.java      (from the java-hands-on folder)
// Or:   python check.py 16.2   (runs it and records your progress)
import java.util.*;

public class Ex2_FirstDuplicate {

    static String firstDuplicate(List<String> items) {
        Set<String> seen = new HashSet<>();
        for (String s : items) {
            if (!seen.add(s)) return s;
        }
        return null;
    }

    static void tests() {
        check("drinks", firstDuplicate(List.of("tea", "coffee", "juice", "coffee", "tea")), "coffee");
        check("no repeats", firstDuplicate(List.of("a", "b", "c")), null);
        check("empty", firstDuplicate(List.of()), null);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L16E2";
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
        System.out.println("L16E2  Spot the first repeat");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L16E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
