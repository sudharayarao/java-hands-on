// Lab 20 · Exercise 2 of 5 · Easy
// TITLE: Fix a race with AtomicInteger
// TASK: safeCount(threads, perThread) starts that many threads; each adds 1 to a shared counter perThread times.
// TASK: It must ALWAYS return threads * perThread. A plain int++ loses updates when threads race.
// HINT: AtomicInteger counter = new AtomicInteger();  counter.incrementAndGet();  join every thread before reading it.
// RUN:  java solutions/lab20-concurrency/Ex2_AtomicCounter.java      (from the java-hands-on folder)
// Or:   python check.py 20.2   (runs it and records your progress)
import java.util.*;
import java.util.concurrent.atomic.*;

public class Ex2_AtomicCounter {

    static int safeCount(int threads, int perThread) throws InterruptedException {
        AtomicInteger counter = new AtomicInteger();
        List<Thread> all = new ArrayList<>();
        for (int t = 0; t < threads; t++) {
            Thread th = new Thread(() -> {
                for (int i = 0; i < perThread; i++) counter.incrementAndGet();
            });
            all.add(th);
            th.start();
        }
        for (Thread th : all) th.join();
        return counter.get();
    }

    static void tests() {
        check("4 threads x 100000", outcome(() -> safeCount(4, 100_000)), "400000");
        check("1 thread x 5", outcome(() -> safeCount(1, 5)), "5");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L20E2";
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
        System.out.println("L20E2  Fix a race with AtomicInteger");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L20E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
