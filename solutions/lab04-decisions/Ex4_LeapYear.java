// Lab 04 · Exercise 4 of 5 · Challenge
// TITLE: Leap year
// TASK: isLeap(year) is true when the year divides by 4, EXCEPT years that divide by 100,
// TASK: EXCEPT years that divide by 400 (those are leap years again). 2000 yes, 1900 no, 2024 yes, 2023 no.
// HINT: Combine with && and ||:  year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)
// RUN:  java solutions/lab04-decisions/Ex4_LeapYear.java      (from the java-hands-on folder)
// Or:   python check.py 4.4   (runs it and records your progress)
public class Ex4_LeapYear {

    static boolean isLeap(int year) {
        return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
    }

    static void tests() {
        check("isLeap(2024)", isLeap(2024), true);
        check("isLeap(2023)", isLeap(2023), false);
        check("isLeap(1900)", isLeap(1900), false);
        check("isLeap(2000)", isLeap(2000), true);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L04E4";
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
        System.out.println("L04E4  Leap year");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L04E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
