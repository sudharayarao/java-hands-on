// Lab 18 · Exercise 3 of 5 · Medium
// TITLE: A generic method
// TASK: maxOf(items) returns the largest item of ANY comparable type (numbers, Strings, ...), or null if the list is empty.
// TASK: <T extends Comparable<T>> means "T must know how to compareTo another T".
// RUN:  java solutions/lab18-generics-and-records/Ex3_GenericMax.java      (from the java-hands-on folder)
// Or:   python check.py 18.3   (runs it and records your progress)
import java.util.*;

public class Ex3_GenericMax {

    static <T extends Comparable<T>> T maxOf(List<T> items) {
        T best = null;
        for (T item : items) {
            if (best == null || item.compareTo(best) > 0) best = item;
        }
        return best;
    }

    static void tests() {
        check("numbers", maxOf(List.of(3, 17, 5)), 17);
        check("strings", maxOf(List.of("pear", "apple", "zucchini", "fig")), "zucchini");
        check("empty", maxOf(new ArrayList<Integer>()), null);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L18E3";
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
        System.out.println("L18E3  A generic method");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L18E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
