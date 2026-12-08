// Lab 05 · Exercise 5 of 5 · Boss: prime numbers
//
// TASK: isPrime(n) is true when n > 1 and nothing from 2 up to sqrt(n) divides it.
// TASK: primesUpTo(20) returns "2 3 5 7 11 13 17 19".
// HINT: In isPrime, return false as soon as you find a divisor (that's an early exit, like break).
// HINT: Loop i while i * i <= n. Reuse isPrime inside primesUpTo.
//
// Check it:  python check.py 5.5      (from the java-hands-on folder)
public class Ex5_Primes {

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    static String primesUpTo(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 2; i <= n; i++) {
            if (!isPrime(i)) continue;
            sb.append(i).append(' ');
        }
        return sb.toString().strip();
    }
}
