package multithreading.cyclic_barrier;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

class Task implements Runnable {
    private final CyclicBarrier barrier;
    private final String name;

    public Task(CyclicBarrier barrier, String name) {
        this.barrier = barrier;
        this.name = name;
    }

    @Override
    public void run() {
        try {
            System.out.println(name + " is performing initial work.");
            Thread.sleep((long) (Math.random() * 2000)); // simulate work
            System.out.println(name + " is waiting at the barrier.");

            barrier.await(); // Wait until all threads reach this point

            System.out.println(name + " passed the barrier and continues work.");

        } catch (InterruptedException | BrokenBarrierException e) {
            e.printStackTrace();
        }
    }
}

public class CyclicBarrierDemo {
    public static void main(String[] args) {
        final int NUM_THREADS = 3;
        CyclicBarrier barrier = new CyclicBarrier(NUM_THREADS, () -> {
            System.out.println("All parties have arrived at the barrier, lets proceed.");
        });

        for (int i = 1; i <= NUM_THREADS; i++) {
            new Thread(new Task(barrier, "Thread-" + i)).start();
        }
    }
}
