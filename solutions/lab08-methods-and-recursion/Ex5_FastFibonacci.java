// Lab 08 · Exercise 5 of 5 · Boss
// TITLE: Boss: fast Fibonacci (memoization)
// TASK: fib(0)=0, fib(1)=1, fib(n)=fib(n-1)+fib(n-2). fib(10)=55.
// TASK: Plain recursion is far too slow for fib(90). Remember answers you've already worked out (memoize).
// HINT: static long[] memo = new long[100];  If memo[n] != 0 return it; otherwise work it out, store it, return it.
// RUN:  java solutions/lab08-methods-and-recursion/Ex5_FastFibonacci.java      (from the java-hands-on folder)
// Or:   python check.py 8.5   (runs it and records your progress)
public class Ex5_FastFibonacci {

    static long[] memo = new long[100];

    static long fib(int n) {
        if (n < 2) return n;
        if (memo[n] != 0) return memo[n];
        memo[n] = fib(n - 1) + fib(n - 2);
        return memo[n];
    }

    static void tests() {
        check("fib(0)", fib(0), 0);
        check("fib(1)", fib(1), 1);
        check("fib(10)", fib(10), 55);
        check("fib(50)", fib(50), 12586269025L);
        check("fib(90)", fib(90), 2880067194370816120L);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L08E5";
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
        System.out.println("L08E5  Boss: fast Fibonacci (memoization)");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L08E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
