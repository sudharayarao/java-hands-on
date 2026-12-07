// Lab 01 · Exercise 3 of 5 · Medium
// TITLE: print vs println
// TASK: Make countdown() print   3 2 1 Go!   on ONE line.
// TASK: Use System.out.print(...) for "3 ", "2 ", "1 " and System.out.println(...) for "Go!".
// HINT: print stays on the same line; println moves to the next line after printing.
// RUN:  java solutions/lab01-hello-java/Ex3_PrintVsPrintln.java      (from the java-hands-on folder)
// Or:   python check.py 1.3   (runs it and records your progress)
public class Ex3_PrintVsPrintln {

    static void countdown() {
        System.out.print("3 ");
        System.out.print("2 ");
        System.out.print("1 ");
        System.out.println("Go!");
    }

    static void tests() {
        String out = captureOut(() -> countdown());
        check("all on one line", out.strip(), "3 2 1 Go!");
        check("ends with a new line", out.endsWith("\n"), true);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L01E3";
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
        System.out.println("L01E3  print vs println");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L01E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
