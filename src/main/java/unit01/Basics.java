package main.java.unit01;

public class Basics {
    public static void main(String[] args){
        three_seven();
    }

    public static void three_seven(){
        for (int i = 1; i <= 100; i++){
            if (i % 3 == 0 || i % 7 == 0){
                if (i % 3 == 0 && i % 7 == 0){
                    // do nothing
                } else {
                    System.out.println(i);
                }
            }
        }
    }
}
