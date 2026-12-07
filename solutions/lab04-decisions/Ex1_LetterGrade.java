// Lab 04 · Exercise 1 of 5 · Warm-up
// TITLE: Letter grade
// TASK: grade(score): 90 and up "A", 80 and up "B", 70 and up "C", 60 and up "D", otherwise "F".
// HINT: if / else if / else, checking the biggest number first.
// RUN:  java solutions/lab04-decisions/Ex1_LetterGrade.java      (from the java-hands-on folder)
// Or:   python check.py 4.1   (runs it and records your progress)
public class Ex1_LetterGrade {

    static String grade(int score) {
        if (score >= 90) return "A";
        else if (score >= 80) return "B";
        else if (score >= 70) return "C";
        else if (score >= 60) return "D";
        else return "F";
    }

    static void tests() {
        check("grade(95)", grade(95), "A");
        check("grade(90)", grade(90), "A");
        check("grade(85)", grade(85), "B");
        check("grade(70)", grade(70), "C");
        check("grade(61)", grade(61), "D");
        check("grade(12)", grade(12), "F");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L04E1";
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
        System.out.println("L04E1  Letter grade");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L04E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
