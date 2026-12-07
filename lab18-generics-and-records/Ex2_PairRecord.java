// Lab 18 · Exercise 2 of 5 · Easy
// TITLE: Records: data classes in one line
// TASK: Pair is a generic record. A record gets its constructor, first(), second(), equals, hashCode and toString for free.
// TASK: Add swap(), which returns a new Pair with the two values swapped.
// TASK: new Pair<>("a", 1).swap() -> Pair[first=1, second=a]
// RUN:  java lab18-generics-and-records/Ex2_PairRecord.java      (from the java-hands-on folder)
// Or:   python check.py 18.2   (runs it and records your progress)
public class Ex2_PairRecord {

    record Pair<A, B>(A first, B second) {
        Pair<B, A> swap() {
            // TODO: write your code here
            return null;
        }
    }

    static void tests() {
        Pair<String, Integer> p = new Pair<>("a", 1);
        check("toString is free", p, "Pair[first=a, second=1]");
        check("equals is free", p.equals(new Pair<>("a", 1)), true);
        check("swap()", p.swap(), "Pair[first=1, second=a]");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L18E2";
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
        System.out.println("L18E2  Records: data classes in one line");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L18E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
