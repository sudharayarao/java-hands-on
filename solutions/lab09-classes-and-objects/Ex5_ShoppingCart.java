// Lab 09 · Exercise 5 of 5 · Boss: shopping cart
//
// TASK: An Item has a name, a price in cents and a quantity. lineTotal() is price * quantity.
// TASK: Cart holds an array of Items. totalCents() adds up all line totals.
// TASK: biggestLine() returns the NAME of the item with the largest line total ("" for an empty cart).
// HINT: Objects working together: Cart loops over items and asks each one for its lineTotal().
//
// Check it:  python check.py 9.5      (from the java-hands-on folder)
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
}
