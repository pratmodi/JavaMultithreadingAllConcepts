package multithreading;

public class CounterIncrementerMain {

    public static void main(String[] args) throws InterruptedException {
        ThreadIncrementer1 incrementer1 = new ThreadIncrementer1();
        incrementer1.start();
        incrementer1.isc.setCounter(incrementer1.isc.getCounter()+1);
        incrementer1.sleep(1000);
        ThreadIncrementer2 incrementer2 = new ThreadIncrementer2();
        incrementer2.start();
        incrementer2.isc.setCounter(incrementer1.isc.getCounter()+1);
        incrementer2.sleep(1000);
        incrementer1.join();
        ThreadIncrementer3 incrementer3 = new ThreadIncrementer3();
        incrementer3.start();
        incrementer3.isc.setCounter(incrementer2.isc.getCounter()+1);
        incrementer2.join();
        incrementer1.join();
        incrementer3.sleep(1000);
        ThreadIncrementer4 incrementer4 = new ThreadIncrementer4();
        incrementer4.start();
        incrementer4.isc.setCounter(incrementer3.isc.getCounter()+1);
        incrementer3.join();
        incrementer2.join();
        incrementer1.join();
        incrementer4.sleep(1000);
        ThreadIncrementer5 incrementer5 = new ThreadIncrementer5();
        incrementer5.start();
        incrementer5.isc.setCounter(incrementer4.isc.getCounter()+1);
        incrementer4.join();
        incrementer3.join();
        incrementer2.join();
        incrementer5.sleep(1000);
    }

}
