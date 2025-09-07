package main.java.unit05;

import java.util.ArrayList;
//import java.util.List;
//import java.util.Iterator;

public class ArrayListOperations {
    public static void main(String[] args){
        ArrayList<Integer> nums = new ArrayList<Integer>();
        for (int i = 1; i <= 3; i++) 
        {
            nums.add(i);
        }
        nums.add(2, 4);
        System.out.println("The Numbers are: " + nums);

        System.out.println(nums.get(1));
        nums.contains(2);


    }
}
