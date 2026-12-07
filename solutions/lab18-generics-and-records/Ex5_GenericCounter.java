// Lab 18 · Exercise 5 of 5 · Boss
// TITLE: Boss: a reusable generic counter
// TASK: Counter<T> counts things of any comparable type T.
// TASK:   add(item) counts one more;   count(item) returns how many (0 if never added);
// TASK:   mostCommon(n) returns the n most common items, ties in natural order (A-Z, 1-9).
// RUN:  java solutions/lab18-generics-and-records/Ex5_GenericCounter.java      (from the java-hands-on folder)
// Or:   python check.py 18.5   (runs it and records your progress)
import java.util.*;

public class Ex5_GenericCounter {

    static class Counter<T extends Comparable<T>> {
        private final Map<T, Integer> counts = new HashMap<>();

        void add(T item) {
            counts.merge(item, 1, Integer::sum);
        }

        int count(T item) {
            return counts.getOrDefault(item, 0);
        }

        List<T> mostCommon(int n) {
            List<T> keys = new ArrayList<>(counts.keySet());
            keys.sort((a, b) -> !counts.get(a).equals(counts.get(b))
                    ? counts.get(b) - counts.get(a)
                    : a.compareTo(b));
            return new ArrayList<>(keys.subList(0, Math.min(n, keys.size())));
        }
    }

    static void tests() {
        Counter<String> words = new Counter<>();
        for (String w : "to be or not to be that is".split(" ")) words.add(w);
        check("count(to)", words.count("to"), 2);
        check("count(java)", words.count("java"), 0);
        check("mostCommon(3)", words.mostCommon(3), "[be, to, is]");
        Counter<Integer> dice = new Counter<>();
        for (int d : new int[]{6, 2, 6, 3, 2, 6}) dice.add(d);
        check("dice mostCommon(2)", dice.mostCommon(2), "[6, 2]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L18E5";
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
        System.out.println("L18E5  Boss: a reusable generic counter");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L18E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
