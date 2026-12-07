// Lab 07 · Exercise 2 of 5 · Easy
// TITLE: Count the vowels
// TASK: countVowels(s) counts a, e, i, o, u in upper or lower case. countVowels("Java Rocks") is 3.
// HINT: Loop over s.toLowerCase().toCharArray() and check "aeiou".indexOf(c) >= 0
// RUN:  java solutions/lab07-strings/Ex2_CountVowels.java      (from the java-hands-on folder)
// Or:   python check.py 7.2   (runs it and records your progress)
public class Ex2_CountVowels {

    static int countVowels(String s) {
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) count++;
        }
        return count;
    }

    static void tests() {
        check("countVowels(\"Java Rocks\")", countVowels("Java Rocks"), 3);
        check("countVowels(\"AEIOU\")", countVowels("AEIOU"), 5);
        check("countVowels(\"rhythm\")", countVowels("rhythm"), 0);
        check("countVowels(\"\")", countVowels(""), 0);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L07E2";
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
        System.out.println("L07E2  Count the vowels");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L07E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
