package multithreading.concurrent_linked_queue;

import java.util.concurrent.ConcurrentLinkedQueue;

public class ConcurrentLinkedQueueDemo {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentLinkedQueue<Integer> queue = new ConcurrentLinkedQueue<>();

        // Producer thread - adds elements to the queue
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                queue.offer(i);
                System.out.println(Thread.currentThread().getName() + " added: " + i);
                try {
                    Thread.sleep(100); // Simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Producer");

        // Consumer thread - removes elements from the queue
        Thread consumer = new Thread(() -> {
            int count = 0;
            while (count < 5) { // Wait until 5 items are consumed
                Integer item = queue.poll();
                if (item != null) {
                    System.out.println(Thread.currentThread().getName() + " removed: " + item);
                    count++;
                }
                try {
                    Thread.sleep(150); // Simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Consumer");

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        System.out.println("Queue is empty: " + queue.isEmpty());
    }
}
