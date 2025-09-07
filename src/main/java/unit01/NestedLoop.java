package main.java.unit01;

public class NestedLoop {
    public static void printTableUsingNestedLoop(int table[][]){
        int i;
        int j;

        for (i = 0; i < table.length; i++){
            for (j = 0; j < table[i].length; j++){
                System.out.print(table[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        int[][] table = {
        {1,2,3,4,5},
        {2,4,6,8,10},
        {3,6,9,12,15},
        {4,8,12,16,20},
        {5,10,15,20,25}};
        
        printTableUsingNestedLoop(table);
    }
}
