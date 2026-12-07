// Lab 20 · Exercise 3 of 5 · Medium
// TITLE: synchronized: one thread at a time
// TASK: Wallet.add(amount) is called by 8 threads at once. Make it add to balance safely with synchronized.
// TASK: (Without synchronized the total sometimes comes out short. Try it and see!)
// HINT: synchronized void add(long amount) { balance += amount; }
// RUN:  java solutions/lab20-concurrency/Ex3_SynchronizedWallet.java      (from the java-hands-on folder)
// Or:   python check.py 20.3   (runs it and records your progress)
import java.util.*;

public class Ex3_SynchronizedWallet {

    static class Wallet {
        private long balance;

        synchronized void add(long amount) {
            balance += amount;
        }

        synchronized long get() {
            return balance;
        }
    }

    static long hammer(Wallet w) throws InterruptedException {
        List<Thread> all = new ArrayList<>();
        for (int t = 0; t < 8; t++) {
            Thread th = new Thread(() -> { for (int i = 0; i < 100_000; i++) w.add(1); });
            all.add(th);
            th.start();
        }
        for (Thread th : all) th.join();
        return w.get();
    }

    static void tests() {
        check("8 threads x 100000 adds", outcome(() -> hammer(new Wallet())), "800000");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L20E3";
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
        System.out.println("L20E3  synchronized: one thread at a time");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L20E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
