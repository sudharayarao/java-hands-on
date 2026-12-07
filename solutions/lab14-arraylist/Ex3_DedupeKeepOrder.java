// Lab 14 · Exercise 3 of 5 · Medium
// TITLE: Remove duplicates, keep the order
// TASK: dedupe(items) returns a new list with each item once, in the order it first appeared.
// TASK: Use only a List here (contains). Lab 16 shows the faster way with a Set.
// RUN:  java solutions/lab14-arraylist/Ex3_DedupeKeepOrder.java      (from the java-hands-on folder)
// Or:   python check.py 14.3   (runs it and records your progress)
import java.util.*;

public class Ex3_DedupeKeepOrder {

    static List<String> dedupe(List<String> items) {
        List<String> out = new ArrayList<>();
        for (String s : items) {
            if (!out.contains(s)) out.add(s);
        }
        return out;
    }

    static void tests() {
        check("b,a,b,c,a", dedupe(List.of("b", "a", "b", "c", "a")), "[b, a, c]");
        check("x,x,x", dedupe(List.of("x", "x", "x")), "[x]");
        check("empty", dedupe(List.of()), "[]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L14E3";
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
        System.out.println("L14E3  Remove duplicates, keep the order");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L14E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
