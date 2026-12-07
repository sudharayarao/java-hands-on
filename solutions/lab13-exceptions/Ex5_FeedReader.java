// Lab 13 · Exercise 5 of 5 · Boss
// TITLE: Boss: read a feed, skip the bad lines (Karat style)
// TASK: text has one "account,amount" per line. sumFeed(text) returns "total=<sum> bad=<count of bad lines>".
// TASK: A line is bad if it doesn't have exactly 2 parts or the amount isn't a whole number. Blank lines are skipped.
// TASK: Read it with a BufferedReader in try-with-resources:
// TASK:   try (BufferedReader in = new BufferedReader(new StringReader(text))) { ... in.readLine() ... }
// HINT: readLine() returns null at the end. It can throw IOException (checked), so catch it or declare it.
// RUN:  java solutions/lab13-exceptions/Ex5_FeedReader.java      (from the java-hands-on folder)
// Or:   python check.py 13.5   (runs it and records your progress)
import java.io.*;

public class Ex5_FeedReader {

    static String sumFeed(String text) {
        long total = 0;
        int bad = 0;
        try (BufferedReader in = new BufferedReader(new StringReader(text))) {
            String line;
            while ((line = in.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split(",");
                if (parts.length != 2) { bad++; continue; }
                try {
                    total += Long.parseLong(parts[1].trim());
                } catch (NumberFormatException e) {
                    bad++;
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return "total=" + total + " bad=" + bad;
    }

    static void tests() {
        String feed = "A1,100\nB2,250\nA1,abc\n\noops\nC3,-20\nD4,1,2\n";
        check("mixed feed", outcome(() -> sumFeed(feed)), "total=330 bad=3");
        check("empty feed", outcome(() -> sumFeed("")), "total=0 bad=0");
        check("all good", outcome(() -> sumFeed("X,1\nY, 2")), "total=3 bad=0");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L13E5";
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
        System.out.println("L13E5  Boss: read a feed, skip the bad lines (Karat style)");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L13E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
