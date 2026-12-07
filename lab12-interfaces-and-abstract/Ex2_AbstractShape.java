// Lab 12 · Exercise 2 of 5 · Easy
// TITLE: Abstract class: a half-built class
// TASK: Shape is abstract: it already has describe(), but each subclass must fill in name() and area().
// TASK: new Square(3).describe() -> "Square with area 9.0"; new Circle(1).describe() -> "Circle with area 3.1".
// HINT: You can't write new Shape(), only new Square(...) or new Circle(...).
// RUN:  java lab12-interfaces-and-abstract/Ex2_AbstractShape.java      (from the java-hands-on folder)
// Or:   python check.py 12.2   (runs it and records your progress)
public class Ex2_AbstractShape {

    static abstract class Shape {
        abstract String name();
        abstract double area();

        String describe() {
            return name() + " with area " + String.format("%.1f", area());
        }
    }

    static class Square extends Shape {
        double side;
        Square(double side) { this.side = side; }
        // TODO: write your code here
        String name() { return ""; } double area() { return 0; }
    }

    static class Circle extends Shape {
        double r;
        Circle(double r) { this.r = r; }
        // TODO: write your code here
        String name() { return ""; } double area() { return 0; }
    }

    static void tests() {
        check("Square(3)", new Square(3).describe(), "Square with area 9.0");
        check("Circle(1)", new Circle(1).describe(), "Circle with area 3.1");
    }

    // ============================ checker: don't edit below this line ============================
    static final String ID = "L12E2";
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
        System.out.println("L12E2  Abstract class: a half-built class");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L12E2 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
