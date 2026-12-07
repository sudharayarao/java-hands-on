// Lab 12 · Exercise 5 of 5 · Boss
// TITLE: Boss: try payment methods in order
// TASK: A PaymentMethod tries to pay(cents) and returns true if it worked.
// TASK:   Card has a credit limit: it pays while the total charged stays within the limit.
// TASK:   Wallet has a balance: it pays if the balance covers it (and the balance goes down).
// TASK: checkout(cents, methods...) tries each method in order and returns the name() of the first that pays,
// TASK: or "DECLINED" if none can.
// RUN:  java solutions/lab12-interfaces-and-abstract/Ex5_PaymentChain.java      (from the java-hands-on folder)
// Or:   python check.py 12.5   (runs it and records your progress)
public class Ex5_PaymentChain {

    interface PaymentMethod {
        boolean pay(long cents);
        String name();
    }

    static class Card implements PaymentMethod {
        long limit, charged;
        Card(long limit) { this.limit = limit; }
        public String name() { return "Card"; }

        public boolean pay(long cents) {
            if (charged + cents > limit) return false;
            charged += cents;
            return true;
        }
    }

    static class Wallet implements PaymentMethod {
        long balance;
        Wallet(long balance) { this.balance = balance; }
        public String name() { return "Wallet"; }

        public boolean pay(long cents) {
            if (cents > balance) return false;
            balance -= cents;
            return true;
        }
    }

    static String checkout(long cents, PaymentMethod... methods) {
        for (PaymentMethod m : methods) {
            if (m.pay(cents)) return m.name();
        }
        return "DECLINED";
    }

    static void tests() {
        Wallet w = new Wallet(1000);
        Card c = new Card(5000);
        check("800 from wallet", checkout(800, w, c), "Wallet");
        check("wallet left", w.balance, 200);
        check("800 again: card", checkout(800, w, c), "Card");
        check("4500 more: declined", checkout(4500, w, c), "DECLINED");
        check("200 from wallet", checkout(200, w, c), "Wallet");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L12E5";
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
        System.out.println("L12E5  Boss: try payment methods in order");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L12E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
