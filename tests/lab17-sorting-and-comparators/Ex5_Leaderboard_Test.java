// The checks for lab17-sorting-and-comparators/Ex5_Leaderboard.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 17.5
import java.util.*;
public class Ex5_Leaderboard_Test extends Ex5_Leaderboard {

    static void tests() {
        List<String> scores = List.of("Ana,100", "Ben,80", "Ana,150", "Cy,120", "Ben,90", "Dee,250");
        check("leaderboard", leaderboard(scores), "[1. Ana (250), 2. Dee (250), 3. Ben (170), 4. Cy (120)]");
        check("empty", leaderboard(List.of()), "[]");
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L17E5";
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
        System.out.println("L17E5  Boss: leaderboard");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L17E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
