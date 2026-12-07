// Lab 08 · Exercise 2 of 5 · Easy
// TITLE: Same name, different parameters
// TASK: Fill in the three add methods. Java picks one by the arguments you pass (that's overloading):
// TASK:   add(2, 3) -> 5     add(1, 2, 3) -> 6     add("Ja", "va") -> "Java"
// RUN:  java lab08-methods-and-recursion/Ex2_Overloading.java      (from the java-hands-on folder)
// Or:   python check.py 8.2   (runs it and records your progress)
public class Ex2_Overloading {

    static int add(int a, int b) {
        // TODO: write your code here
        return 0;
    }

    static int add(int a, int b, int c) {
        // TODO: write your code here
        return 0;
    }

    static String add(String a, String b) {
        // TODO: write your code here
        return "";
    }

    static void tests() {
        check("add(2, 3)", add(2, 3), 5);
        check("add(1, 2, 3)", add(1, 2, 3), 6);
        check("add(\"Ja\", \"va\")", add("Ja", "va"), "Java");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L08E2";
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
        System.out.println("L08E2  Same name, different parameters");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L08E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
