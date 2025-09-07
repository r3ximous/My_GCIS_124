package main.java.unit01;
import java.lang.String;

public class Primitives{
    public static void main(String[] args){
        // four different types of primitives
        int i = 1234567890;
        short s = 12345;
        long l = 1234567890123456789L;
        byte b = 127;
        float f = 1.2345678901234567890F;
        double d = 1.2345678901234567890;
        char c = 'A';
        boolean bool = true;
        String name = "Maxwell";

            Object[] prims = {"byte", b,
                    "short", s, 
                    "interger", i, 
                    "long", l,  
                    "float", f, 
                    "double", d, 
                    "char", c, 
                    "boolean", bool, 
                    "string", name};
        
        result (prims);
    }

    public static void result(Object[] arr){
        for(int i = 0; i < arr.length; i+=2){
            System.out.println("\n"+arr[i]+" = "+arr[i+1]);
        }
    }
}