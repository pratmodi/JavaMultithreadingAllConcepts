package multithreading.countdown_latch_demo;

import java.util.concurrent.CountDownLatch;

class Worker implements Runnable {
    private final CountDownLatch startSignal;
    private final CountDownLatch doneSignal;
    private final String name;

    public Worker(CountDownLatch startSignal, CountDownLatch doneSignal, String name) {
        this.startSignal = startSignal;
        this.doneSignal = doneSignal;
        this.name = name;
    }

    public void run() {
        try {
            startSignal.await(); // Wait for the start signal
            System.out.println(name + " started working.");
            Thread.sleep((long) (Math.random() * 2000)); // Simulate work
            System.out.println(name + " finished working.");
            doneSignal.countDown(); // Signal completion
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class CountDownLatchDemo {
    public static void main(String[] args) throws InterruptedException {
        final int numWorkers = 3;

        CountDownLatch startSignal = new CountDownLatch(1);
        CountDownLatch doneSignal = new CountDownLatch(numWorkers);

        for (int i = 1; i <= numWorkers; i++) {
            new Thread(new Worker(startSignal, doneSignal, "Worker-" + i)).start();
        }

        System.out.println("Main thread doing some setup work before starting workers...");
        Thread.sleep(1000); // Simulate setup time

        System.out.println("Main thread starting all workers.");
        startSignal.countDown(); // Let all worker threads proceed

        doneSignal.await(); // Wait for all workers to finish
        System.out.println("All workers finished. Main thread proceeding.");
    }
}
