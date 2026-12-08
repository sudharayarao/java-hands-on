// Lab 08 · Exercise 3 of 5 · Medium · Pass-by-value puzzle (predict, don't run)
//
// TASK: Read this code and work out what it prints, WITHOUT running it:
// TASK:     static void change(int x, int[] arr) { x = 99; arr[0] = 99; }
// TASK:     int x = 5;  int[] arr = {5};
// TASK:     change(x, arr);
// TASK:     System.out.println("x=" + x + ", arr[0]=" + arr[0]);
// TASK: Return the printed text from predict().
// HINT: Java copies the VALUE into the parameter. For an array, the value copied is the address of the same array.
//
// Check it:  python check.py 8.3      (from the java-hands-on folder)
public class Ex3_PassByValue {

    static String predict() {
        // TODO: write your code here
        return "x=?, arr[0]=?";
    }
}
