// Lab 20 · Exercise 4 of 5 · Challenge · ExecutorService: let a pool do the work
//
// TASK: parallelSum(chunks) adds up every number. Submit one Callable per chunk to a fixed thread pool,
// TASK: then add up the Futures' results. Always shut the pool down.
// HINT: ExecutorService pool = Executors.newFixedThreadPool(4);  Future<Long> f = pool.submit(() -> ...);  f.get()
//
// Check it:  python check.py 20.4      (from the java-hands-on folder)
import java.util.*;
import java.util.concurrent.*;

public class Ex4_ExecutorSum {

    static long parallelSum(List<List<Integer>> chunks) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(4);
        try {
            List<Future<Long>> futures = new ArrayList<>();
            for (List<Integer> chunk : chunks) {
                futures.add(pool.submit(() -> {
                    long s = 0;
                    for (int n : chunk) s += n;
                    return s;
                }));
            }
            long total = 0;
            for (Future<Long> f : futures) total += f.get();
            return total;
        } finally {
            pool.shutdown();
        }
    }
}
