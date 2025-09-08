package multithreading.increment_counter_concurrently;

// Counter.java
class Counter {
    private int count = 0;
    // Synchronized increment method to ensure thread safety
    public synchronized void increment() {
        count++;
    }
    public synchronized int getCount() {
        return count;
    }
}

// IncrementThread.java
public class IncrementThread extends Thread {
    private Counter counter;
    private int incrementsPerThread;

    public IncrementThread(Counter counter, int incrementsPerThread) {
        this.counter = counter;
        this.incrementsPerThread = incrementsPerThread;
    }

    public void run() {
        for (int i = 0; i < incrementsPerThread; i++) {
            counter.increment();
        }
    }
}

// Main.java
class Main {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        int numThreads = 6;
        int incrementsPerThread = 10000;
        IncrementThread[] threads = new IncrementThread[numThreads];

        // Create and start the threads
        for (int i = 0; i < numThreads; i++) {
            threads[i] = new IncrementThread(counter, incrementsPerThread);
            threads[i].start();
        }

        // Wait for all threads to finish
        for (IncrementThread thread : threads) {
            thread.join();
        }

        System.out.println("Final count: " + counter.getCount());
    }
}
