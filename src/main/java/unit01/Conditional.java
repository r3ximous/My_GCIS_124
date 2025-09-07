package main.java.unit01;

public class Conditional {
    public static void main(String[] args){
        int n = 10;
        int m = 9;
        int o = 35;
        int p = 37;

        Object[] var = {n, m, o, p};
        for(int i = 0; i < var.length; i++){
            System.out.println(evenlyDivisible((int)var[i]));
        }
        
        System.out.println("\nNow for the first 100 numbers:");

        while (n < 100){
            System.out.println(evenlyDivisible(n));
            n+=3;
        }
    }

    public static String evenlyDivisible(int n){
        if(n % 2 == 0){
            String r =  n + " is even";
            return r;
        } else if(n % 3 == 0){
            String r = n + " is divisible by 3";
            return r;
        } else if(n % 5 == 0){
            String r = n + " is divisible by 5";
            return r;
        }else if(n % 2 != 0 && n % 3 != 0 && n % 5 != 0){
            String r = n + " is odd but not divisible by 3 or 5";
            return r;
        } else {
            String r = " I don't know what you did, but you broke it.";
            return r;
        }
    }
}
