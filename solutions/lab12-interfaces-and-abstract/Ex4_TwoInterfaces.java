// Lab 12 · Exercise 4 of 5 · Challenge · One class, two interfaces
//
// TASK: Invoice implements BOTH Payable and Printable (a class can extend only one class, but implement many interfaces).
// TASK: amountDue() returns the cents; print() returns "Invoice INV-7: $25.00".
// TASK: totalDue(items) adds up amountDue() for any Payables.
//
// Check it:  python check.py 12.4      (from the java-hands-on folder)
public class Ex4_TwoInterfaces {

    interface Payable { long amountDue(); }
    interface Printable { String print(); }

    static class Invoice implements Payable, Printable {
        String number;
        long cents;
        Invoice(String number, long cents) { this.number = number; this.cents = cents; }

        public long amountDue() {
            return cents;
        }

        public String print() {
            return String.format("Invoice %s: $%d.%02d", number, cents / 100, cents % 100);
        }
    }

    static long totalDue(Payable[] items) {
        long total = 0;
        for (Payable p : items) total += p.amountDue();
        return total;
    }
}
