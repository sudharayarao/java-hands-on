// The checks for lab11-inheritance-and-polymorphism/Ex3_ShapesAreas.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 11.3
public class Ex3_ShapesAreas_Test extends Ex3_ShapesAreas {

    static void tests() {
        check("Rect(2, 3).area()", new Rect(2, 3).area(), 6.0);
        check("Circle(1).area()", String.format("%.4f", new Circle(1).area()), "3.1416");
        Shape[] all = {new Rect(2, 3), new Circle(1), new Rect(1, 1)};
        check("totalArea", String.format("%.2f", totalArea(all)), "10.14");
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L11E3";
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
        System.out.println("L11E3  Polymorphism: one loop, many shapes");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L11E3 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
