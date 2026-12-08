// Lab 04 · Exercise 5 of 5 · Boss: shipping fee rules
//
// TASK: shippingFee(orderTotal, isMember, zone) returns the fee in dollars. Apply the rules in this order:
// TASK:   1. zone must be "LOCAL", "NATIONAL" or "INTL", otherwise return -1.
// TASK:   2. orders of 100 or more ship free, except to "INTL".
// TASK:   3. members ship free to "LOCAL".
// TASK:   4. otherwise: LOCAL 5, NATIONAL 10, INTL 25.
// HINT: Compare Strings with .equals(...), never with ==. A switch on the zone works well for rule 4.
//
// Check it:  python check.py 4.5      (from the java-hands-on folder)
public class Ex5_ShippingFee {

    static int shippingFee(double orderTotal, boolean isMember, String zone) {
        if (!zone.equals("LOCAL") && !zone.equals("NATIONAL") && !zone.equals("INTL")) return -1;
        if (orderTotal >= 100 && !zone.equals("INTL")) return 0;
        if (isMember && zone.equals("LOCAL")) return 0;
        return switch (zone) {
            case "LOCAL" -> 5;
            case "NATIONAL" -> 10;
            default -> 25;
        };
    }
}
