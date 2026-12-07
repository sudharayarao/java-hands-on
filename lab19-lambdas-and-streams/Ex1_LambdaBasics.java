// Lab 19 · Exercise 1 of 5 · Warm-up
// TITLE: Your first lambdas
// TASK: Return lambdas:
// TASK:   doubler()  -> x -> x * 2                     (a Function from Integer to Integer)
// TASK:   isLong()   -> true when a String has more than 5 characters   (a Predicate)
// TASK:   adder()    -> adds two Integers               (a BinaryOperator)
// HINT: A lambda is a tiny method with no name: (parameters) -> result
// RUN:  java lab19-lambdas-and-streams/Ex1_LambdaBasics.java      (from the java-hands-on folder)
// Or:   python check.py 19.1   (runs it and records your progress)
import java.util.function.*;

public class Ex1_LambdaBasics {

    static Function<Integer, Integer> doubler() {
        // TODO: write your code here
        return x -> 0;
    }

    static Predicate<String> isLong() {
        // TODO: write your code here
        return s -> false;
    }

    static BinaryOperator<Integer> adder() {
        // TODO: write your code here
        return (a, b) -> 0;
    }

    static void tests() {
        check("doubler().apply(21)", doubler().apply(21), 42);
        check("isLong().test(\"banana\")", isLong().test("banana"), true);
        check("isLong().test(\"fig\")", isLong().test("fig"), false);
        check("adder().apply(2, 3)", adder().apply(2, 3), 5);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L19E1";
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
        System.out.println("L19E1  Your first lambdas");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L19E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
