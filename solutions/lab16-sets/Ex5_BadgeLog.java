// Lab 16 · Exercise 5 of 5 · Boss
// TITLE: Boss: badge log (Karat classic)
// TASK: records[i] = {name, "enter" or "exit"}, in time order. Everyone starts outside.
// TASK: Return two SORTED lists:
// TASK:   [0] people who entered without exiting (entered while already inside, or still inside at the end)
// TASK:   [1] people who exited without entering (exited while outside)
// HINT: Set<String> inside. inside.add(name) returns false if they were already in; inside.remove(name) returns false if they weren't.
// RUN:  java solutions/lab16-sets/Ex5_BadgeLog.java      (from the java-hands-on folder)
// Or:   python check.py 16.5   (runs it and records your progress)
import java.util.*;

public class Ex5_BadgeLog {

    static List<List<String>> badgeProblems(String[][] records) {
        Set<String> inside = new HashSet<>();
        Set<String> noExit = new TreeSet<>(), noEnter = new TreeSet<>();
        for (String[] r : records) {
            String name = r[0];
            if (r[1].equals("enter")) {
                if (!inside.add(name)) noExit.add(name);
            } else {
                if (!inside.remove(name)) noEnter.add(name);
            }
        }
        noExit.addAll(inside);
        return List.of(new ArrayList<>(noExit), new ArrayList<>(noEnter));
    }

    static void tests() {
        String[][] log = {
                {"Ravi", "enter"}, {"Mei", "exit"}, {"Ravi", "exit"}, {"Ana", "enter"},
                {"Ana", "enter"}, {"Ana", "exit"}, {"Joe", "enter"}, {"Mei", "enter"}, {"Mei", "exit"}};
        List<List<String>> bp = badgeProblems(log);
        check("entered without exiting", bp.get(0), "[Ana, Joe]");
        check("exited without entering", bp.get(1), "[Mei]");
        check("clean log", badgeProblems(new String[][]{{"Ana", "enter"}, {"Ana", "exit"}}), "[[], []]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L16E5";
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
        System.out.println("L16E5  Boss: badge log (Karat classic)");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L16E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
