// The checks for lab03-operators-and-math/Ex2_SecondsToClock.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 3.2
public class Ex2_SecondsToClock_Test extends Ex2_SecondsToClock {

    static void tests() {
        check("toClock(3725)", toClock(3725), "1:02:05");
        check("toClock(59)", toClock(59), "0:00:59");
        check("toClock(36000)", toClock(36000), "10:00:00");
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L03E2";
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
        System.out.println("L03E2  Seconds to a clock");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L03E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
