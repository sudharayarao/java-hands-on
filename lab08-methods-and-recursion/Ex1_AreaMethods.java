// Lab 08 · Exercise 1 of 5 · Warm-up
// TITLE: Write your own methods
// TASK: circleArea(r) returns pi * r * r.  rectangleArea(w, h) returns w * h.
// HINT: Math.PI is pi. A method's return type (double) says what it hands back.
// RUN:  java lab08-methods-and-recursion/Ex1_AreaMethods.java      (from the java-hands-on folder)
// Or:   python check.py 8.1   (runs it and records your progress)
public class Ex1_AreaMethods {

    static double circleArea(double r) {
        // TODO: write your code here
        return 0;
    }

    static double rectangleArea(double w, double h) {
        // TODO: write your code here
        return 0;
    }

    static void tests() {
        check("circleArea(1)", String.format("%.2f", circleArea(1)), "3.14");
        check("circleArea(2)", String.format("%.2f", circleArea(2)), "12.57");
        check("rectangleArea(3, 4.5)", rectangleArea(3, 4.5), 13.5);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L08E1";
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
        System.out.println("L08E1  Write your own methods");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L08E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
