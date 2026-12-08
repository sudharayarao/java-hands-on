// Lab 07 · Exercise 3 of 5 · Medium · Palindrome check
//
// TASK: isPalindrome(s) is true when s reads the same backwards, ignoring case and anything that isn't a letter or digit.
// TASK: "Race car" -> true, "A man, a plan, a canal: Panama" -> true, "Java" -> false.
// HINT: Keep only Character.isLetterOrDigit(c) characters (lowercased) in a StringBuilder, then compare it with its .reverse().
//
// Check it:  python check.py 7.3      (from the java-hands-on folder)
public class Ex3_Palindrome {

    static boolean isPalindrome(String s) {
        StringBuilder clean = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) clean.append(Character.toLowerCase(c));
        }
        String forward = clean.toString();
        return forward.equals(clean.reverse().toString());
    }
}
