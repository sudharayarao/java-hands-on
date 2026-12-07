// Lab 12 · Exercise 3 of 5 · Medium
// TITLE: Default methods in an interface
// TASK: Discount has one abstract method, apply(price), and a default method applyTwice(price) that applies it twice.
// TASK: Write applyTwice, and make TenPercentOff take 10% off: apply(100) -> 90.0, applyTwice(100) -> 81.0.
// RUN:  java lab12-interfaces-and-abstract/Ex3_DefaultMethod.java      (from the java-hands-on folder)
// Or:   python check.py 12.3   (runs it and records your progress)
public class Ex3_DefaultMethod {

    interface Discount {
        double apply(double price);

        default double applyTwice(double price) {
            // TODO: write your code here
            return 0;
        }
    }

    static class TenPercentOff implements Discount {
        public double apply(double price) {
            // TODO: write your code here
            return price;
        }
    }

    static void tests() {
        Discount d = new TenPercentOff();
        check("apply(100)", d.apply(100), 90.0);
        check("applyTwice(100)", String.format("%.1f", d.applyTwice(100)), "81.0");
        Discount fiveOff = price -> price - 5;   // a one-method interface can be a lambda (Lab 19!)
        check("default works for any Discount", fiveOff.applyTwice(20), 10.0);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L12E3";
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
        System.out.println("L12E3  Default methods in an interface");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L12E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
