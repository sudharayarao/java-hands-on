// Lab 16 · Exercise 4 of 5 · Challenge · Pick the right Set
//
// TASK: uniqueInOrder(items): each item once, in FIRST-SEEN order  -> use a LinkedHashSet.
// TASK: sortedUnique(items): each item once, SORTED                  -> use a TreeSet.
// TASK: Both return a List.
//
// Check it:  python check.py 16.4      (from the java-hands-on folder)
import java.util.*;

public class Ex4_WhichSet {

    static List<String> uniqueInOrder(List<String> items) {
        // TODO: write your code here
        return new ArrayList<>(new HashSet<>(items));
    }

    static List<String> sortedUnique(List<String> items) {
        // TODO: write your code here
        return new ArrayList<>(new HashSet<>(items));
    }
}
