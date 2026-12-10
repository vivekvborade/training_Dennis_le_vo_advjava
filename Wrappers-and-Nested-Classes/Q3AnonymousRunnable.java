/*
 * Create an anonymous class that implements Runnable and prints a message.
 */
public class Q3AnonymousRunnable {
    public static void main(String[] args) {
        Runnable task = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello from the anonymous Runnable class!");
            }
        };

        task.run();
    }
}
