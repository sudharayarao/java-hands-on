// The checks for lab09-classes-and-objects/Ex4_BankAccount.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 9.4
public class Ex4_BankAccount_Test extends Ex4_BankAccount {

    static void tests() {
        Account acc = new Account("A1", 100);
        acc.deposit(50);
        check("deposit 50", acc.balance, 150);
        acc.deposit(-10);
        check("negative deposit ignored", acc.balance, 150);
        check("withdraw 120 ok", acc.withdraw(120), true);
        check("balance now 30", acc.balance, 30);
        check("withdraw 31 refused", acc.withdraw(31), false);
        check("balance still 30", acc.balance, 30);
        check("withdraw 0 refused", acc.withdraw(0), false);
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L09E4";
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
        System.out.println("L09E4  Bank account object");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L09E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
