/*
 * Create a thread using a lambda Runnable.
 */
public class Q2LambdaRunnable {
    public static void main(String[] args) {
        Runnable task = () -> System.out.println("Hello from a thread created with a lambda Runnable.");
        Thread worker = new Thread(task);
        worker.start();
    }
}
