// Lab 07 · Exercise 1 of 5 · Warm-up · Initials
//
// TASK: initials("ada lovelace") returns "AL". Extra spaces between or around words don't matter.
// HINT: name.trim().split("\\s+") splits on any run of spaces. word.charAt(0), Character.toUpperCase(...)
//
// Check it:  python check.py 7.1      (from the java-hands-on folder)
public class Ex1_Initials {

    static String initials(String name) {
        StringBuilder sb = new StringBuilder();
        for (String word : name.trim().split("\\s+")) {
            sb.append(Character.toUpperCase(word.charAt(0)));
        }
        return sb.toString();
    }
}
