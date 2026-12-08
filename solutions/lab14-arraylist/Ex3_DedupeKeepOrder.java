// Lab 14 · Exercise 3 of 5 · Medium · Remove duplicates, keep the order
//
// TASK: dedupe(items) returns a new list with each item once, in the order it first appeared.
// TASK: Use only a List here (contains). Lab 16 shows the faster way with a Set.
//
// Check it:  python check.py 14.3      (from the java-hands-on folder)
import java.util.*;

public class Ex3_DedupeKeepOrder {

    static List<String> dedupe(List<String> items) {
        List<String> out = new ArrayList<>();
        for (String s : items) {
            if (!out.contains(s)) out.add(s);
        }
        return out;
    }
}
