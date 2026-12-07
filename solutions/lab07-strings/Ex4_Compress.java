// Lab 07 · Exercise 4 of 5 · Challenge
// TITLE: Squeeze repeated letters
// TASK: compress("aaabccdddd") returns "a3b1c2d4": each letter followed by how many times it repeats in a row.
// TASK: compress("") returns "".
// HINT: Walk the string with an index; count while the next char is the same. Append to a StringBuilder (not String +=).
// RUN:  java solutions/lab07-strings/Ex4_Compress.java      (from the java-hands-on folder)
// Or:   python check.py 7.4   (runs it and records your progress)
public class Ex4_Compress {

    static String compress(String s) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            int run = 0;
            while (i < s.length() && s.charAt(i) == c) {
                run++;
                i++;
            }
            sb.append(c).append(run);
        }
        return sb.toString();
    }

    static void tests() {
        check("compress(\"aaabccdddd\")", compress("aaabccdddd"), "a3b1c2d4");
        check("compress(\"abc\")", compress("abc"), "a1b1c1");
        check("compress(\"zz\")", compress("zz"), "z2");
        check("compress(\"\")", compress(""), "");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L07E4";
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
        System.out.println("L07E4  Squeeze repeated letters");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L07E4 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
