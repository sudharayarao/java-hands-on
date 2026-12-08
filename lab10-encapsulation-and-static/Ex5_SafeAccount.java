// Lab 10 · Exercise 5 of 5 · Boss: a safe bank account
//
// TASK: Each SafeAccount gets an id "ACC-1", "ACC-2"... from a private static counter.
// TASK: There is no setter for the balance. deposit(amt) needs amt > 0; withdraw(amt) needs 0 < amt <= balance.
// TASK: Both return true when they worked. getTxCount() counts only successful deposits and withdrawals.
//
// Check it:  python check.py 10.5      (from the java-hands-on folder)
public class Ex5_SafeAccount {

    static class SafeAccount {
        private static int nextId = 1;
        private String id;
        private long balance;
        private int txCount;

        SafeAccount() {
            // TODO: write your code here
        }

        String getId() { return id; }
        long getBalance() { return balance; }
        int getTxCount() { return txCount; }

        boolean deposit(long amt) {
            // TODO: write your code here
            return false;
        }

        boolean withdraw(long amt) {
            // TODO: write your code here
            return false;
        }
    }
}
