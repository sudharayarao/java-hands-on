// Lab 20 · Exercise 3 of 5 · Medium · synchronized: one thread at a time
//
// TASK: Wallet.add(amount) is called by 8 threads at once. Make it add to balance safely with synchronized.
// TASK: (Without synchronized the total sometimes comes out short. Try it and see!)
// HINT: synchronized void add(long amount) { balance += amount; }
//
// Check it:  python check.py 20.3      (from the java-hands-on folder)
import java.util.*;

public class Ex3_SynchronizedWallet {

    static class Wallet {
        private long balance;

        synchronized void add(long amount) {
            balance += amount;
        }

        synchronized long get() {
            return balance;
        }
    }

    static long hammer(Wallet w) throws InterruptedException {
        List<Thread> all = new ArrayList<>();
        for (int t = 0; t < 8; t++) {
            Thread th = new Thread(() -> { for (int i = 0; i < 100_000; i++) w.add(1); });
            all.add(th);
            th.start();
        }
        for (Thread th : all) th.join();
        return w.get();
    }
}
