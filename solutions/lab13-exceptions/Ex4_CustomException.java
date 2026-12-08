// Lab 13 · Exercise 4 of 5 · Challenge · A custom checked exception
//
// TASK: InsufficientFundsException extends Exception (so it is CHECKED: callers must catch or declare it).
// TASK: Its constructor stores shortBy and passes the message "short by <shortBy>" to super(...).
// TASK: withdraw(balance, amount) throws it when amount > balance, otherwise returns the new balance.
// HINT: super(...) must be the FIRST line in the constructor.
//
// Check it:  python check.py 13.4      (from the java-hands-on folder)
public class Ex4_CustomException {

    static class InsufficientFundsException extends Exception {
        final long shortBy;

        InsufficientFundsException(long shortBy) {
            super("short by " + shortBy);
            this.shortBy = shortBy;
        }
    }

    static long withdraw(long balance, long amount) throws InsufficientFundsException {
        if (amount > balance) throw new InsufficientFundsException(amount - balance);
        return balance - amount;
    }
}
