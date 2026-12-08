// Lab 14 · Exercise 4 of 5 · Challenge · Merge two sorted lists
//
// TASK: a and b are each sorted. merge(a, b) returns one sorted list with everything, WITHOUT calling sort.
// HINT: Two pointers i and j. Take the smaller of a.get(i) and b.get(j), move that pointer. Then add what's left.
//
// Check it:  python check.py 14.4      (from the java-hands-on folder)
import java.util.*;

public class Ex4_MergeSorted {

    static List<Integer> merge(List<Integer> a, List<Integer> b) {
        List<Integer> out = new ArrayList<>();
        int i = 0, j = 0;
        while (i < a.size() && j < b.size()) {
            if (a.get(i) <= b.get(j)) out.add(a.get(i++));
            else out.add(b.get(j++));
        }
        while (i < a.size()) out.add(a.get(i++));
        while (j < b.size()) out.add(b.get(j++));
        return out;
    }
}
