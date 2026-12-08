// Lab 16 · Exercise 3 of 5 · Medium · Set math: both, either, only
//
// TASK: Return TreeSets (sorted). Don't change a or b: copy first.
// TASK: both(a, b) = in a AND b.  either(a, b) = in a OR b.  onlyInA(a, b) = in a but NOT b.
// HINT: Set<Integer> out = new TreeSet<>(a);  then out.retainAll(b) / out.addAll(b) / out.removeAll(b)
//
// Check it:  python check.py 16.3      (from the java-hands-on folder)
import java.util.*;

public class Ex3_SetMath {

    static Set<Integer> both(Set<Integer> a, Set<Integer> b) {
        Set<Integer> out = new TreeSet<>(a);
        out.retainAll(b);
        return out;
    }

    static Set<Integer> either(Set<Integer> a, Set<Integer> b) {
        Set<Integer> out = new TreeSet<>(a);
        out.addAll(b);
        return out;
    }

    static Set<Integer> onlyInA(Set<Integer> a, Set<Integer> b) {
        Set<Integer> out = new TreeSet<>(a);
        out.removeAll(b);
        return out;
    }
}
