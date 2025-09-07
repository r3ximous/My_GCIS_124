package main.java.unit01;
import java.util.Scanner;


public class Calculon {
    public void main(){
        //setup
        float x = 10f;
        int y = 5 ;
        
        //execution
        output(x, y);

        //verification
        System.out.println("\n Enter two numbers to perform an operation on them.");
        
        //teardown
        try (Scanner scan = new Scanner(System.in)) {
            //get input
            float a = scan.nextFloat();
            float b = scan.nextInt();

            //output from input
            output(a, (int)b);
        }
    }

    //operations
    public static float add(float a, int b){return a + b;}

    public static float subtract(float a, int b){return a - b;}

    public static float multiply(float a, int b){return a * b;}

    public static float divide(float a, int b){return a / b;}

    public static float modulo(float a, int b){return a % b;}

    public static float raise(float base, int exponent){
        float result = 1;
        for(int i = 0; i < exponent; i++){
            result *= base;
        }
        return result;
    }

    public static float factorial (int n){
        int result = 1;
        while (n > 0){
            result *= n;
            n--;
        }
        return result;
    }

    //output function
    public static void output(float x, int y){
        Object [] opps = {add(x, y), subtract(x, y), multiply(x, y), divide(x, y), modulo(x, y), raise(x, y), factorial(y)};
        String [] oppsStr = {"+", "-", "*", "/", "%", "^", "!"};

        for(int i = 0; i < opps.length; i++){
            System.out.println(x + " " + oppsStr[i] + " " + y + " = " + opps[i]);
        }
    }
}
