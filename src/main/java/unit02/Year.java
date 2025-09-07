package main.java.unit02;
import java.util.Arrays;

public class Year {
    public static final int MIN_YEAR = 1900;
    public static final int MAX_YEAR = 2100;
    public static void main(String[] args){
        System.out.println("The years between " + MIN_YEAR + " and " + MAX_YEAR + " are:");
        int[] years = parseYears("1900,1901,1902,1903,1904,1905,1906,1907,1908,1909,1910");
        System.out.println(Arrays.toString(years));
    }

    public static int[] parseYears (String years){
        String[] tokens = years.split("[,]");
        int[] yearsArray = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++){
            yearsArray[i] = Integer.parseInt(tokens[i]);
        }
        return yearsArray;
    }
}
