// Lab 18 · Exercise 1 of 5 · Warm-up
// TITLE: A box for any type
// TASK: Box<T> holds one value of ANY type T. Finish get() and isEmpty() (true when the value is null).
// TASK: new Box<>("tea").get() -> "tea";   new Box<Integer>(null).isEmpty() -> true
// RUN:  java lab18-generics-and-records/Ex1_GenericBox.java      (from the java-hands-on folder)
// Or:   python check.py 18.1   (runs it and records your progress)
public class Ex1_GenericBox {

    static class Box<T> {
        private final T value;

        Box(T value) {
            this.value = value;
        }

        T get() {
            // TODO: write your code here
            return null;
        }

        boolean isEmpty() {
            // TODO: write your code here
            return false;
        }
    }

    static void tests() {
        Box<String> s = new Box<>("tea");
        Box<Integer> n = new Box<>(42);
        Box<Integer> none = new Box<>(null);
        check("string box", s.get(), "tea");
        check("integer box + 1", outcome(() -> n.get() + 1), "43");
        check("empty box", none.isEmpty(), true);
        check("full box", s.isEmpty(), false);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L18E1";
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
        System.out.println("L18E1  A box for any type");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L18E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
