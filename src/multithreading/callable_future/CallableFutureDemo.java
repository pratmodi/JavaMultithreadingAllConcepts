package multithreading.callable_future;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class SumTask implements Callable<Integer> {
    private final int number;

    public SumTask(int number) {
        this.number = number;
    }

    @Override
    public Integer call() throws Exception {
        int sum = 0;
        for (int i = 1; i <= number; i++) {
            sum += i;
            Thread.sleep(50); // Simulate work
        }
        return sum;
    }
}

public class CallableFutureDemo {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Create Callable tasks
        Callable<Integer> task1 = new SumTask(5);
        Callable<Integer> task2 = new SumTask(10);

        // Submit tasks and receive Futures
        Future<Integer> future1 = executor.submit(task1);
        Future<Integer> future2 = executor.submit(task2);

        try {
            // Get the results (blocking calls)
            System.out.println("Sum from 1 to 5: " + future1.get());
            System.out.println("Sum from 1 to 10: " + future2.get());
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }
    }
}
