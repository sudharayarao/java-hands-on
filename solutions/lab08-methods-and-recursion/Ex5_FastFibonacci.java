// Lab 08 · Exercise 5 of 5 · Boss: fast Fibonacci (memoization)
//
// TASK: fib(0)=0, fib(1)=1, fib(n)=fib(n-1)+fib(n-2). fib(10)=55.
// TASK: Plain recursion is far too slow for fib(90). Remember answers you've already worked out (memoize).
// HINT: static long[] memo = new long[100];  If memo[n] != 0 return it; otherwise work it out, store it, return it.
//
// Check it:  python check.py 8.5      (from the java-hands-on folder)
public class Ex5_FastFibonacci {

    static long[] memo = new long[100];

    static long fib(int n) {
        if (n < 2) return n;
        if (memo[n] != 0) return memo[n];
        memo[n] = fib(n - 1) + fib(n - 2);
        return memo[n];
    }
}
