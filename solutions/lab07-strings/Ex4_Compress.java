// Lab 07 · Exercise 4 of 5 · Challenge · Squeeze repeated letters
//
// TASK: compress("aaabccdddd") returns "a3b1c2d4": each letter followed by how many times it repeats in a row.
// TASK: compress("") returns "".
// HINT: Walk the string with an index; count while the next char is the same. Append to a StringBuilder (not String +=).
//
// Check it:  python check.py 7.4      (from the java-hands-on folder)
public class Ex4_Compress {

    static String compress(String s) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            int run = 0;
            while (i < s.length() && s.charAt(i) == c) {
                run++;
                i++;
            }
            sb.append(c).append(run);
        }
        return sb.toString();
    }
}
