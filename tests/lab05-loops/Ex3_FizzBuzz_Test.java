// The checks for lab05-loops/Ex3_FizzBuzz.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 5.3
public class Ex3_FizzBuzz_Test extends Ex3_FizzBuzz {

    static void tests() {
        check("fizzBuzz(5)", fizzBuzz(5), "1 2 Fizz 4 Buzz");
        check("fizzBuzz(15)", fizzBuzz(15), "1 2 Fizz 4 Buzz Fizz 7 8 Fizz Buzz 11 Fizz 13 14 FizzBuzz");
        check("fizzBuzz(1)", fizzBuzz(1), "1");
    }

    // ------------------------------------------------------------------ checker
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
