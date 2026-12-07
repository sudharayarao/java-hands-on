// Lab 13 · Exercise 2 of 5 · Easy
// TITLE: finally always runs
// TASK: divideReport(a, b) builds a log. In try: append "result=" + (a / b).
// TASK: catch ArithmeticException (dividing by zero): append "error". In finally: append ";done".
// TASK: divideReport(10, 2) -> "result=5;done"   divideReport(1, 0) -> "error;done"
// HINT: Do the division BEFORE appending anything, or "result=" sneaks into the log before the crash.
// RUN:  java solutions/lab13-exceptions/Ex2_FinallyAlwaysRuns.java      (from the java-hands-on folder)
// Or:   python check.py 13.2   (runs it and records your progress)
public class Ex2_FinallyAlwaysRuns {

    static String divideReport(int a, int b) {
        StringBuilder log = new StringBuilder();
        try {
            log.append("result=" + (a / b));
        } catch (ArithmeticException e) {
            log.append("error");
        } finally {
            log.append(";done");
        }
        return log.toString();
    }

    static void tests() {
        check("divideReport(10, 2)", outcome(() -> divideReport(10, 2)), "result=5;done");
        check("divideReport(1, 0)", outcome(() -> divideReport(1, 0)), "error;done");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L13E2";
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
        System.out.println("L13E2  finally always runs");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L13E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
