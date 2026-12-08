// Lab 20 · Exercise 5 of 5 · Boss: count words across documents in parallel
//
// TASK: countWords(docs) counts every word (lowercased, split on spaces) across all documents.
// TASK: Use an ExecutorService with one task per document, all writing into ONE ConcurrentHashMap with merge().
// TASK: Wait for every task, then return the result as a TreeMap.
// HINT: pool.invokeAll(tasks) runs a list of Callables and waits for all of them.
//
// Check it:  python check.py 20.5      (from the java-hands-on folder)
import java.util.*;
import java.util.concurrent.*;

public class Ex5_ParallelWordCount {

    static Map<String, Integer> countWords(List<String> docs) throws Exception {
        // TODO: write your code here
        return new TreeMap<>();
    }
}
