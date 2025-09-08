package multithreading.semaphore_for_synchronization;

import java.util.concurrent.Semaphore;

class SharedResource {
    private int value = 0;

    public void useResource(String threadName) throws InterruptedException {
        value++;
        System.out.println(threadName + " is using the shared resource. Value: " + value);
        Thread.sleep(1000); // simulate resource usage
        value--;
    }
}

class Worker implements Runnable {
    private final Semaphore semaphore;
    private final SharedResource resource;

    public Worker(Semaphore semaphore, SharedResource resource) {
        this.semaphore = semaphore;
        this.resource = resource;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        try {
            System.out.println(threadName + " is waiting for a permit.");
            semaphore.acquire(); // acquire a permit
            System.out.println(threadName + " acquired a permit.");
            resource.useResource(threadName);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            System.out.println(threadName + " released the permit.");
            semaphore.release(); // release the permit
        }
    }
}

public class SemaphoreDemo {
    public static void main(String[] args) throws InterruptedException {
        final int NUM_THREADS = 5;
        final int NUM_PERMITS = 2;
        Semaphore semaphore = new Semaphore(NUM_PERMITS);
        SharedResource resource = new SharedResource();

        Thread[] threads = new Thread[NUM_THREADS];
        for (int i = 0; i < NUM_THREADS; i++) {
            threads[i] = new Thread(new Worker(semaphore, resource), "Thread-" + (i + 1));
            threads[i].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
        System.out.println("All threads finished.");
    }
}
