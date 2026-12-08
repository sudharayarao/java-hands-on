// Lab 12 · Exercise 5 of 5 · Boss: try payment methods in order
//
// TASK: A PaymentMethod tries to pay(cents) and returns true if it worked.
// TASK:   Card has a credit limit: it pays while the total charged stays within the limit.
// TASK:   Wallet has a balance: it pays if the balance covers it (and the balance goes down).
// TASK: checkout(cents, methods...) tries each method in order and returns the name() of the first that pays,
// TASK: or "DECLINED" if none can.
//
// Check it:  python check.py 12.5      (from the java-hands-on folder)
public class Ex5_PaymentChain {

    interface PaymentMethod {
        boolean pay(long cents);
        String name();
    }

    static class Card implements PaymentMethod {
        long limit, charged;
        Card(long limit) { this.limit = limit; }
        public String name() { return "Card"; }

        public boolean pay(long cents) {
            if (charged + cents > limit) return false;
            charged += cents;
            return true;
        }
    }

    static class Wallet implements PaymentMethod {
        long balance;
        Wallet(long balance) { this.balance = balance; }
        public String name() { return "Wallet"; }

        public boolean pay(long cents) {
            if (cents > balance) return false;
            balance -= cents;
            return true;
        }
    }

    static String checkout(long cents, PaymentMethod... methods) {
        for (PaymentMethod m : methods) {
            if (m.pay(cents)) return m.name();
        }
        return "DECLINED";
    }
}
