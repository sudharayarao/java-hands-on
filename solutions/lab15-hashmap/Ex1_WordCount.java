// Lab 15 · Exercise 1 of 5 · Warm-up · Count words with a map
//
// TASK: wordCount(text) returns how many times each word appears, lowercased, sorted by word.
// TASK: Return a TreeMap so the words come out sorted: "the cat saw The dog" -> {cat=1, dog=1, saw=1, the=2}
// HINT: counts.merge(word, 1, Integer::sum);   split with text.trim().split("\\s+")
//
// Check it:  python check.py 15.1      (from the java-hands-on folder)
import java.util.*;

public class Ex1_WordCount {

    static Map<String, Integer> wordCount(String text) {
        Map<String, Integer> counts = new TreeMap<>();
        if (text.isBlank()) return counts;
        for (String w : text.trim().toLowerCase().split("\\s+")) {
            counts.merge(w, 1, Integer::sum);
        }
        return counts;
    }
}
