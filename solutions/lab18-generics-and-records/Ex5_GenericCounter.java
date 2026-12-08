// Lab 18 · Exercise 5 of 5 · Boss: a reusable generic counter
//
// TASK: Counter<T> counts things of any comparable type T.
// TASK:   add(item) counts one more;   count(item) returns how many (0 if never added);
// TASK:   mostCommon(n) returns the n most common items, ties in natural order (A-Z, 1-9).
//
// Check it:  python check.py 18.5      (from the java-hands-on folder)
import java.util.*;

public class Ex5_GenericCounter {

    static class Counter<T extends Comparable<T>> {
        private final Map<T, Integer> counts = new HashMap<>();

        void add(T item) {
            counts.merge(item, 1, Integer::sum);
        }

        int count(T item) {
            return counts.getOrDefault(item, 0);
        }

        List<T> mostCommon(int n) {
            List<T> keys = new ArrayList<>(counts.keySet());
            keys.sort((a, b) -> !counts.get(a).equals(counts.get(b))
                    ? counts.get(b) - counts.get(a)
                    : a.compareTo(b));
            return new ArrayList<>(keys.subList(0, Math.min(n, keys.size())));
        }
    }
}
