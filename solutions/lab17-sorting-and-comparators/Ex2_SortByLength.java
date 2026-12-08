// Lab 17 · Exercise 2 of 5 · Easy · Sort by length, then A-Z
//
// TASK: byLength(words) returns a new list sorted shortest first; words of the same length go alphabetically.
// HINT: Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder())
//
// Check it:  python check.py 17.2      (from the java-hands-on folder)
import java.util.*;

public class Ex2_SortByLength {

    static List<String> byLength(List<String> words) {
        List<String> out = new ArrayList<>(words);
        out.sort(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder()));
        return out;
    }
}
