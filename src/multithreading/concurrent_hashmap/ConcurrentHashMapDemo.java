package multithreading.concurrent_hashmap;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();

        // Writer thread - adds entries to the map
        Thread writer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                map.put("Key" + i, i);
                System.out.println(Thread.currentThread().getName() + " put: Key" + i + " => " + i);
                try {
                    Thread.sleep(100); // Simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Writer");

        // Reader thread - reads entries from the map
        Thread reader = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                Integer value = map.get("Key" + i);
                System.out.println(Thread.currentThread().getName() + " read: Key" + i + " => " + value);
                try {
                    Thread.sleep(150); // Simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Reader");

        writer.start();
        reader.start();

        writer.join();
        reader.join();

        System.out.println("Final map content: " + map);
    }
}
