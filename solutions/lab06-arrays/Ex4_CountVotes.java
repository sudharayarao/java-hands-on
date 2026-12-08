// Lab 06 · Exercise 4 of 5 · Challenge · Count votes with an array
//
// TASK: votes holds candidate numbers 0..candidates-1. tally(votes, candidates) returns how many votes each got.
// TASK: tally({0, 2, 1, 2, 2}, 3) returns {1, 1, 3}.
// HINT: The vote IS the index:  counts[v]++;
//
// Check it:  python check.py 6.4      (from the java-hands-on folder)
public class Ex4_CountVotes {

    static int[] tally(int[] votes, int candidates) {
        int[] counts = new int[candidates];
        for (int v : votes) counts[v]++;
        return counts;
    }
}
