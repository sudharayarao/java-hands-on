// Lab 05 · Exercise 1 of 5 · Warm-up · Add 1 to n
//
// TASK: sumTo(n) returns 1 + 2 + ... + n. sumTo(0) is 0.
// HINT: for (int i = 1; i <= n; i++) { total += i; }
//
// Check it:  python check.py 5.1      (from the java-hands-on folder)
public class Ex1_SumToN {

    static int sumTo(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total += i;
        }
        return total;
    }
}
