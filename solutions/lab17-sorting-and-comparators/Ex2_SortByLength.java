// Lab 17 · Exercise 2 of 5 · Easy
// TITLE: Sort by length, then A-Z
// TASK: byLength(words) returns a new list sorted shortest first; words of the same length go alphabetically.
// HINT: Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder())
// RUN:  java solutions/lab17-sorting-and-comparators/Ex2_SortByLength.java      (from the java-hands-on folder)
// Or:   python check.py 17.2   (runs it and records your progress)
import java.util.*;

public class Ex2_SortByLength {

    static List<String> byLength(List<String> words) {
        List<String> out = new ArrayList<>(words);
        out.sort(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder()));
        return out;
    }

    static void tests() {
        check("words", byLength(List.of("pear", "fig", "banana", "kiwi", "date", "apple")),
                "[fig, date, kiwi, pear, apple, banana]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L17E2";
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
        System.out.println("L17E2  Sort by length, then A-Z");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L17E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
