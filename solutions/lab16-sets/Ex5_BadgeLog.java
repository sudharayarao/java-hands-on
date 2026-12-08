// Lab 16 · Exercise 5 of 5 · Boss: badge log (Karat classic)
//
// TASK: records[i] = {name, "enter" or "exit"}, in time order. Everyone starts outside.
// TASK: Return two SORTED lists:
// TASK:   [0] people who entered without exiting (entered while already inside, or still inside at the end)
// TASK:   [1] people who exited without entering (exited while outside)
// HINT: Set<String> inside. inside.add(name) returns false if they were already in; inside.remove(name) returns false if they weren't.
//
// Check it:  python check.py 16.5      (from the java-hands-on folder)
import java.util.*;

public class Ex5_BadgeLog {

    static List<List<String>> badgeProblems(String[][] records) {
        Set<String> inside = new HashSet<>();
        Set<String> noExit = new TreeSet<>(), noEnter = new TreeSet<>();
        for (String[] r : records) {
            String name = r[0];
            if (r[1].equals("enter")) {
                if (!inside.add(name)) noExit.add(name);
            } else {
                if (!inside.remove(name)) noEnter.add(name);
            }
        }
        noExit.addAll(inside);
        return List.of(new ArrayList<>(noExit), new ArrayList<>(noEnter));
    }
}
