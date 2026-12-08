// Lab 04 · Exercise 1 of 5 · Warm-up · Letter grade
//
// TASK: grade(score): 90 and up "A", 80 and up "B", 70 and up "C", 60 and up "D", otherwise "F".
// HINT: if / else if / else, checking the biggest number first.
//
// Check it:  python check.py 4.1      (from the java-hands-on folder)
public class Ex1_LetterGrade {

    static String grade(int score) {
        if (score >= 90) return "A";
        else if (score >= 80) return "B";
        else if (score >= 70) return "C";
        else if (score >= 60) return "D";
        else return "F";
    }
}
