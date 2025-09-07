package main.java.unit01;

import java.util.Arrays;

public class Array_of_square {
    public static void main(String[] args){
        int[] numbers =  new int[5];
        numbers[0] = 2;
        numbers[1] = 3;
        numbers[2] = 5;
        numbers[3] = 7;
        numbers[4] = 11;

        for(int i = 0; i < numbers.length; i++){
            System.out.println(numbers[i]);
        }

        System.out.println(Arrays.toString(numbers));
    }
}
