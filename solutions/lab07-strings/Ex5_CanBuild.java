// Lab 07 · Exercise 5 of 5 · Boss
// TITLE: Boss: can I build the word? (Karat favourite)
// TASK: canBuild(word, letters) is true when word can be spelled using the letters, each letter used at most once.
// TASK: canBuild("cat", "tacx") -> true;  canBuild("cool", "cola") -> false (only one o).  Lowercase a-z only.
// HINT: int[] count = new int[26]; count letters with count[c - 'a']++, then use them up for the word.
// HINT: If any count goes below 0, the answer is false.
// RUN:  java solutions/lab07-strings/Ex5_CanBuild.java      (from the java-hands-on folder)
// Or:   python check.py 7.5   (runs it and records your progress)
public class Ex5_CanBuild {

    static boolean canBuild(String word, String letters) {
        int[] count = new int[26];
        for (char c : letters.toCharArray()) count[c - 'a']++;
        for (char c : word.toCharArray()) {
            if (--count[c - 'a'] < 0) return false;
        }
        return true;
    }

    static void tests() {
        check("canBuild(cat, tacx)", canBuild("cat", "tacx"), true);
        check("canBuild(cool, cola)", canBuild("cool", "cola"), false);
        check("canBuild(cool, ocolo)", canBuild("cool", "ocolo"), true);
        check("canBuild(\"\", abc)", canBuild("", "abc"), true);
        check("canBuild(dog, \"\")", canBuild("dog", ""), false);
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L07E5";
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
        System.out.println("L07E5  Boss: can I build the word? (Karat favourite)");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L07E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
