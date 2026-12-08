// The checks for lab12-interfaces-and-abstract/Ex5_PaymentChain.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 12.5
public class Ex5_PaymentChain_Test extends Ex5_PaymentChain {

    static void tests() {
        Wallet w = new Wallet(1000);
        Card c = new Card(5000);
        check("800 from wallet", checkout(800, w, c), "Wallet");
        check("wallet left", w.balance, 200);
        check("800 again: card", checkout(800, w, c), "Card");
        check("4500 more: declined", checkout(4500, w, c), "DECLINED");
        check("200 from wallet", checkout(200, w, c), "Wallet");
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L12E5";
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
        System.out.println("L12E5  Boss: try payment methods in order");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L12E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
