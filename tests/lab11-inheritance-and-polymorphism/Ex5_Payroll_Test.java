// The checks for lab11-inheritance-and-polymorphism/Ex5_Payroll.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 11.5
public class Ex5_Payroll_Test extends Ex5_Payroll {

    static void tests() {
        Employee[] staff = {
                new Salaried("Asha", 5000),
                new Hourly("Ben", 20, 45),
                new Commissioned("Chen", 3000, 40000)};
        check("Hourly 20/h x 45h", staff[1].pay(), 950.0);
        check("Commissioned 3000 + 10% of 40000", staff[2].pay(), 7000.0);
        check("totalPayroll", totalPayroll(staff), 12950.0);
        check("topEarner", topEarner(staff), "Chen");
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L11E5";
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
        System.out.println("L11E5  Boss: payroll");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L11E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
