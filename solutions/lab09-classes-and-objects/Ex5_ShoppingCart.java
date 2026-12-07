// Lab 09 · Exercise 5 of 5 · Boss
// TITLE: Boss: shopping cart
// TASK: An Item has a name, a price in cents and a quantity. lineTotal() is price * quantity.
// TASK: Cart holds an array of Items. totalCents() adds up all line totals.
// TASK: biggestLine() returns the NAME of the item with the largest line total ("" for an empty cart).
// HINT: Objects working together: Cart loops over items and asks each one for its lineTotal().
// RUN:  java solutions/lab09-classes-and-objects/Ex5_ShoppingCart.java      (from the java-hands-on folder)
// Or:   python check.py 9.5   (runs it and records your progress)
public class Ex5_ShoppingCart {

    static class Item {
        String name;
        long priceCents;
        int qty;

        Item(String name, long priceCents, int qty) {
            this.name = name;
            this.priceCents = priceCents;
            this.qty = qty;
        }

        long lineTotal() {
            return priceCents * qty;
        }
    }

    static class Cart {
        Item[] items;

        Cart(Item[] items) {
            this.items = items;
        }

        long totalCents() {
            long total = 0;
            for (Item it : items) total += it.lineTotal();
            return total;
        }

        String biggestLine() {
            String best = "";
            long bestTotal = -1;
            for (Item it : items) {
                if (it.lineTotal() > bestTotal) {
                    bestTotal = it.lineTotal();
                    best = it.name;
                }
            }
            return best;
        }
    }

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

    // ============================ checker: don't edit below this line ============================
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
