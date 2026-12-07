// Lab 16 · Exercise 4 of 5 · Challenge
// TITLE: Pick the right Set
// TASK: uniqueInOrder(items): each item once, in FIRST-SEEN order  -> use a LinkedHashSet.
// TASK: sortedUnique(items): each item once, SORTED                  -> use a TreeSet.
// TASK: Both return a List.
// RUN:  java lab16-sets/Ex4_WhichSet.java      (from the java-hands-on folder)
// Or:   python check.py 16.4   (runs it and records your progress)
import java.util.*;

public class Ex4_WhichSet {

    static List<String> uniqueInOrder(List<String> items) {
        // TODO: write your code here
        return new ArrayList<>(new HashSet<>(items));
    }

    static List<String> sortedUnique(List<String> items) {
        // TODO: write your code here
        return new ArrayList<>(new HashSet<>(items));
    }

    static void tests() {
        List<String> items = List.of("pear", "fig", "apple", "fig", "pear", "kiwi");
        check("uniqueInOrder", uniqueInOrder(items), "[pear, fig, apple, kiwi]");
        check("sortedUnique", sortedUnique(items), "[apple, fig, kiwi, pear]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L16E4";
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
        System.out.println("L16E4  Pick the right Set");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L16E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
