// Lab 15 · Exercise 2 of 5 · Easy · Look up with a default
//
// TASK: lookup(book, name) returns the number, or "unknown" if the name isn't there.
// TASK: invert(book) returns a TreeMap from number back to name.
// HINT: book.getOrDefault(name, "unknown");  for (Map.Entry<String, String> e : book.entrySet()) ...
//
// Check it:  python check.py 15.2      (from the java-hands-on folder)
import java.util.*;

public class Ex2_PhoneBook {

    static String lookup(Map<String, String> book, String name) {
        return book.getOrDefault(name, "unknown");
    }

    static Map<String, String> invert(Map<String, String> book) {
        Map<String, String> out = new TreeMap<>();
        for (Map.Entry<String, String> e : book.entrySet()) {
            out.put(e.getValue(), e.getKey());
        }
        return out;
    }
}
