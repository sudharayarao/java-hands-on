// Lab 19 · Exercise 2 of 5 · Easy · filter, map, collect
//
// TASK: shout(words) keeps words longer than 3 letters, makes them UPPER CASE, and returns them as a list.
// HINT: words.stream().filter(...).map(String::toUpperCase).toList()
//
// Check it:  python check.py 19.2      (from the java-hands-on folder)
import java.util.*;

public class Ex2_FilterMap {

    static List<String> shout(List<String> words) {
        return words.stream()
                .filter(w -> w.length() > 3)
                .map(String::toUpperCase)
                .toList();
    }
}
