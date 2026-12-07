// Lab 19 · Exercise 5 of 5 · Boss
// TITLE: Boss: a full stream pipeline
// TASK: Lines are "date,account,amount". Only deposits count (amount > 0).
// TASK: topDepositors(lines, n) returns the n accounts with the biggest deposit totals as "ACCOUNT=total",
// TASK: biggest first, ties by account A-Z. Do it with streams.
// HINT: map each line to its parts, filter, groupingBy(account, summingLong(amount)), then stream the entrySet and sort.
// RUN:  java solutions/lab19-lambdas-and-streams/Ex5_TopDepositors.java      (from the java-hands-on folder)
// Or:   python check.py 19.5   (runs it and records your progress)
import java.util.*;
import java.util.stream.*;

public class Ex5_TopDepositors {

    static List<String> topDepositors(List<String> lines, int n) {
        Map<String, Long> totals = lines.stream()
                .map(l -> l.split(","))
                .filter(p -> Long.parseLong(p[2].trim()) > 0)
                .collect(Collectors.groupingBy(p -> p[1].trim(), Collectors.summingLong(p -> Long.parseLong(p[2].trim()))));
        return totals.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
                .limit(n)
                .map(e -> e.getKey() + "=" + e.getValue())
                .toList();
    }

    static void tests() {
        List<String> lines = List.of(
                "2026-01-02,A1,500", "2026-01-03,B2,300", "2026-01-03,A1,-200",
                "2026-01-04,C3,800", "2026-01-05,B2,500", "2026-01-06,D4,100");
        check("top 2", topDepositors(lines, 2), "[B2=800, C3=800]");
        check("top 3", topDepositors(lines, 3), "[B2=800, C3=800, A1=500]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L19E5";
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
        System.out.println("L19E5  Boss: a full stream pipeline");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L19E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
