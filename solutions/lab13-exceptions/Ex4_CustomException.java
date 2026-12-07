// Lab 13 · Exercise 4 of 5 · Challenge
// TITLE: A custom checked exception
// TASK: InsufficientFundsException extends Exception (so it is CHECKED: callers must catch or declare it).
// TASK: Its constructor stores shortBy and passes the message "short by <shortBy>" to super(...).
// TASK: withdraw(balance, amount) throws it when amount > balance, otherwise returns the new balance.
// HINT: super(...) must be the FIRST line in the constructor.
// RUN:  java solutions/lab13-exceptions/Ex4_CustomException.java      (from the java-hands-on folder)
// Or:   python check.py 13.4   (runs it and records your progress)
public class Ex4_CustomException {

    static class InsufficientFundsException extends Exception {
        final long shortBy;

        InsufficientFundsException(long shortBy) {
            super("short by " + shortBy);
            this.shortBy = shortBy;
        }
    }

    static long withdraw(long balance, long amount) throws InsufficientFundsException {
        if (amount > balance) throw new InsufficientFundsException(amount - balance);
        return balance - amount;
    }

    static void tests() {
        check("withdraw(100, 40)", outcome(() -> withdraw(100, 40)), "60");
        check("withdraw(100, 130)", outcome(() -> withdraw(100, 130)), "InsufficientFundsException: short by 30");
        long shortBy = -1;
        try {
            withdraw(50, 75);
        } catch (InsufficientFundsException e) {
            shortBy = e.shortBy;
        }
        check("e.shortBy", shortBy, 25);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L13E4";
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
        System.out.println("L13E4  A custom checked exception");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L13E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
