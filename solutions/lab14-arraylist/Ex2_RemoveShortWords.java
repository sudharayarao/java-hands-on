// Lab 14 · Exercise 2 of 5 · Easy · Remove while looping (safely)
//
// TASK: removeShort(words, minLen) removes, IN PLACE, every word shorter than minLen.
// TASK: Careful: calling words.remove(...) inside a for-each loop throws ConcurrentModificationException.
// HINT: words.removeIf(w -> w.length() < minLen);   or an Iterator with it.remove()
//
// Check it:  python check.py 14.2      (from the java-hands-on folder)
import java.util.*;

public class Ex2_RemoveShortWords {

    static void removeShort(List<String> words, int minLen) {
        words.removeIf(w -> w.length() < minLen);
    }
}
