package main.java.unit10;
import java.util.Scanner;

public class AnonymousCounter {
    
    /**
     * Method to print the counter
     * the counter will print the name and the count
     * 
     * @param name
     */
    private static void counter (String name){
        for(int count = 1; count < 101; count++){
            System.out.println(name + ":" + count);
            count++;
        }
    }

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number of counters: ");
        int n = in.nextInt();
        in.close(); 

        // Create n threads to run the counter method
        for (int i = 0; i < n; i++){
            Thread counterThread = null;
            String name = "Counter " + (i);
            // Create a thread using anonymous class
            if(i % 2 == 0){
                // Create a thread using anonymous class
                counterThread = new Thread(new Runnable(){
                    public void run(){
                        counter(name); // the counter will print the name and the count
                    }
                });
            } 
            else {
                // Create a thread using lambda expression
                counterThread = new Thread(() -> counter(name));
            }
            counterThread.start();
        }
    }
} 