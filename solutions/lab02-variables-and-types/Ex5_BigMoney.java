// Lab 02 · Exercise 5 of 5 · Boss: the overflow bug
//
// TASK: total(amounts) adds up the amounts. Two amounts of 2,000,000,000 must give 4000000000.
// TASK: An int can only hold up to about 2.1 billion, so keep the running total in a long.
// HINT: long sum = 0;  then add each amount. (You can loop with: for (int a : amounts) { ... })
//
// Check it:  python check.py 2.5      (from the java-hands-on folder)
public class Ex5_BigMoney {

    static long total(int[] amounts) {
        long sum = 0;
        for (int a : amounts) {
            sum += a;
        }
        return sum;
    }
}
