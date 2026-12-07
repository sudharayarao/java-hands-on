// Lab 15 · Exercise 2 of 5 · Easy
// TITLE: Look up with a default
// TASK: lookup(book, name) returns the number, or "unknown" if the name isn't there.
// TASK: invert(book) returns a TreeMap from number back to name.
// HINT: book.getOrDefault(name, "unknown");  for (Map.Entry<String, String> e : book.entrySet()) ...
// RUN:  java solutions/lab15-hashmap/Ex2_PhoneBook.java      (from the java-hands-on folder)
// Or:   python check.py 15.2   (runs it and records your progress)
import java.util.*;

public class Ex2_PhoneBook {

    static String lookup(Map<String, String> book, String name) {
        return book.getOrDefault(name, "unknown");
    }

    static Map<String, String> invert(Map<String, String> book) {
        Map<String, String> out = new TreeMap<>();
        for (Map.Entry<String, String> e : book.entrySet()) {
            out.put(e.getValue(), e.getKey());
        }
        return out;
    }

    static void tests() {
        Map<String, String> book = Map.of("Ana", "555-1", "Ben", "555-2");
        check("lookup Ana", lookup(book, "Ana"), "555-1");
        check("lookup Zed", lookup(book, "Zed"), "unknown");
        check("invert", invert(book), "{555-1=Ana, 555-2=Ben}");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L15E2";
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
        System.out.println("L15E2  Look up with a default");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L15E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
