// Lab 02 · Exercise 3 of 5 · Medium
// TITLE: Casting between types
// TASK: toWholeRupees(99.99) returns 99: cast the double to int (casting cuts off the decimals, it doesn't round).
// TASK: percent(1, 4) returns 25.0: part out of whole as a percentage, as a double.
// HINT: (int) amount     and     part * 100.0 / whole
// RUN:  java lab02-variables-and-types/Ex3_Casting.java      (from the java-hands-on folder)
// Or:   python check.py 2.3   (runs it and records your progress)
public class Ex3_Casting {

    static int toWholeRupees(double amount) {
        // TODO: write your code here
        return 0;
    }

    static double percent(int part, int whole) {
        // TODO: write your code here
        return 0;
    }

    static void tests() {
        check("toWholeRupees(99.99)", toWholeRupees(99.99), 99);
        check("toWholeRupees(5.0)", toWholeRupees(5.0), 5);
        check("percent(1, 4)", percent(1, 4), 25.0);
        check("percent(3, 8)", percent(3, 8), 37.5);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L02E3";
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
        System.out.println("L02E3  Casting between types");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L02E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
