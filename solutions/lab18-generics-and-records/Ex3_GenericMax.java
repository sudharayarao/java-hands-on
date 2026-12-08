// Lab 18 · Exercise 3 of 5 · Medium · A generic method
//
// TASK: maxOf(items) returns the largest item of ANY comparable type (numbers, Strings, ...), or null if the list is empty.
// TASK: <T extends Comparable<T>> means "T must know how to compareTo another T".
//
// Check it:  python check.py 18.3      (from the java-hands-on folder)
import java.util.*;

public class Ex3_GenericMax {

    static <T extends Comparable<T>> T maxOf(List<T> items) {
        T best = null;
        for (T item : items) {
            if (best == null || item.compareTo(best) > 0) best = item;
        }
        return best;
    }
}
