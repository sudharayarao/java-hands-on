// Lab 11 · Exercise 4 of 5 · Challenge · Reuse the parent's method with super.
//
// TASK: SavingsAccount overrides describe() to ADD to what Account says, not replace it:
// TASK: Account says "Account A1", SavingsAccount says "Account A1 (savings, 4.0%)".
// HINT: return super.describe() + " (savings, " + rate + "%)";
//
// Check it:  python check.py 11.4      (from the java-hands-on folder)
public class Ex4_CallingSuper {

    static class Account {
        String id;
        Account(String id) { this.id = id; }

        String describe() {
            return "Account " + id;
        }
    }

    static class SavingsAccount extends Account {
        double rate;
        SavingsAccount(String id, double rate) {
            super(id);
            this.rate = rate;
        }

        @Override
        String describe() {
            return super.describe() + " (savings, " + rate + "%)";
        }
    }
}
