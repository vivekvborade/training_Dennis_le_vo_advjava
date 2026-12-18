/*
 * Print even and odd numbers alternately from two threads using wait/notify.
 */
class EvenOddPrinter {
    private int number = 1;
    private final int limit;

    EvenOddPrinter(int limit) {
        this.limit = limit;
    }

    synchronized void printNumbers(boolean oddTurn) throws InterruptedException {
        while (number <= limit) {
            while (number <= limit && (number % 2 == 1) != oddTurn) {
                wait();
            }
            if (number <= limit) {
                System.out.println(number++);
                notifyAll();
            }
        }
        notifyAll();
    }
}

public class Q5AlternateEvenOddThreads {
    public static void main(String[] args) {
        EvenOddPrinter printer = new EvenOddPrinter(20);
        Thread oddThread = new Thread(() -> {
            try {
                printer.printNumbers(true);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }, "Odd thread");
        Thread evenThread = new Thread(() -> {
            try {
                printer.printNumbers(false);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }, "Even thread");

        oddThread.start();
        evenThread.start();
        try {
            oddThread.join();
            evenThread.join();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}
