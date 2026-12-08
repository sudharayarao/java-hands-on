// Lab 09 · Exercise 4 of 5 · Challenge · Bank account object
//
// TASK: Finish Account. deposit(amount) adds money (ignore amounts <= 0).
// TASK: withdraw(amount) takes money out and returns true, but returns false (and changes nothing)
// TASK: if the amount is <= 0 or more than the balance.
//
// Check it:  python check.py 9.4      (from the java-hands-on folder)
public class Ex4_BankAccount {

    static class Account {
        final String id;
        long balance;

        Account(String id, long openingBalance) {
            this.id = id;
            this.balance = openingBalance;
        }

        void deposit(long amount) {
            if (amount > 0) balance += amount;
        }

        boolean withdraw(long amount) {
            if (amount <= 0 || amount > balance) return false;
            balance -= amount;
            return true;
        }
    }
}
