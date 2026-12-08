// Lab 10 · Exercise 4 of 5 · Challenge · An immutable Money class
//
// TASK: Money never changes after it is made (like String). plus(other) returns a NEW Money.
// TASK: toString() shows dollars: new Money(1234) -> "$12.34", new Money(5) -> "$0.05".
// HINT: private final long cents;   String.format("$%d.%02d", cents / 100, cents % 100)
//
// Check it:  python check.py 10.4      (from the java-hands-on folder)
public class Ex4_ImmutableMoney {

    static final class Money {
        private final long cents;

        Money(long cents) {
            this.cents = cents;
        }

        long cents() {
            return cents;
        }

        Money plus(Money other) {
            // TODO: write your code here
            return this;
        }

        @Override
        public String toString() {
            // TODO: write your code here
            return "";
        }
    }
}
