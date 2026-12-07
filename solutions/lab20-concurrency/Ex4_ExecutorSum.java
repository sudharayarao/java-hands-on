// Lab 20 · Exercise 4 of 5 · Challenge
// TITLE: ExecutorService: let a pool do the work
// TASK: parallelSum(chunks) adds up every number. Submit one Callable per chunk to a fixed thread pool,
// TASK: then add up the Futures' results. Always shut the pool down.
// HINT: ExecutorService pool = Executors.newFixedThreadPool(4);  Future<Long> f = pool.submit(() -> ...);  f.get()
// RUN:  java solutions/lab20-concurrency/Ex4_ExecutorSum.java      (from the java-hands-on folder)
// Or:   python check.py 20.4   (runs it and records your progress)
import java.util.*;
import java.util.concurrent.*;

public class Ex4_ExecutorSum {

    static long parallelSum(List<List<Integer>> chunks) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(4);
        try {
            List<Future<Long>> futures = new ArrayList<>();
            for (List<Integer> chunk : chunks) {
                futures.add(pool.submit(() -> {
                    long s = 0;
                    for (int n : chunk) s += n;
                    return s;
                }));
            }
            long total = 0;
            for (Future<Long> f : futures) total += f.get();
            return total;
        } finally {
            pool.shutdown();
        }
    }

    static void tests() {
        List<List<Integer>> chunks = List.of(List.of(1, 2, 3), List.of(10, 20), List.of(), List.of(100));
        check("parallelSum", outcome(() -> parallelSum(chunks)), "136");
        List<List<Integer>> big = new ArrayList<>();
        for (int c = 0; c < 10; c++) {
            List<Integer> chunk = new ArrayList<>();
            for (int i = 1; i <= 1000; i++) chunk.add(i);
            big.add(chunk);
        }
        check("10 chunks of 1..1000", outcome(() -> parallelSum(big)), "5005000");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L20E4";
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
        System.out.println("L20E4  ExecutorService: let a pool do the work");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L20E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
