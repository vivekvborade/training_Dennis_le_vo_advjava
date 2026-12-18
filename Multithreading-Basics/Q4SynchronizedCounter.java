/*
 * Increment a shared counter from two threads 1,000 times each, then fix the wrong result with synchronized.
 */
class Counter {
    private int value;

    void incrementUnsynchronized() {
        value++;
    }

    synchronized void incrementSynchronized() {
        value++;
    }

    int getValue() {
        return value;
    }
}

public class Q4SynchronizedCounter {
    private static final int INCREMENTS_PER_THREAD = 1000;

    private static Thread makeWorker(Counter counter, boolean useSynchronization) {
        return new Thread(() -> {
            for (int i = 0; i < INCREMENTS_PER_THREAD; i++) {
                if (useSynchronization) {
                    counter.incrementSynchronized();
                } else {
                    counter.incrementUnsynchronized();
                }
            }
        });
    }

    private static void runAndJoin(Thread first, Thread second) throws InterruptedException {
        first.start();
        second.start();
        first.join();
        second.join();
    }

    public static void main(String[] args) throws InterruptedException {
        Counter unsynchronizedCounter = new Counter();
        runAndJoin(makeWorker(unsynchronizedCounter, false), makeWorker(unsynchronizedCounter, false));
        System.out.println("Unsynchronized result (may vary): " + unsynchronizedCounter.getValue());

        Counter synchronizedCounter = new Counter();
        runAndJoin(makeWorker(synchronizedCounter, true), makeWorker(synchronizedCounter, true));
        System.out.println("Synchronized result: " + synchronizedCounter.getValue());
    }
}
