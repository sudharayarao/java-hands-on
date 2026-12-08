// Lab 15 · Exercise 3 of 5 · Medium · Group into lists
//
// TASK: groupByFirst(words) groups words by their first letter, keeping the input order inside each group.
// TASK: ["apple","bean","avocado","banana","cherry"] -> {a=[apple, avocado], b=[bean, banana], c=[cherry]}
// HINT: groups.computeIfAbsent(letter, k -> new ArrayList<>()).add(word);  Use a TreeMap.
//
// Check it:  python check.py 15.3      (from the java-hands-on folder)
import java.util.*;

public class Ex3_GroupByLetter {

    static Map<Character, List<String>> groupByFirst(List<String> words) {
        Map<Character, List<String>> groups = new TreeMap<>();
        for (String w : words) {
            groups.computeIfAbsent(w.charAt(0), k -> new ArrayList<>()).add(w);
        }
        return groups;
    }
}
