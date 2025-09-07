package main.java.unit01;

public class Arrays {
    
    public static void main(String[] args){
        String[] fruits = {"apple", "banana", "orange", "pear", "grape"};
        System.out.println(fruits.length);

        for(int i = 0; i < fruits.length; i++){
            System.out.println(fruits[i]);
        }

        int[] arr;
        arr = new int[6]; // allocate memory for 6 integers

        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 20;
        arr[3] = 45;
        arr[4] = 80;
        arr[5] = 20;

        for(int i = 0; i < arr.length; i++){
            System.out.println("Element at index " + i + ": " + arr[i]);
        }


    }
}
