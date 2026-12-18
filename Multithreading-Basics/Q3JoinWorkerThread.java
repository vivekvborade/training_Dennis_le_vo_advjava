/*
 * Use join() so the main thread waits for a worker thread to finish.
 */
public class Q3JoinWorkerThread {
    public static void main(String[] args) {
        Thread worker = new Thread(() -> {
            for (int number = 1; number <= 3; number++) {
                System.out.println("Worker is working: " + number);
                try {
                    Thread.sleep(300);
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            System.out.println("Worker finished.");
        });

        worker.start();
        try {
            worker.join();
            System.out.println("Main continues after the worker finishes.");
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted while waiting.");
        }
    }
}
