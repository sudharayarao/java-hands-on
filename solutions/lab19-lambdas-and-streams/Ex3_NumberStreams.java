// Lab 19 · Exercise 3 of 5 · Medium
// TITLE: Number streams: sum and average
// TASK: sumOfSquaresOfOdds([1,2,3,4,5]) -> 1 + 9 + 25 = 35.
// TASK: average(nums) returns the average, or 0.0 for an empty list.
// HINT: nums.stream().mapToInt(Integer::intValue) gives an IntStream with sum() and average() (an OptionalDouble).
// RUN:  java solutions/lab19-lambdas-and-streams/Ex3_NumberStreams.java      (from the java-hands-on folder)
// Or:   python check.py 19.3   (runs it and records your progress)
import java.util.*;

public class Ex3_NumberStreams {

    static int sumOfSquaresOfOdds(List<Integer> nums) {
        return nums.stream().filter(n -> n % 2 != 0).mapToInt(n -> n * n).sum();
    }

    static double average(List<Integer> nums) {
        return nums.stream().mapToInt(Integer::intValue).average().orElse(0.0);
    }

    static void tests() {
        check("sumOfSquaresOfOdds", sumOfSquaresOfOdds(List.of(1, 2, 3, 4, 5)), 35);
        check("average", average(List.of(2, 4, 9)), 5.0);
        check("average of nothing", average(List.of()), 0.0);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L19E3";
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
        System.out.println("L19E3  Number streams: sum and average");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L19E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
