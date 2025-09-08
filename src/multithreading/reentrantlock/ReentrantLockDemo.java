package multithreading.reentrantlock;

import java.util.concurrent.locks.ReentrantLock;

class SharedCounter {
    private int count = 0;
    private final ReentrantLock lock = new ReentrantLock();

    public void increment() {
        lock.lock(); // Acquire the lock
        try {
            count++;
            System.out.println(Thread.currentThread().getName() +
                    " incremented count to: " + count);
        } finally {
            lock.unlock(); // Always release the lock in a finally block
        }
    }

    public int getCount() {
        return count;
    }
}

public class ReentrantLockDemo {
    public static void main(String[] args) throws InterruptedException {
        SharedCounter counter = new SharedCounter();
        int numThreads = 5;
        Thread[] threads = new Thread[numThreads];

        Runnable task = () -> {
            for (int i = 0; i < 3; i++) {
                counter.increment();
            }
        };

        // Create and start threads
        for (int i = 0; i < numThreads; i++) {
            threads[i] = new Thread(task, "Thread-" + (i + 1));
            threads[i].start();
        }

        // Wait for all threads to finish
        for (Thread t : threads) {
            t.join();
        }
        System.out.println("Final count: " + counter.getCount());
    }
}
