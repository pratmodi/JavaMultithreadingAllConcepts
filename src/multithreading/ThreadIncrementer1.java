package multithreading;

public class ThreadIncrementer1 extends Thread {

    IncrementSharedCounter isc = new IncrementSharedCounter();

    @Override
    public void run() {
        isc.setCounter(1);
        System.out.println("Inside "+this.getName()+" thread, calling run() method");
        System.out.println("Inside "+this.getName()+ "counter value: "+isc.getCounter());
    }
}
