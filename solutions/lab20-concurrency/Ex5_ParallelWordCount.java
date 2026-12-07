// Lab 20 · Exercise 5 of 5 · Boss
// TITLE: Boss: count words across documents in parallel
// TASK: countWords(docs) counts every word (lowercased, split on spaces) across all documents.
// TASK: Use an ExecutorService with one task per document, all writing into ONE ConcurrentHashMap with merge().
// TASK: Wait for every task, then return the result as a TreeMap.
// HINT: pool.invokeAll(tasks) runs a list of Callables and waits for all of them.
// RUN:  java solutions/lab20-concurrency/Ex5_ParallelWordCount.java      (from the java-hands-on folder)
// Or:   python check.py 20.5   (runs it and records your progress)
import java.util.*;
import java.util.concurrent.*;

public class Ex5_ParallelWordCount {

    static Map<String, Integer> countWords(List<String> docs) throws Exception {
        ConcurrentHashMap<String, Integer> counts = new ConcurrentHashMap<>();
        ExecutorService pool = Executors.newFixedThreadPool(4);
        try {
            List<Callable<Void>> tasks = new ArrayList<>();
            for (String doc : docs) {
                tasks.add(() -> {
                    for (String w : doc.toLowerCase().split("\\s+")) {
                        if (!w.isEmpty()) counts.merge(w, 1, Integer::sum);
                    }
                    return null;
                });
            }
            for (Future<Void> f : pool.invokeAll(tasks)) f.get();
        } finally {
            pool.shutdown();
        }
        return new TreeMap<>(counts);
    }

    static void tests() {
        List<String> docs = List.of("the quick fox", "The lazy dog", "the fox jumps", "quick quick");
        check("3 docs", outcome(() -> countWords(docs)), "{dog=1, fox=2, jumps=1, lazy=1, quick=3, the=3}");
        List<String> many = new ArrayList<>();
        for (int i = 0; i < 200; i++) many.add("java java sql");
        check("200 docs", outcome(() -> countWords(many)), "{java=400, sql=200}");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L20E5";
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
        System.out.println("L20E5  Boss: count words across documents in parallel");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L20E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
