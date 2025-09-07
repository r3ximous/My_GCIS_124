package main.java.side;

public class Chocolate {
    private int num;  
    
    public Chocolate(int num){ 
        this.num=num;  
    } 
    public static void main(String[] args)  
    { 
        Chocolate ch= new Chocolate(3); 
        System.out.println(ch.num);  
    }

}
