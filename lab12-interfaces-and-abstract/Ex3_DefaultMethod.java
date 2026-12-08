// Lab 12 · Exercise 3 of 5 · Medium · Default methods in an interface
//
// TASK: Discount has one abstract method, apply(price), and a default method applyTwice(price) that applies it twice.
// TASK: Write applyTwice, and make TenPercentOff take 10% off: apply(100) -> 90.0, applyTwice(100) -> 81.0.
//
// Check it:  python check.py 12.3      (from the java-hands-on folder)
public class Ex3_DefaultMethod {

    interface Discount {
        double apply(double price);

        default double applyTwice(double price) {
            // TODO: write your code here
            return 0;
        }
    }

    static class TenPercentOff implements Discount {
        public double apply(double price) {
            // TODO: write your code here
            return price;
        }
    }
}
