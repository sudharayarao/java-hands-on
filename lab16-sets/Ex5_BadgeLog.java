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
        // TODO: write your code here
        return List.of(List.of(), List.of());
    }
}
