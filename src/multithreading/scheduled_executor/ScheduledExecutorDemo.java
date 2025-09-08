package multithreading.scheduled_executor;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorDemo {
    public static void main(String[] args) {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        Runnable task1 = () -> System.out.println("Task 1 executed at: " + System.currentTimeMillis());
        Runnable task2 = () -> System.out.println("Task 2 executed at: " + System.currentTimeMillis());

        // Schedule task1 to run once after a 3 seconds delay
        scheduler.schedule(task1, 3, TimeUnit.SECONDS);

        // Schedule task2 to run repeatedly, initial delay 1 second, then every 2 seconds
        scheduler.scheduleAtFixedRate(task2, 1, 2, TimeUnit.SECONDS);

        // Let the scheduler run for 8 seconds then shut down
        try {
            Thread.sleep(8000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        scheduler.shutdown();
        System.out.println("Scheduler shut down.");
    }
}
