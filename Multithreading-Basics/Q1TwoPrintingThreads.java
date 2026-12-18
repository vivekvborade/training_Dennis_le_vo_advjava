/*
 * Create two threads that print numbers 1–5 with a 500 ms delay.
 */
class NumberPrinter implements Runnable {
    private final String threadName;

    NumberPrinter(String threadName) {
        this.threadName = threadName;
    }

    @Override
    public void run() {
        for (int number = 1; number <= 5; number++) {
            System.out.println(threadName + ": " + number);
            try {
                Thread.sleep(500);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

public class Q1TwoPrintingThreads {
    public static void main(String[] args) {
        Thread first = new Thread(new NumberPrinter("Thread 1"));
        Thread second = new Thread(new NumberPrinter("Thread 2"));
        first.start();
        second.start();
    }
}
