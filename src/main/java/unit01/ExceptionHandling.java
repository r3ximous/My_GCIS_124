package main.java.unit01;
import java.util.Scanner;


public class ExceptionHandling {
    public static void main(String[] args){
        try{
            System.out.println("enter your age: ");
            Scanner s = new Scanner(System.in);
            int age = s.nextInt();
            s.close(); // Close the Scanner object
            System.out.println("Your age is: " + age);
            
        }
        catch(Exception a){
            System.out.println("Enter your age with a number: ");
        }
    }
}
