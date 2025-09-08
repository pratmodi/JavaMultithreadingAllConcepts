package multithreading;

public class ThreadIncrementer4 extends  Thread {

    IncrementSharedCounter isc = new IncrementSharedCounter();

    @Override
    public void run() {
        int counter = isc.getCounter();
        isc.setCounter(counter++);
        System.out.println("Inside "+this.getName()+" thread, calling run() method");
        System.out.println("Inside "+this.getName()+ "counter value: "+isc.getCounter());
    }


}
