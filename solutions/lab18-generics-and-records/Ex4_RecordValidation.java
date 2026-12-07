// Lab 18 · Exercise 4 of 5 · Challenge
// TITLE: A record that checks its data
// TASK: Txn(account, cents) is a record. Add a COMPACT constructor that throws IllegalArgumentException:
// TASK:   "account is required" if account is null or blank;   "amount can't be 0" if cents == 0.
// TASK: Also add isCredit(): true when cents > 0.
// HINT: record Txn(String account, long cents) { Txn { if (...) throw ...; } }
// RUN:  java solutions/lab18-generics-and-records/Ex4_RecordValidation.java      (from the java-hands-on folder)
// Or:   python check.py 18.4   (runs it and records your progress)
public class Ex4_RecordValidation {

    record Txn(String account, long cents) {
        Txn {
            if (account == null || account.isBlank()) throw new IllegalArgumentException("account is required");
            if (cents == 0) throw new IllegalArgumentException("amount can't be 0");
        }

        boolean isCredit() {
            return cents > 0;
        }
    }

    static void tests() {
        check("valid", outcome(() -> new Txn("A1", 500)), "Txn[account=A1, cents=500]");
        check("credit", outcome(() -> new Txn("A1", 500).isCredit()), "true");
        check("debit", outcome(() -> new Txn("A1", -20).isCredit()), "false");
        check("blank account", outcome(() -> new Txn(" ", 5)), "IllegalArgumentException: account is required");
        check("zero amount", outcome(() -> new Txn("A1", 0)), "IllegalArgumentException: amount can't be 0");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L18E4";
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
        System.out.println("L18E4  A record that checks its data");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L18E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
