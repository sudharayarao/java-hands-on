// Lab 07 · Exercise 5 of 5 · Boss: can I build the word? (Karat favourite)
//
// TASK: canBuild(word, letters) is true when word can be spelled using the letters, each letter used at most once.
// TASK: canBuild("cat", "tacx") -> true;  canBuild("cool", "cola") -> false (only one o).  Lowercase a-z only.
// HINT: int[] count = new int[26]; count letters with count[c - 'a']++, then use them up for the word.
// HINT: If any count goes below 0, the answer is false.
//
// Check it:  python check.py 7.5      (from the java-hands-on folder)
public class Ex5_CanBuild {

    static boolean canBuild(String word, String letters) {
        int[] count = new int[26];
        for (char c : letters.toCharArray()) count[c - 'a']++;
        for (char c : word.toCharArray()) {
            if (--count[c - 'a'] < 0) return false;
        }
        return true;
    }
}
