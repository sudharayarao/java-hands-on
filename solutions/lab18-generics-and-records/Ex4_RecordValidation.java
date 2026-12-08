// Lab 18 · Exercise 4 of 5 · Challenge · A record that checks its data
//
// TASK: Txn(account, cents) is a record. Add a COMPACT constructor that throws IllegalArgumentException:
// TASK:   "account is required" if account is null or blank;   "amount can't be 0" if cents == 0.
// TASK: Also add isCredit(): true when cents > 0.
// HINT: record Txn(String account, long cents) { Txn { if (...) throw ...; } }
//
// Check it:  python check.py 18.4      (from the java-hands-on folder)
public class Ex4_RecordValidation {

    record Txn(String account, long cents) {
        Txn {
            if (account == null || account.isBlank()) throw new IllegalArgumentException("account is required");
            if (cents == 0) throw new IllegalArgumentException("amount can't be 0");
        }

        boolean isCredit() {
            return cents > 0;
        }
    }
}
