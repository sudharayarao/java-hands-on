// The checks for lab13-exceptions/Ex1_SafeParse.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 13.1
public class Ex1_SafeParse_Test extends Ex1_SafeParse {

    static void tests() {
        check("\"42\"", outcome(() -> parseOrZero("42")), "42");
        check("\" 7 \"", outcome(() -> parseOrZero(" 7 ")), "7");
        check("\"abc\"", outcome(() -> parseOrZero("abc")), "0");
        check("\"\"", outcome(() -> parseOrZero("")), "0");
        check("null", outcome(() -> parseOrZero(null)), "0");
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L13E1";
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
        System.out.println("L13E1  Catch a bad number");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L13E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
