// Lab 05 · Exercise 2 of 5 · Easy
// TITLE: Factorial
// TASK: factorial(5) returns 120 (5*4*3*2*1). factorial(0) is 1. factorial(20) must work too.
// HINT: Use a long: 20! is too big for an int.
// RUN:  java solutions/lab05-loops/Ex2_Factorial.java      (from the java-hands-on folder)
// Or:   python check.py 5.2   (runs it and records your progress)
public class Ex2_Factorial {

    static long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    static void tests() {
        check("factorial(0)", factorial(0), 1);
        check("factorial(5)", factorial(5), 120);
        check("factorial(20)", factorial(20), 2432902008176640000L);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L05E2";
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
        System.out.println("L05E2  Factorial");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L05E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
