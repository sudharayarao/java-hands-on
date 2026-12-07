// Lab 15 · Exercise 4 of 5 · Challenge
// TITLE: Balances from a feed
// TASK: Each line is "accountId,amount" (amounts can be negative). balances(feed) returns the final balance
// TASK: per account, sorted by account id. Every account starts at 0.
// HINT: Long.parseLong(parts[1].trim()) and balances.merge(id, amount, Long::sum)
// RUN:  java solutions/lab15-hashmap/Ex4_Balances.java      (from the java-hands-on folder)
// Or:   python check.py 15.4   (runs it and records your progress)
import java.util.*;

public class Ex4_Balances {

    static Map<String, Long> balances(List<String> feed) {
        Map<String, Long> out = new TreeMap<>();
        for (String line : feed) {
            String[] parts = line.split(",");
            out.merge(parts[0].trim(), Long.parseLong(parts[1].trim()), Long::sum);
        }
        return out;
    }

    static void tests() {
        check("feed", balances(List.of("A1,100", "B2,50", "A1,-150", "C3,-5", "B2,-20", "A1,80")),
                "{A1=30, B2=30, C3=-5}");
        check("empty feed", balances(List.of()), "{}");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L15E4";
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
        System.out.println("L15E4  Balances from a feed");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L15E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
