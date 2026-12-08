// The checks for lab09-classes-and-objects/Ex3_ClickCounter.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 9.3
public class Ex3_ClickCounter_Test extends Ex3_ClickCounter {

    static void tests() {
        ClickCounter a = new ClickCounter(), b = new ClickCounter();
        check("new counter", a.get(), 0);
        a.click(); a.click(); a.click(); b.click();
        check("a after 3 clicks", a.get(), 3);
        check("b after 1 click", b.get(), 1);
        a.reset();
        check("a after reset", a.get(), 0);
        check("b not affected", b.get(), 1);
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L09E3";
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
        System.out.println("L09E3  Each object has its own state");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L09E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
