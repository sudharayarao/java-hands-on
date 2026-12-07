// Lab 14 · Exercise 5 of 5 · Boss
// TITLE: Boss: pages of results
// TASK: page(items, pageSize, pageNumber) returns the items on that page (pages start at 1).
// TASK: A page past the end is an empty list. pageCount(items, pageSize) returns how many pages there are.
// TASK: With 7 items and pageSize 3: page 1 = first 3, page 3 = just the 7th, pageCount = 3.
// HINT: items.subList(from, to) where to = Math.min(from + pageSize, items.size()). Wrap it in new ArrayList<>(...).
// RUN:  java solutions/lab14-arraylist/Ex5_Pagination.java      (from the java-hands-on folder)
// Or:   python check.py 14.5   (runs it and records your progress)
import java.util.*;

public class Ex5_Pagination {

    static List<String> page(List<String> items, int pageSize, int pageNumber) {
        int from = (pageNumber - 1) * pageSize;
        if (pageNumber < 1 || from >= items.size()) return new ArrayList<>();
        int to = Math.min(from + pageSize, items.size());
        return new ArrayList<>(items.subList(from, to));
    }

    static int pageCount(List<String> items, int pageSize) {
        return (items.size() + pageSize - 1) / pageSize;
    }

    static void tests() {
        List<String> items = List.of("a", "b", "c", "d", "e", "f", "g");
        check("page 1", page(items, 3, 1), "[a, b, c]");
        check("page 2", page(items, 3, 2), "[d, e, f]");
        check("page 3", page(items, 3, 3), "[g]");
        check("page 4", page(items, 3, 4), "[]");
        check("pageCount(7 items, 3)", pageCount(items, 3), 3);
        check("pageCount(6 items, 3)", pageCount(items.subList(0, 6), 3), 2);
        check("pageCount(0 items, 3)", pageCount(List.of(), 3), 0);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L14E5";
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
        System.out.println("L14E5  Boss: pages of results");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L14E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
