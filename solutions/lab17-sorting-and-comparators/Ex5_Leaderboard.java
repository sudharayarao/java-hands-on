// Lab 17 · Exercise 5 of 5 · Boss: leaderboard
//
// TASK: Each line is "player,points". A player can appear many times; add up their points.
// TASK: leaderboard(lines) returns lines like "1. Ana (250)", highest total first, ties by name A-Z.
// HINT: First a Map (merge) for the totals, then sort the entries, then number them.
//
// Check it:  python check.py 17.5      (from the java-hands-on folder)
import java.util.*;

public class Ex5_Leaderboard {

    static List<String> leaderboard(List<String> lines) {
        Map<String, Integer> totals = new HashMap<>();
        for (String line : lines) {
            String[] p = line.split(",");
            totals.merge(p[0].trim(), Integer.parseInt(p[1].trim()), Integer::sum);
        }
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(totals.entrySet());
        entries.sort(Map.Entry.<String, Integer>comparingByValue().reversed()
                .thenComparing(Map.Entry.comparingByKey()));
        List<String> out = new ArrayList<>();
        int rank = 1;
        for (Map.Entry<String, Integer> e : entries) {
            out.add(rank++ + ". " + e.getKey() + " (" + e.getValue() + ")");
        }
        return out;
    }
}
