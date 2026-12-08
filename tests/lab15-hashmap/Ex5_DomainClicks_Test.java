// The checks for lab15-hashmap/Ex5_DomainClicks.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 15.5
import java.util.*;
public class Ex5_DomainClicks_Test extends Ex5_DomainClicks {

    static void tests() {
        Map<String, Integer> c = domainCounts(List.of("900,google.com", "60,mail.yahoo.com", "10,mobile.sports.yahoo.com", "40,sports.yahoo.com"));
        check("com", c.get("com"), 1010);
        check("yahoo.com", c.get("yahoo.com"), 110);
        check("sports.yahoo.com", c.get("sports.yahoo.com"), 50);
        check("everything", c, "{com=1010, google.com=900, mail.yahoo.com=60, mobile.sports.yahoo.com=10, sports.yahoo.com=50, yahoo.com=110}");
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L15E5";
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
        System.out.println("L15E5  Boss: clicks per domain (Karat classic)");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L15E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
