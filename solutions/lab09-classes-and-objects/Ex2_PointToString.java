// Lab 09 · Exercise 2 of 5 · Easy
// TITLE: A nice toString()
// TASK: Add a toString() method to Point so printing it shows "(x, y)", e.g. "(3, -4)".
// TASK: Without it, Java prints something like Ex2_PointToString$Point@1b6d3586.
// HINT: @Override public String toString() { return ...; }
// RUN:  java solutions/lab09-classes-and-objects/Ex2_PointToString.java      (from the java-hands-on folder)
// Or:   python check.py 9.2   (runs it and records your progress)
public class Ex2_PointToString {

    static class Point {
        int x, y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    static void tests() {
        check("new Point(3, -4)", new Point(3, -4), "(3, -4)");
        check("new Point(0, 0)", "" + new Point(0, 0), "(0, 0)");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L09E2";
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
        System.out.println("L09E2  A nice toString()");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L09E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
