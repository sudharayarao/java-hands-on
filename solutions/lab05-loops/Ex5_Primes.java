// Lab 05 · Exercise 5 of 5 · Boss
// TITLE: Boss: prime numbers
// TASK: isPrime(n) is true when n > 1 and nothing from 2 up to sqrt(n) divides it.
// TASK: primesUpTo(20) returns "2 3 5 7 11 13 17 19".
// HINT: In isPrime, return false as soon as you find a divisor (that's an early exit, like break).
// HINT: Loop i while i * i <= n. Reuse isPrime inside primesUpTo.
// RUN:  java solutions/lab05-loops/Ex5_Primes.java      (from the java-hands-on folder)
// Or:   python check.py 5.5   (runs it and records your progress)
public class Ex5_Primes {

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    static String primesUpTo(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 2; i <= n; i++) {
            if (!isPrime(i)) continue;
            sb.append(i).append(' ');
        }
        return sb.toString().strip();
    }

    static void tests() {
        check("isPrime(1)", isPrime(1), false);
        check("isPrime(2)", isPrime(2), true);
        check("isPrime(91)", isPrime(91), false);
        check("isPrime(97)", isPrime(97), true);
        check("primesUpTo(20)", primesUpTo(20), "2 3 5 7 11 13 17 19");
        check("primesUpTo(1)", primesUpTo(1), "");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L05E5";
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
        System.out.println("L05E5  Boss: prime numbers");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L05E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
