// Lab 15 · Exercise 1 of 5 · Warm-up
// TITLE: Count words with a map
// TASK: wordCount(text) returns how many times each word appears, lowercased, sorted by word.
// TASK: Return a TreeMap so the words come out sorted: "the cat saw The dog" -> {cat=1, dog=1, saw=1, the=2}
// HINT: counts.merge(word, 1, Integer::sum);   split with text.trim().split("\\s+")
// RUN:  java solutions/lab15-hashmap/Ex1_WordCount.java      (from the java-hands-on folder)
// Or:   python check.py 15.1   (runs it and records your progress)
import java.util.*;

public class Ex1_WordCount {

    static Map<String, Integer> wordCount(String text) {
        Map<String, Integer> counts = new TreeMap<>();
        if (text.isBlank()) return counts;
        for (String w : text.trim().toLowerCase().split("\\s+")) {
            counts.merge(w, 1, Integer::sum);
        }
        return counts;
    }

    static void tests() {
        check("the cat saw The dog", wordCount("the cat saw The dog"), "{cat=1, dog=1, saw=1, the=2}");
        check("a a a", wordCount("a a a"), "{a=3}");
        check("empty", wordCount("  "), "{}");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L15E1";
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
        System.out.println("L15E1  Count words with a map");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L15E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
