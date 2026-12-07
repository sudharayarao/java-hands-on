// Lab 04 · Exercise 2 of 5 · Easy
// TITLE: Biggest of three
// TASK: max3(a, b, c) returns the biggest number. Don't use Math.max: use if statements.
// HINT: Start with int best = a; then if (b > best) best = b; ...
// RUN:  java solutions/lab04-decisions/Ex2_MaxOfThree.java      (from the java-hands-on folder)
// Or:   python check.py 4.2   (runs it and records your progress)
public class Ex2_MaxOfThree {

    static int max3(int a, int b, int c) {
        int best = a;
        if (b > best) best = b;
        if (c > best) best = c;
        return best;
    }

    static void tests() {
        check("max3(1, 2, 3)", max3(1, 2, 3), 3);
        check("max3(9, 2, 3)", max3(9, 2, 3), 9);
        check("max3(1, 8, 3)", max3(1, 8, 3), 8);
        check("max3(-5, -2, -9)", max3(-5, -2, -9), -2);
        check("max3(4, 4, 4)", max3(4, 4, 4), 4);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L04E2";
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
        System.out.println("L04E2  Biggest of three");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L04E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
