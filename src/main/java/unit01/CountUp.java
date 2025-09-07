package main.java.unit01;

public class CountUp {
    public static void main(String[] args){
        int num = 0;

        int sum1 = countWhile(num);
        int sum2 = countFor(num);
        
        System.out.println("start: " + num);
        System.out.println("sum of loop from 0 to 100 using while loop: " + sum1);
        System.out.println("sum of loop from 0 to 100 using for loop: " + sum2);
    }

    public static int countWhile(int n){
        int num = 0;
        while(n < 100){
            num = num + n;
            n++;
        }
        return num;
    }

    public static int countFor(int num){
        for(int i = 0; i < 100; i++){
            num = num + i;
        }
        return num;
    }
}
