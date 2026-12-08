// The checks for lab09-classes-and-objects/Ex5_ShoppingCart.java. Written by tools/build.py: you don't need to open or edit this file.
// Run them with:  python check.py 9.5
public class Ex5_ShoppingCart_Test extends Ex5_ShoppingCart {

    static void tests() {
        Cart cart = new Cart(new Item[]{
                new Item("pen", 150, 4), new Item("book", 1299, 1), new Item("mug", 499, 2)});
        check("pen line total", cart.items[0].lineTotal(), 600);
        check("cart total", cart.totalCents(), 2897);
        check("biggest line", cart.biggestLine(), "book");
        Cart empty = new Cart(new Item[]{});
        check("empty cart total", empty.totalCents(), 0);
        check("empty cart biggest", empty.biggestLine(), "");
    }

    // ------------------------------------------------------------------ checker
    static final String ID = "L09E5";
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
        System.out.println("L09E5  Boss: shopping cart");
        try {
            tests();
        } catch (Throwable t) {
            failed++;
            System.out.println("  CRASH " + t);
        }
        boolean ok = failed == 0 && passed > 0;
        System.out.println(ok ? "  All checks pass. Nicely done!" : "  Not there yet: fix the first FAIL and run again.");
        System.out.println("RESULT L09E5 " + (ok ? "PASS" : "FAIL") + " " + passed + "/" + (passed + failed));
    }
}
