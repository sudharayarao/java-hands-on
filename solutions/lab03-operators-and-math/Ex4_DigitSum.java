// Lab 03 · Exercise 4 of 5 · Challenge
// TITLE: Add up the digits
// TASK: digitSum(1234) returns 10 (1+2+3+4). digitSum(0) returns 0. n is never negative.
// HINT: n % 10 is the last digit; n / 10 drops the last digit. Repeat while n > 0.
// RUN:  java solutions/lab03-operators-and-math/Ex4_DigitSum.java      (from the java-hands-on folder)
// Or:   python check.py 3.4   (runs it and records your progress)
public class Ex4_DigitSum {

    static int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    static void tests() {
        check("digitSum(1234)", digitSum(1234), 10);
        check("digitSum(9)", digitSum(9), 9);
        check("digitSum(0)", digitSum(0), 0);
        check("digitSum(9999)", digitSum(9999), 36);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L03E4";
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
        System.out.println("L03E4  Add up the digits");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L03E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
