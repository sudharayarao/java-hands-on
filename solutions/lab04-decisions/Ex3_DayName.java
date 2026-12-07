// Lab 04 · Exercise 3 of 5 · Medium
// TITLE: Day name with switch
// TASK: dayName(1) is "Monday" ... dayName(7) is "Sunday". Anything else is "Invalid".
// HINT: return switch (d) { case 1 -> "Monday"; ... default -> "Invalid"; };
// RUN:  java solutions/lab04-decisions/Ex3_DayName.java      (from the java-hands-on folder)
// Or:   python check.py 4.3   (runs it and records your progress)
public class Ex3_DayName {

    static String dayName(int d) {
        return switch (d) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Invalid";
        };
    }

    static void tests() {
        check("dayName(1)", dayName(1), "Monday");
        check("dayName(5)", dayName(5), "Friday");
        check("dayName(7)", dayName(7), "Sunday");
        check("dayName(0)", dayName(0), "Invalid");
        check("dayName(8)", dayName(8), "Invalid");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L04E3";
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
        System.out.println("L04E3  Day name with switch");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L04E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
