// The checks for lab10-encapsulation-and-static/Ex3_StaticUtility.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 10.3
public class Ex3_StaticUtility_Test extends Ex3_StaticUtility {

    static void tests() {
        check("clamp(15, 0, 10)", MathUtil.clamp(15, 0, 10), 10);
        check("clamp(-3, 0, 10)", MathUtil.clamp(-3, 0, 10), 0);
        check("clamp(5, 0, 10)", MathUtil.clamp(5, 0, 10), 5);
        check("isBetween(10, 0, 10)", MathUtil.isBetween(10, 0, 10), true);
        check("isBetween(11, 0, 10)", MathUtil.isBetween(11, 0, 10), false);
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L10E3";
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
        System.out.println("L10E3  A static utility class");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L10E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
