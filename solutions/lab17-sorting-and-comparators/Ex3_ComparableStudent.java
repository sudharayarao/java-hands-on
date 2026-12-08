// Lab 17 · Exercise 3 of 5 · Medium · Comparable: teach a class how to sort itself
//
// TASK: Student implements Comparable<Student>. compareTo puts HIGHER marks first; equal marks go by name A-Z.
// TASK: ranking(students) sorts a copy and returns just the names.
// HINT: compareTo returns negative if this comes first, positive if other comes first, 0 if equal.
// HINT: Integer.compare(other.marks, this.marks) gives "higher first".
//
// Check it:  python check.py 17.3      (from the java-hands-on folder)
import java.util.*;

public class Ex3_ComparableStudent {

    static class Student implements Comparable<Student> {
        String name;
        int marks;
        Student(String name, int marks) { this.name = name; this.marks = marks; }

        public int compareTo(Student other) {
            if (marks != other.marks) return Integer.compare(other.marks, marks);
            return name.compareTo(other.name);
        }
    }

    static List<String> ranking(List<Student> students) {
        List<Student> copy = new ArrayList<>(students);
        Collections.sort(copy);
        List<String> names = new ArrayList<>();
        for (Student s : copy) names.add(s.name);
        return names;
    }
}
