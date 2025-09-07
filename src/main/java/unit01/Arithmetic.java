package main.java.unit01;

public class Arithmetic {
    public static void main(String[] args){
        int a = 5; int b = 2;
        double z = 5.5; double y = 2.2;
        Object [] equate = {"a * b", a * b,
                         "a - z", a - z,
                         "y % b", a % b,
                         "z + y", z / y,};
        for (int i = 0; i < equate.length; i+=2){
            System.out.println("\n"+equate[i]+" : "+equate[i+1]);
        }
    }
}
