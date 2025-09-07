package main.java.unit01;

public class Casting {
    public static void main(String[] args){
        int x = 10 ;
        long y= x;
        //works

        long x1 =  3_000_000_000_000L;
        int y1 = (int) x1;
        //prints 2112827392

        char x2 = '1';
        int y2 = x2;
        //prints 49
        
        int x3 = 64;
        char y3 = (char) x3;
        //prints @

        boolean x4 = true;
        //int y4 = (int) x4;
        // conversion doesn't work for boolean

        System.out.println(y);
        System.out.println(y1);
        System.out.println(y2);
        System.out.println(y3);

        System.out.println(x4);

    }
}
