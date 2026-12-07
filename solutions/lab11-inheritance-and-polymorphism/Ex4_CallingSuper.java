// Lab 11 · Exercise 4 of 5 · Challenge
// TITLE: Reuse the parent's method with super.
// TASK: SavingsAccount overrides describe() to ADD to what Account says, not replace it:
// TASK: Account says "Account A1", SavingsAccount says "Account A1 (savings, 4.0%)".
// HINT: return super.describe() + " (savings, " + rate + "%)";
// RUN:  java solutions/lab11-inheritance-and-polymorphism/Ex4_CallingSuper.java      (from the java-hands-on folder)
// Or:   python check.py 11.4   (runs it and records your progress)
public class Ex4_CallingSuper {

    static class Account {
        String id;
        Account(String id) { this.id = id; }

        String describe() {
            return "Account " + id;
        }
    }

    static class SavingsAccount extends Account {
        double rate;
        SavingsAccount(String id, double rate) {
            super(id);
            this.rate = rate;
        }

        @Override
        String describe() {
            return super.describe() + " (savings, " + rate + "%)";
        }
    }

    static void tests() {
        check("Account", new Account("A1").describe(), "Account A1");
        check("SavingsAccount", new SavingsAccount("A1", 4.0).describe(), "Account A1 (savings, 4.0%)");
        Account a = new SavingsAccount("B7", 2.5);
        check("through an Account variable", a.describe(), "Account B7 (savings, 2.5%)");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L11E4";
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
        System.out.println("L11E4  Reuse the parent's method with super.");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L11E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
