// Lab 04 · Exercise 5 of 5 · Boss
// TITLE: Boss: shipping fee rules
// TASK: shippingFee(orderTotal, isMember, zone) returns the fee in dollars. Apply the rules in this order:
// TASK:   1. zone must be "LOCAL", "NATIONAL" or "INTL", otherwise return -1.
// TASK:   2. orders of 100 or more ship free, except to "INTL".
// TASK:   3. members ship free to "LOCAL".
// TASK:   4. otherwise: LOCAL 5, NATIONAL 10, INTL 25.
// HINT: Compare Strings with .equals(...), never with ==. A switch on the zone works well for rule 4.
// RUN:  java solutions/lab04-decisions/Ex5_ShippingFee.java      (from the java-hands-on folder)
// Or:   python check.py 4.5   (runs it and records your progress)
public class Ex5_ShippingFee {

    static int shippingFee(double orderTotal, boolean isMember, String zone) {
        if (!zone.equals("LOCAL") && !zone.equals("NATIONAL") && !zone.equals("INTL")) return -1;
        if (orderTotal >= 100 && !zone.equals("INTL")) return 0;
        if (isMember && zone.equals("LOCAL")) return 0;
        return switch (zone) {
            case "LOCAL" -> 5;
            case "NATIONAL" -> 10;
            default -> 25;
        };
    }

    static void tests() {
        check("120, not member, NATIONAL", shippingFee(120, false, "NATIONAL"), 0);
        check("120, not member, INTL", shippingFee(120, false, "INTL"), 25);
        check("20, member, LOCAL", shippingFee(20, true, "LOCAL"), 0);
        check("20, member, NATIONAL", shippingFee(20, true, "NATIONAL"), 10);
        check("99.99, not member, LOCAL", shippingFee(99.99, false, "LOCAL"), 5);
        check("20, not member, MARS", shippingFee(20, false, "MARS"), -1);
    }

    // ============================ checker: don't edit below this line ============================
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
