// The checks for lab04-decisions/Ex5_ShippingFee.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 4.5
public class Ex5_ShippingFee_Test extends Ex5_ShippingFee {

    static void tests() {
        check("120, not member, NATIONAL", shippingFee(120, false, "NATIONAL"), 0);
        check("120, not member, INTL", shippingFee(120, false, "INTL"), 25);
        check("20, member, LOCAL", shippingFee(20, true, "LOCAL"), 0);
        check("20, member, NATIONAL", shippingFee(20, true, "NATIONAL"), 10);
        check("99.99, not member, LOCAL", shippingFee(99.99, false, "LOCAL"), 5);
        check("20, not member, MARS", shippingFee(20, false, "MARS"), -1);
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L04E5";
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
        System.out.println("L04E5  Boss: shipping fee rules");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L04E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
