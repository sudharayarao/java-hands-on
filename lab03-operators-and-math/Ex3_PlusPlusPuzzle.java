// Lab 03 · Exercise 3 of 5 · Medium
// TITLE: The ++ puzzle (predict, don't run)
// TASK: Read this code and work out a, b and x at the end, WITHOUT running it:
// TASK:     int x = 5;
// TASK:     int a = x++;   // post-increment
// TASK:     int b = ++x;   // pre-increment
// TASK: Return your answer as new int[]{a, b, x}.
// HINT: x++ hands over the OLD value, then adds 1. ++x adds 1 first, then hands over the NEW value.
// RUN:  java lab03-operators-and-math/Ex3_PlusPlusPuzzle.java      (from the java-hands-on folder)
// Or:   python check.py 3.3   (runs it and records your progress)
public class Ex3_PlusPlusPuzzle {

    static int[] predict() {
        // TODO: write your code here
        return new int[]{0, 0, 0};
    }

    static void tests() {
        check("{a, b, x}", java.util.Arrays.toString(predict()), "[5, 7, 7]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L03E3";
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
        System.out.println("L03E3  The ++ puzzle (predict, don't run)");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L03E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
