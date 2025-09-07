package main.java.unit10;

public class CounterThread extends Thread {
    public CounterThread(String name){
        super(name);
    }

    @Override
    public void run(){
        int count = 1;
        while (count < 101){
            System.out.println(Thread.currentThread().getName() + ":" + count);
            count++;
        }
    }

    public static void main(String[] args) throws InterruptedException{
        Thread counter = new CounterThread("Counter 1");
        Thread counter2 = new CounterThread("Counter 2");
        Thread counter3 = new CounterThread("Counter 3");
        counter.start();
        counter2.start();
        counter3.start();
        counter.join();
        counter3.join();
    }

}
