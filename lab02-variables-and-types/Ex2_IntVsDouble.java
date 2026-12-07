// Lab 02 · Exercise 2 of 5 · Easy
// TITLE: The integer division trap
// TASK: average(a, b) must return the exact average as a double. average(3, 4) is 3.5, not 3.0.
// HINT: (a + b) / 2 is int division and drops the .5. Divide by 2.0 instead.
// RUN:  java lab02-variables-and-types/Ex2_IntVsDouble.java      (from the java-hands-on folder)
// Or:   python check.py 2.2   (runs it and records your progress)
public class Ex2_IntVsDouble {

    static double average(int a, int b) {
        // TODO: write your code here
        return 0;
    }

    static void tests() {
        check("average(3, 4)", average(3, 4), 3.5);
        check("average(2, 4)", average(2, 4), 3.0);
        check("average(-1, 2)", average(-1, 2), 0.5);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L02E2";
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
        System.out.println("L02E2  The integer division trap");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L02E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
