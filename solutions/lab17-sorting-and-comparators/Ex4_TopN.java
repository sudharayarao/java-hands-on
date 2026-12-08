// Lab 17 · Exercise 4 of 5 · Challenge · Top N by count
//
// TASK: topN(counts, n) returns the n keys with the biggest counts; ties alphabetically. If n is more than
// TASK: the number of keys, return them all.
// HINT: Sort a list of the keys with a comparator that looks up counts.get(key). Then subList(0, Math.min(n, size)).
//
// Check it:  python check.py 17.4      (from the java-hands-on folder)
import java.util.*;

public class Ex4_TopN {

    static List<String> topN(Map<String, Integer> counts, int n) {
        List<String> keys = new ArrayList<>(counts.keySet());
        keys.sort(Comparator.comparing((String k) -> counts.get(k)).reversed().thenComparing(Comparator.naturalOrder()));
        return new ArrayList<>(keys.subList(0, Math.min(n, keys.size())));
    }
}
