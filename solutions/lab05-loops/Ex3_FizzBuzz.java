// Lab 05 · Exercise 3 of 5 · Medium
// TITLE: FizzBuzz
// TASK: fizzBuzz(n) returns the numbers 1..n separated by single spaces, but:
// TASK:   multiples of 3 become "Fizz", of 5 become "Buzz", of both become "FizzBuzz".
// TASK: fizzBuzz(5) is "1 2 Fizz 4 Buzz" (no space at the end).
// HINT: Check "divisible by 15" FIRST. Build the text with a StringBuilder and .strip() at the end.
// RUN:  java solutions/lab05-loops/Ex3_FizzBuzz.java      (from the java-hands-on folder)
// Or:   python check.py 5.3   (runs it and records your progress)
public class Ex3_FizzBuzz {

    static String fizzBuzz(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) sb.append("FizzBuzz");
            else if (i % 3 == 0) sb.append("Fizz");
            else if (i % 5 == 0) sb.append("Buzz");
            else sb.append(i);
            sb.append(' ');
        }
        return sb.toString().strip();
    }

    static void tests() {
        check("fizzBuzz(5)", fizzBuzz(5), "1 2 Fizz 4 Buzz");
        check("fizzBuzz(15)", fizzBuzz(15), "1 2 Fizz 4 Buzz Fizz 7 8 Fizz Buzz 11 Fizz 13 14 FizzBuzz");
        check("fizzBuzz(1)", fizzBuzz(1), "1");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L05E3";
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
        System.out.println("L05E3  FizzBuzz");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L05E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
