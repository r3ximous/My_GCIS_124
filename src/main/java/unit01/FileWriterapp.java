package main.java.unit01;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;
import java.io.BufferedReader; // Import the BufferedReader class
import java.io.File;

import static main.java.unit01.Miscellany.multiplicationTable; // imports multiplicationTable from Miscellany.java


public class FileWriterapp {
    public static void main(String[] args){
        // create file
        File file = new File("test.txt");
        String name = file.getName();
        float length = file.length();

        // get user input for two numers
        System.out.println("Enter two numbers to multiply eachother: ");
        Scanner s1 = new Scanner(System.in);
        Scanner s2 = new Scanner(System.in);

        // stores input in x and y
        int x = s1.nextInt();
        int y = s2.nextInt();
        System.out.println("");
        
        s1.close();
        s2.close();

        // create multiplication table
        int[][] table = multiplicationTable(x, y);
        
        try{
            FileWriter fw = new FileWriter("test.txt");
            PrintWriter writer = new PrintWriter(fw);

            Print_Table(table, writer, x, y);

            writer.flush();
            writer.close();
        }
        catch(Exception e){
            System.out.println("please input number " + e);
        }

        fileReading(name);

        System.out.println("\nFile length " + length + " bytes\n");
    }

    public static void fileReading(String name){  
        try{
            FileReader fr = new FileReader(name);
            BufferedReader reader= new BufferedReader(fr);
            String line = reader.readLine();
            
            while(line != null){
                System.out.println(line);
                line = reader.readLine();
            }
            
            reader.close();

        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    // print multiplication table to file
    private static void Print_Table(int[][] table, PrintWriter w, int x, int y){
        w.println();
        w.println("Multiplication table of "+ x + "x" + y + ":");
        for(int i = 0; i < x; i++){
            for(int j = 0; j < y; j++){
                w.print(table[i][j] + "\t");
            }
            w.println();
        }
    }

}

