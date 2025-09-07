package main.java.unit11;

import java.io.IOException;
import java.net.ServerSocket; // for client and server
import java.net.Socket; //only for client
import java.util.Scanner;

public class Listener
{
    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket (12345)) {
            while(true){
                Socket client = server.accept();
                System.out.println("Äccepted client from" + client.getInetAddress());
                Scanner in = new Scanner (client.getInputStream());
                if(in.hasNextLine()){
                    System.out.println(in.nextLine());
                }
                in.close();
            }
        }
    }
}
