// Lab 19 · Exercise 2 of 5 · Easy
// TITLE: filter, map, collect
// TASK: shout(words) keeps words longer than 3 letters, makes them UPPER CASE, and returns them as a list.
// HINT: words.stream().filter(...).map(String::toUpperCase).toList()
// RUN:  java solutions/lab19-lambdas-and-streams/Ex2_FilterMap.java      (from the java-hands-on folder)
// Or:   python check.py 19.2   (runs it and records your progress)
import java.util.*;

public class Ex2_FilterMap {

    static List<String> shout(List<String> words) {
        return words.stream()
                .filter(w -> w.length() > 3)
                .map(String::toUpperCase)
                .toList();
    }

    static void tests() {
        check("shout", shout(List.of("java", "is", "very", "fun", "today")), "[JAVA, VERY, TODAY]");
        check("nothing long", shout(List.of("a", "bb")), "[]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L19E2";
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
        System.out.println("L19E2  filter, map, collect");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L19E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
