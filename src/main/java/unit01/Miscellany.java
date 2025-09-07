package main.java.unit01;
import java.util.Arrays;


public class Miscellany {
    public static void main(String[] args){
        String str = "Hello World!";
        String R_str = reverseChar(str);
        String R_str2 = "method 2: "+ reverseString(str);
        
        int x = 13;
        int row = 3;
        int collumns = 4;
        
        int[] Ax = squares(x);
        int[][] table = multiplicationTable(row, collumns);

        System.out.println(str);
        System.out.println(R_str);
        System.out.println(R_str2);

        System.out.println("\n"+Arrays.toString(Ax));
        System.out.println("\n"+ Arrays.deepToString(table));

    }

    public static String reverseChar(String str){
        char[] charArray = str.toCharArray();
        char[] reversedArray = new char[charArray.length];

        for(int i = charArray.length - 1; i >= 0 ;i--){
            reversedArray[i] = charArray[charArray.length - 1 - i];
        }

        String reversedString = new String(reversedArray);
        return reversedString;
    }

    public static String reverseString(String str){
        String reversedString = "";
        for(int i = str.length() - 1; i >= 0; i--){
            reversedString += str.charAt(i);
        }
        return reversedString;
    }

    // return an array of the squares of the first n integers
    public static int[] squares(int n){
        // create interger array of size n
        int[] intArray = new int[n];
        
        for(int i = 0; i < n; i++){
            intArray[i] = (i)*(i);
        }
        
        return intArray;
    }

    public static int[][] multiplicationTable(int row,int collumns){
        int[][] table = new int[row][collumns];
        for(int i = 0; i < row; i++){
            for(int j = 0; j < collumns; j++){
                table[i][j] = (i+1)*(j+1);
            }
        }
        return table;
    }
    
}
