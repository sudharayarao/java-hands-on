// Lab 12 · Exercise 4 of 5 · Challenge
// TITLE: One class, two interfaces
// TASK: Invoice implements BOTH Payable and Printable (a class can extend only one class, but implement many interfaces).
// TASK: amountDue() returns the cents; print() returns "Invoice INV-7: $25.00".
// TASK: totalDue(items) adds up amountDue() for any Payables.
// RUN:  java solutions/lab12-interfaces-and-abstract/Ex4_TwoInterfaces.java      (from the java-hands-on folder)
// Or:   python check.py 12.4   (runs it and records your progress)
public class Ex4_TwoInterfaces {

    interface Payable { long amountDue(); }
    interface Printable { String print(); }

    static class Invoice implements Payable, Printable {
        String number;
        long cents;
        Invoice(String number, long cents) { this.number = number; this.cents = cents; }

        public long amountDue() {
            return cents;
        }

        public String print() {
            return String.format("Invoice %s: $%d.%02d", number, cents / 100, cents % 100);
        }
    }

    static long totalDue(Payable[] items) {
        long total = 0;
        for (Payable p : items) total += p.amountDue();
        return total;
    }

    static void tests() {
        Invoice a = new Invoice("INV-7", 2500), b = new Invoice("INV-8", 1999);
        check("print()", a.print(), "Invoice INV-7: $25.00");
        check("amountDue()", b.amountDue(), 1999);
        check("totalDue", totalDue(new Payable[]{a, b}), 4499);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L12E4";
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
        System.out.println("L12E4  One class, two interfaces");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L12E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
