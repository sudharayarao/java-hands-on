// Lab 20 · Exercise 1 of 5 · Warm-up
// TITLE: Start a thread and wait for it
// TASK: runInThread() starts a new Thread that stores its own name into the result array, waits for it with join(),
// TASK: and returns what it stored. Name the thread "helper", so the answer is "helper".
// HINT: Thread t = new Thread(() -> result[0] = Thread.currentThread().getName(), "helper");  t.start();  t.join();
// RUN:  java solutions/lab20-concurrency/Ex1_StartAThread.java      (from the java-hands-on folder)
// Or:   python check.py 20.1   (runs it and records your progress)
public class Ex1_StartAThread {

    static String runInThread() throws InterruptedException {
        String[] result = new String[1];
        Thread t = new Thread(() -> result[0] = Thread.currentThread().getName(), "helper");
        t.start();
        t.join();
        return result[0];
    }

    static void tests() {
        check("runInThread()", outcome(() -> runInThread()), "helper");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L20E1";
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
        System.out.println("L20E1  Start a thread and wait for it");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L20E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
