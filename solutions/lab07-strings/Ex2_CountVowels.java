// Lab 07 · Exercise 2 of 5 · Easy · Count the vowels
//
// TASK: countVowels(s) counts a, e, i, o, u in upper or lower case. countVowels("Java Rocks") is 3.
// HINT: Loop over s.toLowerCase().toCharArray() and check "aeiou".indexOf(c) >= 0
//
// Check it:  python check.py 7.2      (from the java-hands-on folder)
public class Ex2_CountVowels {

    static int countVowels(String s) {
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) count++;
        }
        return count;
    }
}
