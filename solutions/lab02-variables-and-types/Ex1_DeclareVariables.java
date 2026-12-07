// Lab 02 · Exercise 1 of 5 · Warm-up
// TITLE: Four boxes, four types
// TASK: Inside profile(), declare four variables:
// TASK:   a String city = "Hyderabad", an int year = 2026, a double price = 49.99, a boolean isFun = true.
// TASK: Return them joined with "|":   Hyderabad|2026|49.99|true
// HINT: return city + "|" + year + "|" + price + "|" + isFun;
// RUN:  java solutions/lab02-variables-and-types/Ex1_DeclareVariables.java      (from the java-hands-on folder)
// Or:   python check.py 2.1   (runs it and records your progress)
public class Ex1_DeclareVariables {

    static String profile() {
        String city = "Hyderabad";
        int year = 2026;
        double price = 49.99;
        boolean isFun = true;
        return city + "|" + year + "|" + price + "|" + isFun;
    }

    static void tests() {
        check("profile()", profile(), "Hyderabad|2026|49.99|true");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L02E1";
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
        System.out.println("L02E1  Four boxes, four types");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L02E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
