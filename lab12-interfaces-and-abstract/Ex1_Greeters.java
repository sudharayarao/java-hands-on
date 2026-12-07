// Lab 12 · Exercise 1 of 5 · Warm-up
// TITLE: Implement an interface
// TASK: Greeter is an interface: a promise that a class has greet(name).
// TASK: English greets "Hello, Ana!" and Spanish greets "Hola, Ana!".
// RUN:  java lab12-interfaces-and-abstract/Ex1_Greeters.java      (from the java-hands-on folder)
// Or:   python check.py 12.1   (runs it and records your progress)
public class Ex1_Greeters {

    interface Greeter {
        String greet(String name);
    }

    static class English implements Greeter {
        public String greet(String name) {
            // TODO: write your code here
            return "";
        }
    }

    static class Spanish implements Greeter {
        public String greet(String name) {
            // TODO: write your code here
            return "";
        }
    }

    static void tests() {
        Greeter g = new English();
        check("English", g.greet("Ana"), "Hello, Ana!");
        g = new Spanish();
        check("Spanish", g.greet("Ana"), "Hola, Ana!");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L12E1";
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
        System.out.println("L12E1  Implement an interface");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L12E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
