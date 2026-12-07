// Lab 15 · Exercise 3 of 5 · Medium
// TITLE: Group into lists
// TASK: groupByFirst(words) groups words by their first letter, keeping the input order inside each group.
// TASK: ["apple","bean","avocado","banana","cherry"] -> {a=[apple, avocado], b=[bean, banana], c=[cherry]}
// HINT: groups.computeIfAbsent(letter, k -> new ArrayList<>()).add(word);  Use a TreeMap.
// RUN:  java solutions/lab15-hashmap/Ex3_GroupByLetter.java      (from the java-hands-on folder)
// Or:   python check.py 15.3   (runs it and records your progress)
import java.util.*;

public class Ex3_GroupByLetter {

    static Map<Character, List<String>> groupByFirst(List<String> words) {
        Map<Character, List<String>> groups = new TreeMap<>();
        for (String w : words) {
            groups.computeIfAbsent(w.charAt(0), k -> new ArrayList<>()).add(w);
        }
        return groups;
    }

    static void tests() {
        check("fruits", groupByFirst(List.of("apple", "bean", "avocado", "banana", "cherry")),
                "{a=[apple, avocado], b=[bean, banana], c=[cherry]}");
        check("empty", groupByFirst(List.of()), "{}");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L15E3";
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
        System.out.println("L15E3  Group into lists");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L15E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
