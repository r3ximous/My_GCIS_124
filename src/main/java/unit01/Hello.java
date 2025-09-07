package main.java.unit01;
import java.util.Scanner;

public class Hello {
    public static void main(String[] args){
        helloYou();
    }

    public static void helloYou(){
        //Prompt the user to enter their name
        System.out.println("What is your name?");
        try (Scanner scan = new Scanner(System.in)) {
            String name = scan.nextLine();
            System.out.println("Hello " + name);
        }
    }
}
