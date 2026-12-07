// Lab 08 · Exercise 3 of 5 · Medium
// TITLE: Pass-by-value puzzle (predict, don't run)
// TASK: Read this code and work out what it prints, WITHOUT running it:
// TASK:     static void change(int x, int[] arr) { x = 99; arr[0] = 99; }
// TASK:     int x = 5;  int[] arr = {5};
// TASK:     change(x, arr);
// TASK:     System.out.println("x=" + x + ", arr[0]=" + arr[0]);
// TASK: Return the printed text from predict().
// HINT: Java copies the VALUE into the parameter. For an array, the value copied is the address of the same array.
// RUN:  java lab08-methods-and-recursion/Ex3_PassByValue.java      (from the java-hands-on folder)
// Or:   python check.py 8.3   (runs it and records your progress)
public class Ex3_PassByValue {

    static String predict() {
        // TODO: write your code here
        return "x=?, arr[0]=?";
    }

    static void tests() {
        check("what it prints", predict(), "x=5, arr[0]=99");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L08E3";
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
        System.out.println("L08E3  Pass-by-value puzzle (predict, don't run)");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L08E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
