// Lab 17 · Exercise 1 of 5 · Warm-up
// TITLE: Sort biggest first
// TASK: sortedDesc(nums) returns a NEW list sorted from biggest to smallest. Don't change nums.
// HINT: List<Integer> out = new ArrayList<>(nums);  out.sort(Comparator.reverseOrder());
// RUN:  java solutions/lab17-sorting-and-comparators/Ex1_SortDescending.java      (from the java-hands-on folder)
// Or:   python check.py 17.1   (runs it and records your progress)
import java.util.*;

public class Ex1_SortDescending {

    static List<Integer> sortedDesc(List<Integer> nums) {
        List<Integer> out = new ArrayList<>(nums);
        out.sort(Comparator.reverseOrder());
        return out;
    }

    static void tests() {
        check("[3, 9, 1, 7]", sortedDesc(List.of(3, 9, 1, 7)), "[9, 7, 3, 1]");
        check("[]", sortedDesc(List.of()), "[]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L17E1";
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
        System.out.println("L17E1  Sort biggest first");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L17E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
