// Lab 18 · Exercise 2 of 5 · Easy · Records: data classes in one line
//
// TASK: Pair is a generic record. A record gets its constructor, first(), second(), equals, hashCode and toString for free.
// TASK: Add swap(), which returns a new Pair with the two values swapped.
// TASK: new Pair<>("a", 1).swap() -> Pair[first=1, second=a]
//
// Check it:  python check.py 18.2      (from the java-hands-on folder)
public class Ex2_PairRecord {

    record Pair<A, B>(A first, B second) {
        Pair<B, A> swap() {
            // TODO: write your code here
            return null;
        }
    }
}
