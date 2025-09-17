package com.thread;

public class ThreadTest {
    public static void main(String arg[]){
        Counter counter = new Counter();

        Thread t1 = new CounterThread(counter);
        Thread t2 = new CounterThread(counter);
        Thread t3 = new CounterThread(counter);

        t1.start();
        t2.start();
        t3.start();

        // Wait for all threads to finish
        try {
            t1.join();
            t2.join();
            t3.join();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Print the final count
        System.out.println("Final count: "
                + counter.getCount());
    }
}

class Counter{
    private int count;

    public synchronized void increment(){
        count++;
    }

    public int getCount(){
        return count;
    }
}

class CounterThread extends Thread{
    private Counter counter;

    public CounterThread(Counter counter){
        this.counter = counter;
    }

    @Override public void run(){
        System.out.println("Running the Thread");
        for(int i=0;i<1000;i++){
            counter.increment();
        }
    }

}
