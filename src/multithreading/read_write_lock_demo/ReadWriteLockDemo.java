package multithreading.read_write_lock_demo;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class SharedData {
    private int data = 0;
    private final ReadWriteLock rwLock = new ReentrantReadWriteLock();

    // Read method with read lock
    public int read() {
        rwLock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + " read data: " + data);
            return data;
        } finally {
            rwLock.readLock().unlock();
        }
    }

    // Write method with write lock
    public void write(int value) {
        rwLock.writeLock().lock();
        try {
            data = value;
            System.out.println(Thread.currentThread().getName() + " wrote data: " + data);
        } finally {
            rwLock.writeLock().unlock();
        }
    }
}

public class ReadWriteLockDemo {
    public static void main(String[] args) {
        SharedData sharedData = new SharedData();

        // Writer thread
        Thread writer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                sharedData.write(i);
                try {
                    Thread.sleep(150); // simulate write delay
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Writer");

        // Reader thread
        Runnable readerTask = () -> {
            for (int i = 0; i < 5; i++) {
                sharedData.read();
                try {
                    Thread.sleep(100); // simulate read delay
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        Thread reader1 = new Thread(readerTask, "Reader-1");
        Thread reader2 = new Thread(readerTask, "Reader-2");

        writer.start();
        reader1.start();
        reader2.start();
    }
}
