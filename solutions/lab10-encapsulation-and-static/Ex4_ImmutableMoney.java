// Lab 10 · Exercise 4 of 5 · Challenge
// TITLE: An immutable Money class
// TASK: Money never changes after it is made (like String). plus(other) returns a NEW Money.
// TASK: toString() shows dollars: new Money(1234) -> "$12.34", new Money(5) -> "$0.05".
// HINT: private final long cents;   String.format("$%d.%02d", cents / 100, cents % 100)
// RUN:  java solutions/lab10-encapsulation-and-static/Ex4_ImmutableMoney.java      (from the java-hands-on folder)
// Or:   python check.py 10.4   (runs it and records your progress)
public class Ex4_ImmutableMoney {

    static final class Money {
        private final long cents;

        Money(long cents) {
            this.cents = cents;
        }

        long cents() {
            return cents;
        }

        Money plus(Money other) {
            return new Money(cents + other.cents);
        }

        @Override
        public String toString() {
            return String.format("$%d.%02d", cents / 100, cents % 100);
        }
    }

    static void tests() {
        Money a = new Money(1234), b = new Money(5);
        check("a", a, "$12.34");
        check("b", b, "$0.05");
        Money c = a.plus(b);
        check("a.plus(b)", c, "$12.39");
        check("a is unchanged", a, "$12.34");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L10E4";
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
        System.out.println("L10E4  An immutable Money class");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L10E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
