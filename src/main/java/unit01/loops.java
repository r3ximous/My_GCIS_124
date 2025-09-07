package main.java.unit01;

public class loops {
    public static void main(String[] args){
        
        // while loop
        int count = 0;
        while (count < 10){
            System.out.println("count: " + count);
            //count = count + 1;
            count++;
            //count += 1;
        }
        
        //for loop
        for(int i = 0; i < 10; i++){
            System.out.println("i: " + i);
        }
    }
}
