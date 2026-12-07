// Lab 01 · Exercise 2 of 5 · Easy
// TITLE: Two lines about me
// TASK: Make introduce() print two lines:
// TASK:     My name is Sudha
// TASK:     I am learning Java
// HINT: One println per line.
// RUN:  java solutions/lab01-hello-java/Ex2_TwoLines.java      (from the java-hands-on folder)
// Or:   python check.py 1.2   (runs it and records your progress)
public class Ex2_TwoLines {

    static void introduce() {
        System.out.println("My name is Sudha");
        System.out.println("I am learning Java");
    }

    static void tests() {
        check("two lines", captureOut(() -> introduce()).strip(), "My name is Sudha\nI am learning Java");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L01E2";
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
        System.out.println("L01E2  Two lines about me");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L01E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
