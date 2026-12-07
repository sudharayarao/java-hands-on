// Lab 14 · Exercise 2 of 5 · Easy
// TITLE: Remove while looping (safely)
// TASK: removeShort(words, minLen) removes, IN PLACE, every word shorter than minLen.
// TASK: Careful: calling words.remove(...) inside a for-each loop throws ConcurrentModificationException.
// HINT: words.removeIf(w -> w.length() < minLen);   or an Iterator with it.remove()
// RUN:  java solutions/lab14-arraylist/Ex2_RemoveShortWords.java      (from the java-hands-on folder)
// Or:   python check.py 14.2   (runs it and records your progress)
import java.util.*;

public class Ex2_RemoveShortWords {

    static void removeShort(List<String> words, int minLen) {
        words.removeIf(w -> w.length() < minLen);
    }

    static void tests() {
        List<String> words = new ArrayList<>(List.of("a", "java", "is", "fun", "really"));
        removeShort(words, 3);
        check("minLen 3", words, "[java, fun, really]");
        removeShort(words, 5);
        check("minLen 5", words, "[really]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L14E2";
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
        System.out.println("L14E2  Remove while looping (safely)");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L14E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
