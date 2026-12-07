// Lab 10 · Exercise 2 of 5 · Easy
// TITLE: static: shared by every object
// TASK: Each new Ticket gets the next number: the first is 1, then 2, then 3...
// TASK: Ticket.issued (static) counts how many tickets were made in total.
// HINT: static fields belong to the CLASS, not to one object. In the constructor: issued++; number = issued;
// RUN:  java solutions/lab10-encapsulation-and-static/Ex2_TicketNumbers.java      (from the java-hands-on folder)
// Or:   python check.py 10.2   (runs it and records your progress)
public class Ex2_TicketNumbers {

    static class Ticket {
        static int issued = 0;
        int number;

        Ticket() {
            issued++;
            number = issued;
        }
    }

    static void tests() {
        Ticket a = new Ticket(), b = new Ticket(), c = new Ticket();
        check("first ticket", a.number, 1);
        check("second ticket", b.number, 2);
        check("third ticket", c.number, 3);
        check("Ticket.issued", Ticket.issued, 3);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L10E2";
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
        System.out.println("L10E2  static: shared by every object");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L10E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
