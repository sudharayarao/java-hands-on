// Lab 20 · Exercise 1 of 5 · Warm-up · Start a thread and wait for it
//
// TASK: runInThread() starts a new Thread that stores its own name into the result array, waits for it with join(),
// TASK: and returns what it stored. Name the thread "helper", so the answer is "helper".
// HINT: Thread t = new Thread(() -> result[0] = Thread.currentThread().getName(), "helper");  t.start();  t.join();
//
// Check it:  python check.py 20.1      (from the java-hands-on folder)
public class Ex1_StartAThread {

    static String runInThread() throws InterruptedException {
        String[] result = new String[1];
        Thread t = new Thread(() -> result[0] = Thread.currentThread().getName(), "helper");
        t.start();
        t.join();
        return result[0];
    }
}
