// Lab 08 · Exercise 4 of 5 · Challenge
// TITLE: Recursion: power
// TASK: power(base, exp) returns base to the power exp, using RECURSION (the method calls itself). exp >= 0.
// TASK: power(2, 10) -> 1024, power(5, 0) -> 1.
// HINT: Base case: exp == 0 returns 1. Otherwise: base * power(base, exp - 1).
// RUN:  java solutions/lab08-methods-and-recursion/Ex4_RecursivePower.java      (from the java-hands-on folder)
// Or:   python check.py 8.4   (runs it and records your progress)
public class Ex4_RecursivePower {

    static long power(int base, int exp) {
        if (exp == 0) return 1;
        return base * power(base, exp - 1);
    }

    static void tests() {
        check("power(2, 10)", power(2, 10), 1024);
        check("power(5, 0)", power(5, 0), 1);
        check("power(3, 4)", power(3, 4), 81);
        check("power(10, 12)", power(10, 12), 1000000000000L);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L08E4";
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
        System.out.println("L08E4  Recursion: power");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L08E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
