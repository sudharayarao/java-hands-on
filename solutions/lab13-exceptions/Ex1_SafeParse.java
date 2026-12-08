// Lab 13 · Exercise 1 of 5 · Warm-up · Catch a bad number
//
// TASK: parseOrZero(s) turns text into an int. If the text is not a number (or is null), return 0 instead of crashing.
// TASK: "42" -> 42, " 7 " -> 7, "abc" -> 0, "" -> 0, null -> 0.
// HINT: try { ... Integer.parseInt(s.trim()) ... } catch (NumberFormatException e) { ... }. Check null first.
//
// Check it:  python check.py 13.1      (from the java-hands-on folder)
public class Ex1_SafeParse {

    static int parseOrZero(String s) {
        if (s == null) return 0;
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
