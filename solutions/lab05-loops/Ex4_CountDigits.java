// Lab 05 · Exercise 4 of 5 · Challenge
// TITLE: Count digits with while
// TASK: countDigits(12345) returns 5. countDigits(0) returns 1. countDigits(-907) returns 3.
// HINT: Make n positive first (Math.abs). Use a while loop that divides by 10. Think about 0 on its own.
// RUN:  java solutions/lab05-loops/Ex4_CountDigits.java      (from the java-hands-on folder)
// Or:   python check.py 5.4   (runs it and records your progress)
public class Ex4_CountDigits {

    static int countDigits(long n) {
        n = Math.abs(n);
        int count = 1;
        while (n >= 10) {
            n /= 10;
            count++;
        }
        return count;
    }

    static void tests() {
        check("countDigits(12345)", countDigits(12345), 5);
        check("countDigits(7)", countDigits(7), 1);
        check("countDigits(0)", countDigits(0), 1);
        check("countDigits(-907)", countDigits(-907), 3);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L05E4";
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
        System.out.println("L05E4  Count digits with while");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L05E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
