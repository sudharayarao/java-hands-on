// Lab 01 · Exercise 1 of 5 · Warm-up
// TITLE: Say hello
// TASK: Make sayHello() print exactly:  Hello, Java!
// HINT: System.out.println("...");
// RUN:  java solutions/lab01-hello-java/Ex1_SayHello.java      (from the java-hands-on folder)
// Or:   python check.py 1.1   (runs it and records your progress)
public class Ex1_SayHello {

    static void sayHello() {
        System.out.println("Hello, Java!");
    }

    static void tests() {
        check("sayHello() prints Hello, Java!", captureOut(() -> sayHello()).strip(), "Hello, Java!");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L01E1";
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
        System.out.println("L01E1  Say hello");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L01E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
