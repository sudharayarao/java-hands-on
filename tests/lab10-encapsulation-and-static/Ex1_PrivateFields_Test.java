// The checks for lab10-encapsulation-and-static/Ex1_PrivateFields.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 10.1
public class Ex1_PrivateFields_Test extends Ex1_PrivateFields {

    static void tests() {
        Student s = new Student("Asha");
        check("getName()", s.getName(), "Asha");
        check("marks start at 0", s.getMarks(), 0);
        s.setMarks(88);
        check("setMarks(88)", s.getMarks(), 88);
        s.setMarks(150);
        check("setMarks(150) ignored", s.getMarks(), 88);
        s.setMarks(-1);
        check("setMarks(-1) ignored", s.getMarks(), 88);
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L10E1";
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
        System.out.println("L10E1  Private fields, public methods");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L10E1 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
