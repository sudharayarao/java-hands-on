// Lab 16 · Exercise 2 of 5 · Easy · Spot the first repeat
//
// TASK: firstDuplicate(items) returns the first item that shows up a second time, or null if none do.
// TASK: ["tea","coffee","juice","coffee","tea"] -> "coffee"
// HINT: seen.add(x) returns false when x was already in the set. That's your signal.
//
// Check it:  python check.py 16.2      (from the java-hands-on folder)
import java.util.*;

public class Ex2_FirstDuplicate {

    static String firstDuplicate(List<String> items) {
        Set<String> seen = new HashSet<>();
        for (String s : items) {
            if (!seen.add(s)) return s;
        }
        return null;
    }
}
