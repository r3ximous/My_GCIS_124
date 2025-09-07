package main.java.unit01;

public class helloname {
    public static void main(String[] args){
        String msg = hello_name("Maxwell", "Joseph");
        System.out.println(msg);
    }

    public static String hello_name(String fname, String lname){
        String msg = "\nHello, "+fname+" "+lname+"!\n";
        return msg;
    }
}
