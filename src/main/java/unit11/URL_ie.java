package main.java.unit11;

 import java.net.*;   // All network classes; ServerSocket, Socket
 import java.io.*;    // All read and write classes, 3 
 import java.util.Scanner;
 
/**
 * Write a description of class URL_ie here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class URL_ie
{
    public static void main(String[] args) throws IOException{
        @SuppressWarnings("deprecation")
        URL url = new URL ("https://www.nasa.gov");
        URLConnection connection = url.openConnection();
        connection.connect();
        InputStream inputStream = connection.getInputStream();
        Scanner scanner = new Scanner (inputStream); //or Buffered Reader
        
        while(scanner.hasNext()){
            System.out.println (scanner.nextLine());
            
        }
        scanner.close();
    }
}
