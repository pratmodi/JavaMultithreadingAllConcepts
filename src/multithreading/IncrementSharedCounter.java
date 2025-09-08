package multithreading;

/*

 Increment shared counter with multiple threads

Write a Java program to create and start multiple threads that increment a shared counter variable concurrently.

*/

public class IncrementSharedCounter {

    private int counter;

    IncrementSharedCounter(){
        synchronized (this) {
            counter = 0;
        }

    }

    public synchronized int getCounter() {
        return counter;
    }

    public synchronized void setCounter(int counter) {
        this.counter = counter;
    }
}
