// Lab 06 · Exercise 3 of 5 · Medium
// TITLE: Reverse into a new array
// TASK: reversed(nums) returns a NEW array with the numbers in reverse order. Don't change nums.
// HINT: int[] out = new int[nums.length];  out[i] = nums[nums.length - 1 - i];
// RUN:  java solutions/lab06-arrays/Ex3_Reverse.java      (from the java-hands-on folder)
// Or:   python check.py 6.3   (runs it and records your progress)
public class Ex3_Reverse {

    static int[] reversed(int[] nums) {
        int[] out = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            out[i] = nums[nums.length - 1 - i];
        }
        return out;
    }

    static void tests() {
        int[] a = {1, 2, 3, 4};
        check("reversed({1, 2, 3, 4})", java.util.Arrays.toString(reversed(a)), "[4, 3, 2, 1]");
        check("original is unchanged", java.util.Arrays.toString(a), "[1, 2, 3, 4]");
        check("reversed({})", java.util.Arrays.toString(reversed(new int[]{})), "[]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L06E3";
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
        System.out.println("L06E3  Reverse into a new array");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L06E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
