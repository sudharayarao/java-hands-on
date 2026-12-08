// The checks for lab13-exceptions/Ex3_ThrowIt.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 13.3
public class Ex3_ThrowIt_Test extends Ex3_ThrowIt {

    static void tests() {
        check("withdraw(100, 30)", outcome(() -> withdraw(100, 30)), "70");
        check("withdraw(100, 0)", outcome(() -> withdraw(100, 0)), "IllegalArgumentException: amount must be positive");
        check("withdraw(100, 101)", outcome(() -> withdraw(100, 101)), "IllegalStateException: insufficient funds");
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L13E3";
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
        System.out.println("L13E3  Throw your own exceptions");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L13E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
