// Lab 03 · Exercise 1 of 5 · Warm-up
// TITLE: Even or odd?
// TASK: isEven(n) returns true when n is even. Works for negative numbers too.
// HINT: n % 2 is the remainder after dividing by 2.
// RUN:  java lab03-operators-and-math/Ex1_EvenOdd.java      (from the java-hands-on folder)
// Or:   python check.py 3.1   (runs it and records your progress)
public class Ex1_EvenOdd {

    static boolean isEven(int n) {
        // TODO: write your code here
        return false;
    }

    static void tests() {
        check("isEven(4)", isEven(4), true);
        check("isEven(7)", isEven(7), false);
        check("isEven(0)", isEven(0), true);
        check("isEven(-4)", isEven(-4), true);
        check("isEven(-3)", isEven(-3), false);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L03E1";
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
        System.out.println("L03E1  Even or odd?");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L03E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
