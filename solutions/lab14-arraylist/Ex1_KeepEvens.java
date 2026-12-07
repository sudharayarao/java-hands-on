// Lab 14 · Exercise 1 of 5 · Warm-up
// TITLE: Build a new list
// TASK: evens(nums) returns a NEW list with only the even numbers, in the same order.
// HINT: List<Integer> out = new ArrayList<>();  out.add(n);
// RUN:  java solutions/lab14-arraylist/Ex1_KeepEvens.java      (from the java-hands-on folder)
// Or:   python check.py 14.1   (runs it and records your progress)
import java.util.*;

public class Ex1_KeepEvens {

    static List<Integer> evens(List<Integer> nums) {
        List<Integer> out = new ArrayList<>();
        for (int n : nums) {
            if (n % 2 == 0) out.add(n);
        }
        return out;
    }

    static void tests() {
        check("evens([1..6])", evens(List.of(1, 2, 3, 4, 5, 6)), "[2, 4, 6]");
        check("evens([1, 3])", evens(List.of(1, 3)), "[]");
        check("evens([])", evens(List.of()), "[]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L14E1";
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
        System.out.println("L14E1  Build a new list");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L14E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
