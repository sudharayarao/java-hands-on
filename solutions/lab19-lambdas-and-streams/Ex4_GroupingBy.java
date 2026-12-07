// Lab 19 · Exercise 4 of 5 · Challenge
// TITLE: groupingBy: count per group
// TASK: countPositiveByProduct(accounts) counts accounts with balance > 0 for each product, sorted by product.
// TASK: (This is a real Karat quick-fire question.)
// HINT: .filter(...).collect(Collectors.groupingBy(Account::product, TreeMap::new, Collectors.counting()))
// RUN:  java solutions/lab19-lambdas-and-streams/Ex4_GroupingBy.java      (from the java-hands-on folder)
// Or:   python check.py 19.4   (runs it and records your progress)
import java.util.*;
import java.util.stream.*;

public class Ex4_GroupingBy {

    record Account(String id, String product, long balance) { }

    static Map<String, Long> countPositiveByProduct(List<Account> accounts) {
        return accounts.stream()
                .filter(a -> a.balance() > 0)
                .collect(Collectors.groupingBy(Account::product, TreeMap::new, Collectors.counting()));
    }

    static void tests() {
        List<Account> accts = List.of(
                new Account("1", "SAVINGS", 500), new Account("2", "CHECKING", 0),
                new Account("3", "SAVINGS", 20), new Account("4", "CD", 1000),
                new Account("5", "CHECKING", 75), new Account("6", "CD", -5));
        check("per product", countPositiveByProduct(accts), "{CD=1, CHECKING=1, SAVINGS=2}");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L19E4";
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
        System.out.println("L19E4  groupingBy: count per group");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L19E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
