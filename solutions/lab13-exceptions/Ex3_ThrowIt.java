// Lab 13 · Exercise 3 of 5 · Medium · Throw your own exceptions
//
// TASK: withdraw(balance, amount) returns the new balance, but must refuse bad requests by THROWING:
// TASK:   amount <= 0      -> throw new IllegalArgumentException("amount must be positive")
// TASK:   amount > balance -> throw new IllegalStateException("insufficient funds")
//
// Check it:  python check.py 13.3      (from the java-hands-on folder)
public class Ex3_ThrowIt {

    static long withdraw(long balance, long amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount must be positive");
        if (amount > balance) throw new IllegalStateException("insufficient funds");
        return balance - amount;
    }
}
