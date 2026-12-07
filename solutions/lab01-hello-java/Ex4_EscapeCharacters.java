// Lab 01 · Exercise 4 of 5 · Challenge
// TITLE: Quotes and backslashes
// TASK: Make quote() print these two lines exactly:
// TASK:     Java said "Hello!"
// TASK:     Path: C:\java
// HINT: Inside a String, write \" for a quote and \\ for one backslash.
// RUN:  java solutions/lab01-hello-java/Ex4_EscapeCharacters.java      (from the java-hands-on folder)
// Or:   python check.py 1.4   (runs it and records your progress)
public class Ex4_EscapeCharacters {

    static void quote() {
        System.out.println("Java said \"Hello!\"");
        System.out.println("Path: C:\\java");
    }

    static void tests() {
        check("quote and path", captureOut(() -> quote()).strip(), "Java said \"Hello!\"\nPath: C:\\java");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L01E4";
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
        System.out.println("L01E4  Quotes and backslashes");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L01E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
