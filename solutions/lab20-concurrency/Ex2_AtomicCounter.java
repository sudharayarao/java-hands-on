// Lab 20 · Exercise 2 of 5 · Easy · Fix a race with AtomicInteger
//
// TASK: safeCount(threads, perThread) starts that many threads; each adds 1 to a shared counter perThread times.
// TASK: It must ALWAYS return threads * perThread. A plain int++ loses updates when threads race.
// HINT: AtomicInteger counter = new AtomicInteger();  counter.incrementAndGet();  join every thread before reading it.
//
// Check it:  python check.py 20.2      (from the java-hands-on folder)
import java.util.*;
import java.util.concurrent.atomic.*;

public class Ex2_AtomicCounter {

    static int safeCount(int threads, int perThread) throws InterruptedException {
        AtomicInteger counter = new AtomicInteger();
        List<Thread> all = new ArrayList<>();
        for (int t = 0; t < threads; t++) {
            Thread th = new Thread(() -> {
                for (int i = 0; i < perThread; i++) counter.incrementAndGet();
            });
            all.add(th);
            th.start();
        }
        for (Thread th : all) th.join();
        return counter.get();
    }
}
