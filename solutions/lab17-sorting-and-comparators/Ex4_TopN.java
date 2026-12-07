// Lab 17 · Exercise 4 of 5 · Challenge
// TITLE: Top N by count
// TASK: topN(counts, n) returns the n keys with the biggest counts; ties alphabetically. If n is more than
// TASK: the number of keys, return them all.
// HINT: Sort a list of the keys with a comparator that looks up counts.get(key). Then subList(0, Math.min(n, size)).
// RUN:  java solutions/lab17-sorting-and-comparators/Ex4_TopN.java      (from the java-hands-on folder)
// Or:   python check.py 17.4   (runs it and records your progress)
import java.util.*;

public class Ex4_TopN {

    static List<String> topN(Map<String, Integer> counts, int n) {
        List<String> keys = new ArrayList<>(counts.keySet());
        keys.sort(Comparator.comparing((String k) -> counts.get(k)).reversed().thenComparing(Comparator.naturalOrder()));
        return new ArrayList<>(keys.subList(0, Math.min(n, keys.size())));
    }

    static void tests() {
        Map<String, Integer> c = Map.of("java", 9, "sql", 12, "spark", 9, "kafka", 3);
        check("top 3", topN(c, 3), "[sql, java, spark]");
        check("top 1", topN(c, 1), "[sql]");
        check("top 10", topN(c, 10), "[sql, java, spark, kafka]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L17E4";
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
        System.out.println("L17E4  Top N by count");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L17E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
